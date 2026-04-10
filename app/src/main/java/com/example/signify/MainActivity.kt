package com.example.signify

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.signify.Screens.DAvatarScreen
import com.example.signify.Screens.MainScreen
import com.example.signify.Screens.NoteTakingScreen
import com.example.signify.Screens.SignTranslationScreen1
import com.example.signify.Screens.WordTranslationScreen
import com.example.signify.ui.theme.SignifyTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState : Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SignifyTheme {
               MyApp()
            }
        }
    }
}
object Screen{
    const val mainScreen="MainScreen"
    const val signTranslationScreen="SignTranslation"
    const val noteTakingScreen="NoteTaking"
    const val wordTranslationScreen="WordTranslation"
    const val ddAvatarScreen="3dAvatar"

}

@Composable
fun MyApp(modifier : Modifier = Modifier) {

    val navController = rememberNavController()

    NavHost(navController = navController , startDestination = Screen.mainScreen) {

        composable(Screen.mainScreen){
            MainScreen(navController = navController)
        }
        composable(Screen.signTranslationScreen){
            SignTranslationScreen1()
        }
        composable(Screen.noteTakingScreen){
            NoteTakingScreen()
        }
        composable(Screen.wordTranslationScreen){
            WordTranslationScreen()
        }
        composable(Screen.ddAvatarScreen){
            DAvatarScreen()

        }
    }


}