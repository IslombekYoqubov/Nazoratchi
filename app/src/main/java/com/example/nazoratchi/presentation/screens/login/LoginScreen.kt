package com.example.nazoratchi.presentation.screens.login

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.hilt.getViewModel
import cafe.adriel.voyager.navigator.LocalNavigator
import com.example.nazoratchi.presentation.screens.register.RegisterScreen
import com.example.nazoratchi.ui.components.MyOutLinedEditText
import com.example.nazoratchi.ui.components.enums.TrailingType

object LoginScreen : Screen {
    @Composable
    override fun Content() {
        val loginViewModelImpl : LoginViewModelImpl = getViewModel()
        LoginScreenContent()
    }
}

@Composable
private fun LoginScreenContent(){
    val navigator = LocalNavigator.current
    var phoneNumber by remember { mutableStateOf("") }
    Scaffold(containerColor = MaterialTheme.colorScheme.background) { spacer ->
        Column(
            modifier = Modifier.fillMaxSize().padding(spacer),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(16.dp))
            Text("Hello Islombek")
            Spacer(Modifier.height(16.dp))
            MyOutLinedEditText(
                hint = "Login",
                textState = phoneNumber,
                onTextChange = {phoneNumber = it},
                trailingIcon = TrailingType.CLEAR
            )
            Spacer(Modifier.height(16.dp))
            MyOutLinedEditText(
                hint = "Login",
                textState = phoneNumber,
                onTextChange = {phoneNumber = it},
                trailingIcon = TrailingType.PASSWORD
            )
            Spacer(Modifier.height(16.dp))
            Button(
                onClick = {navigator?.push(RegisterScreen())}
            ) {
                Text("Go to Register Screen !!!")
            }
        }
    }
}

@Composable
@Preview(showBackground = true)
private fun LoginScreenPreview(){
    LoginScreenContent()
}
