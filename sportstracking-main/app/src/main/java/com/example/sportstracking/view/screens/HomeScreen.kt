package com.example.sportstracking.view.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.*

import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.sportstracking.view.classAux.Destinos
import com.example.sportstracking.view.elementsScreens.AppMenu
import com.example.sportstracking.view.elementsScreens.appTopBar


@Composable
fun HomeScreen(navController: NavController) {

    val scaffoldState = rememberScaffoldState(
        drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    )
    val scope = rememberCoroutineScope()
    val navigationItems = listOf(
        Destinos.PantallaCargarJugador,
        Destinos.PantallaCargarEntrenamiento,
        Destinos.PantallaListPlayer
    )

    Scaffold(
        scaffoldState = scaffoldState,
        topBar = { appTopBar(scope, scaffoldState) },
        //drawerContent = { appMenu(scope, scaffoldState, navController) },
        drawerContent = { AppMenu(
            scope,
            scaffoldState,
            navController,
            menu_items = navigationItems) },
        drawerGesturesEnabled = true


    ) { contentPadding ->
        Box(modifier = Modifier.padding(contentPadding)) {
            AppHomeContent(navController)
        }
    }
}

@Composable
fun AppHomeContent(navController: NavController) {
    Column(
        modifier = Modifier
            .padding(24.dp)
            .fillMaxWidth()
    ) {
        Text(
            text = "App Seguimiento Deportivo",
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.Blue),
            fontSize = 24.sp,
            color = Color.White,
            textAlign = TextAlign.Center
        )
        Text(
            text = "Bienvenido haz en click en el boton para comezar",
            modifier = Modifier
                .padding(24.dp)
                .fillMaxWidth(),
            fontSize = 12.sp,
            textAlign = TextAlign.Center
        )

        Row(
            modifier = Modifier
                .padding(24.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.Center

        ) {
            Button(onClick = { navController.navigate("formNewPlayer") }) {
                Text("Comenzar")
            }
        }


    }
}

