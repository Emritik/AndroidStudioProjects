package com.example.apps

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.*
import androidx.compose.ui.unit.*
import kotlinx.coroutines.launch


data class Screens(
    val title: String,
    val icon: ImageVector
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NavigationDrawer() {

    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)

    val scope = rememberCoroutineScope()

    val selectedItem = remember { mutableStateOf("Home") }

    var showBottomSheet by remember { mutableStateOf(false) }

    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = false)


    val drawerItems = listOf(
        Screens("Home", Icons.Default.Home),
        Screens("Settings", Icons.Default.Settings),
        Screens("Profile", Icons.Default.Person)
    )

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet (
                Modifier
                    .width(350.dp)
                    .fillMaxHeight()
            ) {
                Column (
                    Modifier
                        .fillMaxSize()
                        .padding(16.dp)
                ) {
                    Text(
                        text = "Main Menu",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(bottom = 16.dp)
                    )

                    drawerItems.forEach { item ->
                        NavigationDrawerItem(
                            label = {Text(text = item.title)},
                            selected = item.title == selectedItem.value,
                            onClick = {
                                selectedItem.value = item.title
                                scope.launch { 
                                    drawerState.close()
                                }
                            },
                            modifier = Modifier.padding(vertical = 8.dp),
                            icon = {
                                Icon(imageVector = item.icon, contentDescription = item.title)

                            }
                        )
                    }
                }
            }
        }
    ) {
        Scaffold (
            topBar = {
                TopAppBar(
                    title = { Text(text = selectedItem.value)},
                    navigationIcon = {
                        IconButton(
                            onClick = {
                                scope.launch {
                                    drawerState.open()
                                }
                            }
                        ) {
                            Icon(imageVector = Icons.Default.Menu, contentDescription = "Menu")
                        }
                    }
                )
            }
        ) {
            innerPadding ->
            Column (
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                when(selectedItem.value){
                    "Home" -> HomeScreen(modifier = Modifier.padding(innerPadding), onOpenBottomSheet = { showBottomSheet =  true })
                    "Profile" -> ProfileScreen(modifier = Modifier.padding(innerPadding))
                    "Settings" -> SettingScreen(modifier = Modifier.padding(innerPadding))
                }

                if(showBottomSheet){
                    ModalBottomSheet(
                        onDismissRequest = {
                            showBottomSheet = false
                        },
                        sheetState = sheetState
                    ) {
                        BottomSheetContent (
                            onCloses = {
                                showBottomSheet = false
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun HomeScreen(modifier: Modifier = Modifier, onOpenBottomSheet: () -> Unit) {
    Column {
        Icon(imageVector = Icons.Default.Home, contentDescription = "Home")
        Text("Home Screen", modifier = Modifier)
        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { onOpenBottomSheet() }
        ) {
            Text(text = "Open Bottom Sheet")
        }
    }


}

@Composable
fun ProfileScreen(modifier: Modifier = Modifier) {
    Text("Profile Screen", modifier = Modifier)
}

@Composable
fun SettingScreen(modifier: Modifier = Modifier) {
    Text("Setting Screen", modifier = Modifier)
}


@Composable
fun BottomSheetContent(onCloses: () -> Unit) {


    Column (
        modifier = Modifier
            .fillMaxWidth()
            .height(400.dp)
    ) {
        Text(text = "Bottom Sheet Content")
        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onCloses
        ) {
            Text("Close Bottom Sheet")
        }


    }

}