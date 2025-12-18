package com.example.nazoratchi.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.example.nazoratchi.ui.theme.NazoratchiTheme

@Composable
fun FilledButton(
    modifier : Modifier,
    text : String,
    onClick : () -> Unit,
    color : Color = Color(0xFF6B65F2)
){
    Button(
        colors = ButtonDefaults.buttonColors(
            containerColor = color
        ),
        shape = CircleShape,
        onClick = {onClick}
    ) {
        Text(text = text,
            color = Color.White)
    }
}

@Composable
@Preview(showBackground = true)
private fun FilledButtonPreview(){
    NazoratchiTheme {
        FilledButton(
            text = "Sign in",
            onClick = {},
            modifier = Modifier
        )
    }
}