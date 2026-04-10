package com.example.signify.Screens


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.signify.Component.SignTranslationCard
import com.example.signify.Component.upperCard
import com.example.signify.R
import com.example.signify.Screen
import com.example.signify.ui.theme.TextSecondary

@Composable
fun HomeScreen(modifier : Modifier = Modifier,navController : NavController) {
   Contentsection(navController = navController)
}

@Composable
fun Contentsection(modifier : Modifier = Modifier,
                   navController : NavController
) {
   val features = listOf(
      FeatureUiModel(
         title = "Sign Translation",
         description = "Convert hand signs into text or speech instantly.",
         image = R.drawable.help,
         color = Color(0xFF1D4ED8),
         destination = Screen.signTranslationScreen
      ),
      FeatureUiModel(
         title = "Word Translation",
         description = "Turn voice or typed words into understandable signs.",
         image = R.drawable.speechsynthesis,
         color = Color(0xFF0F766E),
         destination = Screen.wordTranslationScreen
      ),
      FeatureUiModel(
         title = "3D Avatar Creation",
         description = "Generate expressive AR-style avatars from speech and text.",
         image = R.drawable.accordionplayer,
         color = Color(0xFFB45309),
         destination = Screen.ddAvatarScreen
      ),
      FeatureUiModel(
         title = "Note Taking",
         description = "Capture spoken content and structure it into clean notes.",
         image = R.drawable.notes,
         color = Color(0xFFBE123C),
         destination = Screen.noteTakingScreen
      ),
      FeatureUiModel(
         title = "Video Calling",
         description = "Real-time sign-to-text support during live conversations.",
         image = R.drawable.videocamera,
         color = Color(0xFF0E7490),
         destination = Screen.signTranslationScreen
      )
   )

   LazyColumn(
      modifier = modifier
         .fillMaxSize(),
      contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
      verticalArrangement = Arrangement.spacedBy(12.dp)
   ) {
      item {
         upperCard()
      }

      item {
         Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Text(
               text = "Features",
               style = MaterialTheme.typography.headlineSmall,
               color = MaterialTheme.colorScheme.onSurface
            )
            Text(
               text = "Choose a tool to start learning and communicating better.",
               style = MaterialTheme.typography.bodyMedium,
               color = TextSecondary
            )
         }
      }

      items(features.size) { index ->
         val feature = features[index]
         SignTranslationCard(
            type = feature.title,
            description = feature.description,
            img = feature.image,
            color = feature.color,
            navController = navController,
            destination = feature.destination
         )
      }
   }
}

data class FeatureUiModel(
   val title: String,
   val description: String,
   val image: Int,
   val color: Color,
   val destination: String
)
