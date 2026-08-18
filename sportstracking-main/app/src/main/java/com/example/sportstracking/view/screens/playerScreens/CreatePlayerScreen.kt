package com.example.sportstracking.view.screens.playerScreens

import android.app.DatePickerDialog
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Person
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.sportstracking.model.Jugador
import com.example.sportstracking.navigation.AppScreens
import com.example.sportstracking.view.classAux.Destinos
import com.example.sportstracking.view.classAux.convertStringToDate
import com.example.sportstracking.view.elementsScreens.AppMenu
import com.example.sportstracking.view.elementsScreens.appTopBar
import com.example.sportstracking.viewmodel.PlayerViewModel
import java.util.*

@Composable
fun CreatePlayerScreen(
    navController: NavController,
    viewModel: PlayerViewModel = hiltViewModel()
) {
    val scaffoldState = rememberScaffoldState(
        drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    )
    val scope = rememberCoroutineScope()
    val navigationItems = listOf(
        Destinos.PantallaCargarJugador,
        Destinos.PantallaCargarEntrenamiento,
        Destinos.PantallaListPlayer,
        Destinos.PantallaListaEntrenamiento
    )

    Scaffold(
        scaffoldState = scaffoldState,
        topBar = { appTopBar(scope, scaffoldState) },
        drawerContent = {
            AppMenu(
                scope,
                scaffoldState,
                navController,
                menu_items = navigationItems
            )
        },
        drawerGesturesEnabled = true


    ) { contentPadding ->
        Box(modifier = Modifier.padding(contentPadding)) {
            contentFormPlayer(navController, viewModel)
        }
    }
}

@Composable
fun contentFormPlayer(navController: NavController, viewModel: PlayerViewModel) {
    var name by rememberSaveable {
        mutableStateOf("")
    }
    var surname by rememberSaveable {
        mutableStateOf("")
    }
    var birthday by rememberSaveable {
        mutableStateOf("")
    }
    var teamPlayer by rememberSaveable {
        mutableStateOf("")
    }

    val anio: Int
    val month: Int
    val day: Int
    val nCalendar = Calendar.getInstance()

    anio = nCalendar.get(Calendar.YEAR)
    month = nCalendar.get(Calendar.MONTH)
    day = nCalendar.get(Calendar.DAY_OF_MONTH)

    val ndatePickerDefault = DatePickerDialog(
        LocalContext.current,
        { _, anio: Int, month: Int, day: Int ->
            birthday = "$day-${month + 1}-$anio"
        }, anio, month, day
    )

    LazyColumn(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        item {
            Text(
                text = "Cargar nuevo Jugador",
                modifier = Modifier
                    .fillMaxWidth(),
                style = TextStyle(fontSize = 30.sp, fontFamily = FontFamily.Cursive),
                /*fontSize = 24.sp,
                color = Color.White,*/
                textAlign = TextAlign.Center
            )

            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = "nombre"
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(5.dp),
                label = { Text("Nombre") },
            )

            OutlinedTextField(
                value = surname,
                onValueChange = { surname = it },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = "apellido"
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(5.dp),
                label = { Text("Apellido") }
            )

            OutlinedTextField(
                value = birthday,
                onValueChange = { birthday = it },
                readOnly = true,
                label = { Text(text = "Fecha de nacimiento") },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.DateRange,
                        contentDescription = "fecha",
                        modifier = Modifier
                            .clickable {
                                ndatePickerDefault.show()
                            }
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(5.dp)
                    .clickable {
                        ndatePickerDefault.show()
                    }

            )

            Button(
                onClick = {
                    println(birthday)
                    val dateString = birthday
                    val pattern = "dd-MM-yyyy"
                    val date = convertStringToDate(dateString, pattern)
                    if (date != null) {
                        val player = Jugador(0, name, surname, date)
                        viewModel.addPlayer(player)
                        navController.navigate(AppScreens.ListPlayerScreen.route)
                    } else {
                        println("DATE NULL, NO ENTRA AL NAV CONTROLLER")
                    }

                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = "Guardar")
            }
        }
    }

}




