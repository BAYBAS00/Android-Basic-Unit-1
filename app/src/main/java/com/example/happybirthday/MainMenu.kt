package com.example.happybirthday

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.happybirthday.ui.theme.HappyBirthdayTheme

class MainMenu : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            HappyBirthdayTheme {
                MainMenuScreen(
                    onNavigateToMainActivity = {
                        startActivity(Intent(this, MainActivity::class.java))
                    },
                    onNavigateToTaskCompleted = {
                        startActivity(Intent(this, TaskCompleted::class.java))
                    },
                    onNavigateToComposeQuadrant = {
                        startActivity(Intent(this, ComposeQuadrant::class.java))
                    },
                    onNavigateToComposeArticle = {
                        startActivity(Intent(this, ComposeArticle::class.java))
                    }
                )
            }
        }
    }
}

@Composable
fun MainMenuScreen(
    onNavigateToMainActivity: () -> Unit,
    onNavigateToTaskCompleted: () -> Unit,
    onNavigateToComposeQuadrant: () -> Unit,
    onNavigateToComposeArticle: () -> Unit
) {
    val menuItems = listOf(
        "MainActivity" to onNavigateToMainActivity,
        "TaskCompleted" to onNavigateToTaskCompleted,
        "ComposeQuadrant" to onNavigateToComposeQuadrant,
        "ComposeArticle" to onNavigateToComposeArticle
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .padding(top = 32.dp)
    ) {
        Text(
            text = "Main Menu",
            fontSize = 28.sp,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(menuItems) { (label, action) ->
                MenuCard(title = label, onClick = action)
            }
        }
    }
}

@Composable
fun MenuCard(title: String, onClick: () -> Unit) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(8.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Box(modifier = Modifier.padding(16.dp)) {
            Text(
                text = title,
                fontSize = 18.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MainMenuScreenPreview() {
    HappyBirthdayTheme {
        MainMenuScreen(
            onNavigateToMainActivity = {},
            onNavigateToTaskCompleted = {},
            onNavigateToComposeQuadrant = {},
            onNavigateToComposeArticle = {}
        )
    }
}

