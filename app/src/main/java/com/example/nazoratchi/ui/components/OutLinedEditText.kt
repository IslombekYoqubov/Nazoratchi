package com.example.nazoratchi.ui.components

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldColors
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.nazoratchi.ui.components.enums.TrailingType
import com.example.nazoratchi.ui.theme.NazoratchiTheme


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyOutLinedEditText(
    hint: String = "",
    textState : String,
    onTextChange : (String) -> Unit,
    trailingIcon: TrailingType = TrailingType.NONE,
    leadingIcon: ImageVector? = null,
    borderColor: Color = Color.Gray,
    focusedBorderColor: Color = MaterialTheme.colorScheme.primary,
    iconColor: Color = Color.White
) {
    var isPasswordVisible by remember { mutableStateOf(false) }
    OutlinedTextField(
        value = textState,
        onValueChange = {
            onTextChange(it)
        },
        singleLine = true,
        shape = RoundedCornerShape(12.dp),
        placeholder = {
            Text(text = hint,
                color = Color.Gray)
        },
        trailingIcon = {
            when(trailingIcon){
                TrailingType.PASSWORD -> {
                    IconButton(onClick = {isPasswordVisible = !isPasswordVisible}) {
                        Icon(
                            imageVector = if(isPasswordVisible) {
                                Icons.Default.VisibilityOff
                            }
                            else Icons.Default.Visibility,
                            contentDescription = "Toggle"
                        )
                    }
                }
                TrailingType.CLEAR -> {
                    if (textState.isNotEmpty()){
                        IconButton(onClick = {
                            onTextChange("")
                        }) {
                            Icon(imageVector = Icons.Default.Clear,
                                contentDescription = "Clear")
                        }
                    }
                }
                else -> {}
            }
        },
        leadingIcon = if (leadingIcon != null){
            {
                Icon(imageVector = leadingIcon, contentDescription = null)
            }
        } else null,
        visualTransformation = if (trailingIcon == TrailingType.PASSWORD && !isPasswordVisible) PasswordVisualTransformation()
        else VisualTransformation.None,
        colors = TextFieldDefaults.colors(
            focusedTrailingIconColor = MaterialTheme.colorScheme.primary,
            unfocusedTrailingIconColor = MaterialTheme.colorScheme.secondary,
            focusedLabelColor = focusedBorderColor,
            unfocusedLabelColor = borderColor,
            focusedContainerColor = MaterialTheme.colorScheme.background
        )
    )
}


@Preview(showBackground = true)
@Composable
private fun OutLinedEditTextPreview(){
    NazoratchiTheme {
        MyOutLinedEditText(
            onTextChange = {},
            trailingIcon = TrailingType.PASSWORD,
            leadingIcon = Icons.Default.Email,
            textState = "",
        )
    }
}