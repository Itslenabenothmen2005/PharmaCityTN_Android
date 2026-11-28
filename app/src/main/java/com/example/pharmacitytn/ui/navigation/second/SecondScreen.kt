package com.example.pharmacitytn.ui.second

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.pharmacitytn.ui.theme.PharmaCityTNTheme

@Composable
fun SecondScreen(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = "Deuxième écran (test)",
            style = MaterialTheme.typography.headlineMedium
        )
        Button(onClick = onBackClick) {
            Text(text = "Retour")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SecondScreenPreview() {
    PharmaCityTNTheme {
        SecondScreen(onBackClick = {})
    }
}