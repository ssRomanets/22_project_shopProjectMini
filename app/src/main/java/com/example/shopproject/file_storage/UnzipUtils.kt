package com.example.shopproject.file_storage

import okio.IOException
import java.io.BufferedOutputStream
import java.io.File
import java.io.FileOutputStream
import java.io.InputStream
import java.util.zip.ZipFile

/**
 * UnzipUtils class extracts files and sub-directories of a standard zip file to a destination directory.
 */
object UnzipUtils {
    /**
     * @param zipFilePath
     * @param destDirectory
     * @throws IOException
     * @return  List of extracted files
     */
    @Throws(IOException::class)
    fun unzip(zipFilePath: File, destDirectory: String): List<File> {
        val extractedFiles = mutableListOf<File>()
        File(destDirectory).run {if (!exists()) { mkdirs()} }
        ZipFile(zipFilePath).use { zip ->
            zip.entries().asSequence().forEach { entry ->
                zip.getInputStream(entry).use { input ->
                    val filePath = destDirectory + File.separator + entry.name
                    if (!entry.isDirectory) {
                        // if the entry is a file, extracts it
                        extractFile(input, filePath)
                        val extractedFile = File(filePath)
                        if (extractedFile.exists()) extractedFiles.add(extractedFile)
                    } else {
                        // if the entry is a directory, make the directory
                        var dir = File(filePath)
                        dir.mkdir()
                    }
                }
            }
        }
        return extractedFiles
    }

    /**
     * Extracts a zip entry (file entry)
     * @param inputStream
     * @param destFilePath
     * @throws IOException
     */
    @Throws(IOException::class)
    private fun extractFile(inputStream: InputStream, destFlePath: String) {
        val bos = BufferedOutputStream(FileOutputStream(destFlePath))
        val bytesIn = ByteArray(BUFFER_SIZE)
        var read: Int
        while (inputStream.read(bytesIn).also { read = it } != -1) {bos.write(bytesIn, 0, read)}
        bos.close()
    }

    /**
     * size of the buffer to read/write data
     */
    private const val BUFFER_SIZE = 4096
}














