package com.example.sportstracking.view.screens.playerScreens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.sportstracking.model.Entrenamiento
import com.example.sportstracking.model.Jugador
import com.example.sportstracking.navigation.AppScreens
import com.example.sportstracking.view.classAux.Destinos
import com.example.sportstracking.view.elementsScreens.AppMenu
import com.example.sportstracking.view.elementsScreens.appTopBar
import com.example.sportstracking.viewmodel.PlayerViewModel
import com.example.sportstracking.viewmodel.TrainingViewModel
import java.util.*

@Composable
fun ShowPlayerScreen(
    navController: NavController,
    id: Int,
    viewModel: PlayerViewModel = hiltViewModel()
) {

    LaunchedEffect(Unit) {
        viewModel.getPlayer(id)
    }
    val player: Jugador = viewModel.player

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
            ContentFormShowTraining(navController, viewModel, player)
        }
    }
}

@Composable
fun ContentFormShowTraining(
    navController: NavController,
    viewModel: PlayerViewModel,
    player: Jugador
) {

    var dateBirthday by rememberSaveable {
        mutableStateOf("")
    }

    var hour by rememberSaveable {
        mutableStateOf("")
    }

    var description by rememberSaveable {
        mutableStateOf("")
    }

    val calendar: Calendar = Calendar.getInstance()
    calendar.time = player.fechaNacimiento
    val dateYear: Int = calendar.get(Calendar.YEAR)
    val dateMonth: Int = calendar.get(Calendar.MONTH)
    val dateDay: Int = calendar.get(Calendar.DAY_OF_MONTH)
    hour = calendar.get(Calendar.HOUR).toString()

    dateBirthday = "$dateDay/$dateMonth/$dateYear"

    LazyColumn(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        item {
            Text(
                text = "Detalles del Jugador",
                modifier = Modifier
                    .fillMaxWidth(),
                style = TextStyle(fontSize = 30.sp, fontFamily = FontFamily.Cursive),
                /*fontSize = 24.sp,
                color = Color.White,*/
                textAlign = TextAlign.Center
            )

            OutlinedTextField(
                value = player.nombre,
                onValueChange = { },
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
                value = player.apellido,
                onValueChange = {  },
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
                value = dateBirthday,
                onValueChange = {  },
                enabled = false,
                readOnly = true,
                label = { Text(text = "Fecha de entrenamiento") },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.DateRange,
                        contentDescription = "fecha"
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(5.dp)

            )

        }
    }

}