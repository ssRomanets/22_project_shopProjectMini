package com.example.shopproject.ui.components

import android.util.Log
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import com.example.shopproject.ui.theme.CornerRoundingDefault
import com.example.shopproject.R
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.text.TextRange
import com.google.android.material.floatingactionbutton.FloatingActionButton

@Composable
fun StringChangeField(
    modifier: Modifier = Modifier,
    stringQuery: String,
    onStringQueryChanged: (String) -> Unit,
    placeholder: @Composable () -> Unit,
    leadingIcon: @Composable (() -> Unit)? = null,
    clearStringInputButtonIsShown: Boolean,
    onClearStringInputClicked: () -> Unit,
    keyboardActions: KeyboardActions = KeyboardActions.Default
) {
    var stringQueryTextFieldValue by remember {
        mutableStateOf(
            TextFieldValue(
                text = stringQuery, selection = when {
                    stringQuery.isEmpty() -> TextRange.Zero
                    else -> TextRange(stringQuery.length, stringQuery.length)
                }
            )
        )
    }

    val textFieldValue = stringQueryTextFieldValue.copy(text = stringQuery)
    SideEffect {
        if (textFieldValue.selection != stringQueryTextFieldValue.selection ||
            textFieldValue.composition != stringQueryTextFieldValue.composition)
        {
            stringQueryTextFieldValue = textFieldValue
        }
    }

    var lastTextValue by remember(stringQuery) { mutableStateOf(stringQuery) }

    TextChangeField(
        modifier = modifier,
        textQuery = textFieldValue,
        onTextQueryChanged = { newStringQueryTextFieldValue ->
            stringQueryTextFieldValue = newStringQueryTextFieldValue
            val stringChangedSinceLastInvocation = lastTextValue != newStringQueryTextFieldValue.text
            lastTextValue = newStringQueryTextFieldValue.text
            if (stringChangedSinceLastInvocation) {
                onStringQueryChanged(newStringQueryTextFieldValue.text)
            }
        },
        placeholder = placeholder,
        clearTextInputButtonIsShown = clearStringInputButtonIsShown,
        onClearTextInputClicked = onClearStringInputClicked,
        keyboardActions = keyboardActions,
        leadingIcon = leadingIcon
    )
}

@Composable
fun TextChangeField(
    modifier: Modifier = Modifier,
    textQuery: TextFieldValue,
    onTextQueryChanged: (TextFieldValue) -> Unit,
    placeholder: @Composable () -> Unit,
    leadingIcon: @Composable (() -> Unit)? = null,
    clearTextInputButtonIsShown: Boolean,
    onClearTextInputClicked: () -> Unit,
    keyboardActions: KeyboardActions = KeyboardActions.Default
) {
    TextField(
        modifier = modifier,
        value = textQuery,
        onValueChange = onTextQueryChanged,
        placeholder = placeholder,
        shape = CornerRoundingDefault,
        colors = TextFieldDefaults.colors().copy(
            disabledIndicatorColor = Color.Transparent,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent
        ),
        singleLine = true,
        keyboardOptions = KeyboardOptions(
            capitalization = KeyboardCapitalization.Sentences,
            imeAction = ImeAction.Done
        ),
        keyboardActions = keyboardActions,
        trailingIcon = {
            val contentDescription = stringResource(id = R.string.add_grocery_search_field_trailing_icon_description)
            if (clearTextInputButtonIsShown) {
                IconButton(onClick = onClearTextInputClicked) {
                    Icon(
                        imageVector = Icons.Default.Clear,
                        contentDescription = contentDescription
                    )
                }
            }
        },
        leadingIcon = leadingIcon
    )
}






























