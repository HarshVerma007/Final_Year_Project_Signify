package com.example.signify.Screens

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.signify.R
import com.example.signify.Utils.getllistofnavitems

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun MainScreen(modifier : Modifier = Modifier,navController : NavController) {

   val list= getllistofnavitems()
    var selected by remember {
        mutableStateOf(0)
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        bottomBar = {
            NavigationBar (
                modifier = Modifier.clip(RoundedCornerShape(topStart = 22.dp, topEnd = 22.dp)),
                containerColor = MaterialTheme.colorScheme.surface,
                tonalElevation = 8.dp
            ){

                list.forEachIndexed { index, bottomnavitem ->
                    NavigationBarItem(
                        selected = selected==index,
                        onClick = {
                            selected=index
                        },
                        icon = {

                            Icon(
                                painter = painterResource(id = bottomnavitem.icon),
                                modifier = Modifier
                                    .size(24.dp)
                                    .background(color = Color.Transparent),
                                contentDescription = null
                            )
                        },
                        label = { Text(bottomnavitem.label) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = MaterialTheme.colorScheme.primary,
                            selectedTextColor = MaterialTheme.colorScheme.primary,
                            indicatorColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.12f),
                            unselectedIconColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.55f),
                            unselectedTextColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.55f)
                        )
                    )
           }
            }
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { /* Handle FAB click */ },
                containerColor = MaterialTheme.colorScheme.secondary,
                contentColor = Color.White,
                shape = RoundedCornerShape(18.dp),
                elevation = FloatingActionButtonDefaults.elevation(defaultElevation = 8.dp),
                modifier = Modifier.size(60.dp)
            ) {
                Icon(
                    modifier = Modifier.padding(12.dp),
                    painter = painterResource(id = R.drawable.chatbot),
                    contentDescription = "Chat assistant"
                )
            }
        }
        
    ){
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(it)
        ) {
            ContentSection(selected = selected, navController = navController)
        }

    }
}

@Composable
fun ContentSection(modifier : Modifier = Modifier,selected : Int,navController : NavController) {

    when(selected){
        0->HomeScreen(navController = navController)
        1->CousreScreen()
        2->SearchScreen()
        3->SettingsScreen()

    }
}