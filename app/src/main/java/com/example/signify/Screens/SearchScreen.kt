package com.example.signify.Screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.signify.ui.theme.TextSecondary

private data class SearchSuggestion(
    val title: String,
    val subtitle: String,
    val countLabel: String,
    val accent: Color
)

@Composable
fun SearchScreen(modifier: Modifier = Modifier) {
    val suggestions = listOf(
        SearchSuggestion("Alphabet A-Z", "Most practiced signs this week", "162 results", Color(0xFF1D4ED8)),
        SearchSuggestion("Emergency Phrases", "Useful signs for urgent conversations", "48 results", Color(0xFFBE123C)),
        SearchSuggestion("Classroom Signs", "Teacher and student communication essentials", "73 results", Color(0xFF0E7490)),
        SearchSuggestion("Travel Conversations", "Airport, hotel, and commute sign sets", "55 results", Color(0xFFB45309))
    )

    val pageGradient = Brush.verticalGradient(
        listOf(
            MaterialTheme.colorScheme.background,
            MaterialTheme.colorScheme.primary.copy(alpha = 0.05f),
            MaterialTheme.colorScheme.background
        )
    )

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(pageGradient),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = "Search",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "Popular sign packs and quick discovery suggestions.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextSecondary
                )
            }
        }

        items(suggestions.size) { index ->
            val item = suggestions[index]
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = item.accent.copy(alpha = 0.11f)
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = item.title,
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = item.subtitle,
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextSecondary
                    )
                    Text(
                        text = item.countLabel,
                        style = MaterialTheme.typography.bodyMedium,
                        color = item.accent,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }
    }
}
