package com.example.shopproject.feature.edit_grocery.dialogs

import android.util.Log
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.shopproject.R
import com.example.shopproject.model.Category
import org.junit.experimental.categories.Categories

@Composable
fun CategoryPickerDialog (
    modifier: Modifier = Modifier,
    selectedCategoryId: String?,
    categories: List<Category>,
    onCategorySelected: (Category) -> Unit,
    onCustomCategorySelected: () -> Unit,
    onDismissRequest: () -> Unit
){
    PickerDialog(
        modifier = modifier,
        title = stringResource(id = R.string.select_category_dialog_title),
        onDismissRequest = onDismissRequest
    ) {
        LazyColumn (modifier = Modifier.weight(1F)){
            item(key = categories.size) {
                CategoryOption(
                    isSelected = selectedCategoryId == null,
                    categoryName = stringResource(id = R.string.custom_category_title),
                    onClick = onCustomCategorySelected
                )
            }
            items(
                items = categories,
                key = {it.id}
            ) { category ->
                CategoryOption(
                    onClick = {onCategorySelected(category)},
                    isSelected = category.id == selectedCategoryId,
                    categoryName = category.name
                )
            }
        }
    }
}

@Composable
private fun CategoryOption(
    modifier: Modifier = Modifier,
    isSelected: Boolean,
    categoryName: String,
    onClick: () -> Unit = {}
) {
    val interactionSource = remember { MutableInteractionSource() }
    Row(
        modifier = modifier.fillMaxWidth()
            .clickable(
                onClick = onClick,
                interactionSource = interactionSource,
                indication = null
            ),
        verticalAlignment = Alignment.CenterVertically
    ) {
        RadioButton(
            modifier = Modifier.padding(start = 16.dp),
            selected = isSelected,
            onClick = onClick,
        )
        Text(text = categoryName)
    }
}





