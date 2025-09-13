package com.example.login.components

import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import com.example.navegacao.ui.theme.ShapeTextEdit

@Composable
fun CustomTextField(
    value: String,
    onValueChange:(String) -> Unit,
    modifier: Modifier = Modifier,
    label: String,
    maxLines: Int,
    keyboardType: KeyboardType
){
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(text= label) },
        modifier = modifier,
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        shape = ShapeTextEdit.small,
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = Color.Blue,
            focusedLabelColor = Color.Blue,
            cursorColor = Color.Blue
        )
    )
}

@Composable
@Preview(showBackground = true)
fun CustomTextFieldPreview(){
    CustomTextField(
        value = "jose@gmail.com",
        onValueChange ={},
        label = "Email",
        maxLines = 1,
        keyboardType = KeyboardType.Text
    )
}