//kotlin
// file: `app/src/main/java/com/example/navigationdrawer/MainActivity.kt`
package com.example.navigationdrawer

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.*
import kotlinx.coroutines.launch
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.rounded.Menu
import androidx.compose.ui.tooling.preview.Preview
import com.example.navigationdrawer.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LearnNavDrawerApp(modifier: Modifier = Modifier) {
    val navigationController = rememberNavController()
    val coroutineScope = rememberCoroutineScope()
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val context = LocalContext.current
    var showLogoutDialog by remember { mutableStateOf(false) }

    val navBackStackEntry by navigationController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    // NOTE: use the Material3 ModalNavigationDrawer / ModalDrawerSheet
    ModalNavigationDrawer(
        drawerState = drawerState,
        gesturesEnabled = true,
        drawerContent = {
            // Use the correct parameter name: drawerShape
            ModalDrawerSheet(
                drawerShape = RoundedCornerShape(topEnd = 12.dp, bottomEnd = 12.dp)
            ) {
                // Header
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(140.dp),
                    color = LightGreenJc,
                    tonalElevation = 6.dp,
                    shape = RoundedCornerShape(topEnd = 12.dp)
                ) {
                    Box(modifier = Modifier.padding(16.dp)) {
                        Text(text = "Navigation", color = Color.White)
                    }
                }

                Divider()

                val itemColors = NavigationDrawerItemDefaults.colors(
                    selectedContainerColor = GreenJc.copy(alpha = 0.16f),
                    selectedTextColor = Color(0xFF00501A),
                    selectedIconColor = GreenJc,
                    unselectedTextColor = Purple40,
                    unselectedIconColor = GreenJc
                )

                NavigationDrawerItem(
                    label = { Text("Home") },
                    selected = currentRoute == Screens.Home.screen,
                    icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
                    onClick = {
                        coroutineScope.launch { drawerState.close() }
                        navigationController.navigate(Screens.Home.screen) {
                            launchSingleTop = true
                            restoreState = true
                            popUpTo(navigationController.graph.startDestinationId) { saveState = true }
                        }
                    },
                    colors = itemColors,
                    modifier = Modifier.padding(vertical = 6.dp)
                )

                NavigationDrawerItem(
                    label = { Text("Profile") },
                    selected = currentRoute == Screens.Profile.screen,
                    icon = { Icon(Icons.Default.Person, contentDescription = "Profile") },
                    onClick = {
                        coroutineScope.launch { drawerState.close() }
                        navigationController.navigate(Screens.Profile.screen) {
                            launchSingleTop = true
                            restoreState = true
                            popUpTo(navigationController.graph.startDestinationId) { saveState = true }
                        }
                    },
                    colors = itemColors,
                    modifier = Modifier.padding(vertical = 6.dp)
                )

                NavigationDrawerItem(
                    label = { Text("Settings") },
                    selected = currentRoute == Screens.Settings.screen,
                    icon = { Icon(Icons.Default.Settings, contentDescription = "Settings") },
                    onClick = {
                        coroutineScope.launch { drawerState.close() }
                        navigationController.navigate(Screens.Settings.screen) {
                            launchSingleTop = true
                            restoreState = true
                            popUpTo(navigationController.graph.startDestinationId) { saveState = true }
                        }
                    },
                    colors = itemColors,
                    modifier = Modifier.padding(vertical = 6.dp)
                )

                NavigationDrawerItem(
                    label = { Text("Logout") },
                    selected = false,
                    icon = { Icon(Icons.Default.ExitToApp, contentDescription = "Exit") },
                    onClick = {
                        coroutineScope.launch { drawerState.close() }
                        showLogoutDialog = true
                    },
                    colors = itemColors,
                    modifier = Modifier.padding(vertical = 6.dp)
                )
            }
        }
    ) {
        Scaffold(
            topBar = {
                val openScope = rememberCoroutineScope()
                TopAppBar(
                    title = { Text("My App") },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = GreenJc,
                        titleContentColor = Color.White,
                        navigationIconContentColor = Color.White
                    ),
                    navigationIcon = {
                        IconButton(onClick = { openScope.launch { drawerState.open() } }) {
                            Icon(Icons.Rounded.Menu, contentDescription = "Menu Button", tint = Color.White)
                        }
                    }
                )
            }
        ) { innerPadding ->
            NavHost(
                navController = navigationController,
                startDestination = Screens.Home.screen,
                modifier = Modifier.padding(innerPadding)
            ) {
                composable(Screens.Home.screen) { Home() }
                composable(Screens.Profile.screen) { Profile() }
                composable(Screens.Settings.screen) { Settings() }
            }
        }
    }

    if (showLogoutDialog) {
        AlertDialog(
            onDismissRequest = { showLogoutDialog = false },
            title = { Text("Confirm logout") },
            text = { Text("Are you sure you want to log out?") },
            confirmButton = {
                Button(onClick = {
                    showLogoutDialog = false
                    Toast.makeText(context, "Logged out", Toast.LENGTH_SHORT).show()
                }) { Text("Logout") }
            },
            dismissButton = {
                Button(onClick = { showLogoutDialog = false }) { Text("Cancel") }
            }
        )
    }
}
@Preview
@Composable
fun LearnNavDrawerAppPreview() {
    NavigationDrawerTheme {
        LearnNavDrawerApp()
    }
}