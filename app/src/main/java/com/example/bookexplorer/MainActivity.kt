package com.example.bookexplorer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController
import com.example.bookexplorer.navigation.BottomNavigationBar
import com.example.bookexplorer.navigation.NavigationComponent
import com.example.bookexplorer.ui.theme.BookExplorerTheme

@OptIn(ExperimentalMaterial3Api::class)
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()
            BookExplorerTheme(darkTheme = true) {
                Scaffold(
                    topBar = {
                        TopAppBar(
                            title = { Text("Book Explorer") },
                            actions = {
                                IconButton(onClick = { /* Action search */ }) {
                                    Icon(Icons.Default.Search, contentDescription = "Search")
                                }
                            }
                        )
                    },
                    floatingActionButton = {
                        FloatingActionButton(onClick = { /* Action add */ }) {
                            Icon(Icons.Default.Add, contentDescription = "Add")
                        }
                    },
                    bottomBar = {
                        BottomNavigationBar(navController)

                    }
                ) { innerPadding ->
                    NavigationComponent(navController, Modifier.padding(innerPadding))
                }
            }
        }
    }


    @Composable
    fun Greeting(name: String, modifier: Modifier = Modifier) {
        Text(
            text = "Hello $name!",
            modifier = modifier
        )
    }

    @OptIn(ExperimentalMaterial3Api::class)
    @Preview(showBackground = true)
    @Composable
    fun GreetingPreview() {
        BookExplorerTheme {
            Greeting("Android")
        }
    }
}