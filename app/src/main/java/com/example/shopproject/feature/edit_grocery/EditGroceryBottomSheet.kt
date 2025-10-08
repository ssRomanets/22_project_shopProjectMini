package com.example.shopproject.feature.edit_grocery

import android.util.Log
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SheetState
import androidx.compose.material3.SheetValue
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.unit.dp
import com.example.shopproject.ui.components.BottomSheetDragHandle
import kotlinx.coroutines.launch
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.TextFieldValue
import com.example.shopproject.ui.components.DeleteConfirmationDialog
import com.example.shopproject.R
import com.example.shopproject.feature.edit_grocery.dialogs.CategoryPickerDialog

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditGroceryBottomSheet(
    modifier: Modifier = Modifier,
    editBottomSheetState: SheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
    screenState: EditGroceryUiState,
    editGroceryDescription: TextFieldValue,
    hideBottomSheetOnCompletion: () -> Unit,
    onIntent: (EditGroceryUiIntent) -> Unit
) = Box(modifier = modifier) {
    var categoryPickerIsVisible by remember { mutableStateOf(false) }
    var deleteProductDialogIsVisible by remember { mutableStateOf(false) }

    val coroutineScope = rememberCoroutineScope()
    val hideBottomSheet = {
        coroutineScope.launch { editBottomSheetState.hide()}.invokeOnCompletion { hideBottomSheetOnCompletion() }
    }

    ModalBottomSheet(
        modifier = Modifier.padding(top = 30.dp),
        onDismissRequest = { hideBottomSheet()},
        sheetState = editBottomSheetState,
        scrimColor = Color.Transparent,
        dragHandle = { BottomSheetDragHandle() }
    ) {
        val itemDescriptionFocusRequester = remember { FocusRequester() }
        val focusManager = LocalFocusManager.current
        LaunchedEffect(editBottomSheetState.currentValue) {
            if (editBottomSheetState.currentValue == SheetValue.Expanded) { itemDescriptionFocusRequester.requestFocus() }
        }

        EditGroceryBottomSheetContent(
            modifier = Modifier.padding(horizontal = 16.dp).fillMaxSize(),
            groceryName = screenState.editGrocery?.name ?: "",
            groceryDescription = editGroceryDescription,
            clearGroceryDescriptionButtonIsShown = screenState.clearEditGroceryDescriptionButtonIsShown,
            onGroceryDescriptionChanged = { onIntent(EditGroceryUiIntent.OnDescriptionChanged(it)) },
            onClearGroceryDescription = { onIntent(EditGroceryUiIntent.OnClearDescription) },
            onDoneButtonClick = {
                hideBottomSheet()
                focusManager.clearFocus()
            },
            onKeyboardDone = {hideBottomSheet()},
            itemDescriptionFocusRequester = itemDescriptionFocusRequester,
            onChangeCategoryClick = {
                categoryPickerIsVisible = true
            },
            productCanBeModified = screenState.editGrocery?.productIsDefault == false,
            onRemoveGrocery = {
                onIntent(EditGroceryUiIntent.OnRemoveGroceryFromList)
                hideBottomSheet()
            },
            onDeleteProduct = { deleteProductDialogIsVisible = true }
        )
    }

    if (categoryPickerIsVisible) {

        CategoryPickerDialog(
            modifier = modifier,
            selectedCategoryId = screenState.editGrocery?.category?.id,
            categories = screenState.groceryCategories,
            onCategorySelected = {
                onIntent(EditGroceryUiIntent.OnCategorySelected(it))
                categoryPickerIsVisible = false
            },
            onDismissRequest = {categoryPickerIsVisible = false},
            onCustomCategorySelected = {
                onIntent(EditGroceryUiIntent.OnCustomCategorySelected)
                categoryPickerIsVisible = false
            }
        )
    }

    if (deleteProductDialogIsVisible) {
        DeleteConfirmationDialog(
            onConfirm = {
                screenState.editGrocery?.productId?.let { onIntent(EditGroceryUiIntent.OnDeleteProduct) }
                hideBottomSheet()
                deleteProductDialogIsVisible = false
            },
            onDismissRequest = {deleteProductDialogIsVisible = false},
            bodyText = stringResource(id = R.string.delete_product_dialog_text)
        )
    }
}


