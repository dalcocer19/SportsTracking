package com.example.sportstracking.view.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Warning
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.rememberImagePainter
import com.example.sportstracking.navigation.AppScreens
import com.example.sportstracking.viewmodel.LoginViewModel

@Composable
fun LoginScreen(navController: NavController, viewModel: LoginViewModel) {
    Box(
        Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Login(Modifier.align(Alignment.Center), viewModel, navController)
    }
}

@Composable
fun Login(modifier: Modifier, viewModel: LoginViewModel, navController: NavController) {

    val email: String by viewModel.email.observeAsState(initial = "")
    val password: String by viewModel.password.observeAsState(initial = "")
    val loginEnable: Boolean by viewModel.loginEnable.observeAsState(initial = false)

    Column(modifier = modifier) {
        Text(
            modifier = Modifier.align(Alignment.CenterHorizontally),
            text = "App Seguimiento Deportivo",
            style = TextStyle(fontSize = 30.sp, fontFamily = FontFamily.Cursive)
        )
        HeaderImage(Modifier.align(Alignment.CenterHorizontally))
        Text(
            modifier = Modifier.align(Alignment.CenterHorizontally),
            text = "Login",
            style = TextStyle(fontSize = 30.sp, fontFamily = FontFamily.Cursive)
        )
        Spacer(modifier = Modifier.padding(4.dp))
        EmailField(email) { viewModel.onLoginChanged(it, password) }
        Spacer(modifier = Modifier.padding(4.dp))
        PasswordField(password) { viewModel.onLoginChanged(email, it) }
        Spacer(modifier = Modifier.padding(8.dp))
        LoginButton(loginEnable, viewModel, navController, email, password)
    }

}

@Composable
fun LoginButton(
    loginEnable: Boolean,
    viewModel: LoginViewModel,
    navController: NavController,
    email: String,
    password: String
) {
    Button(
        onClick = {
            viewModel.signIn(email, password) {
                navController.navigate(AppScreens.ListTrainingScreen.route)
            }
        },
        modifier = Modifier
            .fillMaxWidth()
            .height(48.dp),
        colors = ButtonDefaults.buttonColors(
            backgroundColor = Color(0xFFFF4303),
            disabledBackgroundColor = Color(0xFFF78058),
            contentColor = Color.White,
            disabledContentColor = Color.White
        ), enabled = loginEnable
    ) {
        Text(text = "Iniciar sesión")
    }
}

@Composable
fun PasswordField(password: String, onTextFieldChanged: (String) -> Unit) {
    OutlinedTextField(
        value = password,
        onValueChange = { onTextFieldChanged(it) },
        leadingIcon = {
            Icon(
                imageVector = Icons.Default.Warning,
                contentDescription = "fecha"
            )
        },
        modifier = Modifier
            .fillMaxWidth()
            .padding(5.dp),
        label = { Text(text = "Password") },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password)
    )
}

@Composable
fun EmailField(email: String, onTextFieldChanged: (String) -> Unit) {
    OutlinedTextField(
        value = email,
        onValueChange = { onTextFieldChanged(it) },
        leadingIcon = {
            Icon(
                imageVector = Icons.Default.Email,
                contentDescription = "fecha"
            )
        },
        modifier = Modifier
            .fillMaxWidth()
            .padding(5.dp),
        label = { Text(text = "Email") },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
    )
}

@Composable
fun HeaderImage(modifier: Modifier) {
    Image(
        painter = rememberImagePainter(data = "https://previews.123rf.com/images/kharlamova/kharlamova1312/kharlamova131200193/24751002-ilustraci%C3%B3n-dibujo-a-mano-alzada-deporte-pelotas-vector-set.jpg"),
        contentDescription = "imagen",
        modifier = modifier
            .size(200.dp)
    )

}

