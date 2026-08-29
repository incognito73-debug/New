package com.example

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.ui.theme.Black
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.White

@Composable
fun ColdSonicLaunchScreen(onEnterArena: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Black)
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Wondering what this is about?",
            style = MaterialTheme.typography.titleMedium,
            color = White
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "COLDSONIC turns learning into progression. Learn what you don't know, unlearn what you think you know, challenge yourself, and advance through measurable mastery.",
            style = MaterialTheme.typography.bodyLarge,
            color = White
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Welcome. I'm ATLAS 7.3. Everyone starts at Level 1. Let's discover what you actually know.",
            style = MaterialTheme.typography.bodyLarge,
            color = White
        )
        Spacer(modifier = Modifier.height(32.dp))
        Button(
            onClick = onEnterArena,
            colors = ButtonDefaults.buttonColors(containerColor = ElectricBlue),
            modifier = Modifier.fillMaxWidth().height(56.dp)
        ) {
            Text("ENTER THE ARENA", color = White)
        }
    }
}
