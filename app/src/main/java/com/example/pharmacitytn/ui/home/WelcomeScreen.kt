package com.example.pharmacitytn.ui.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.pharmacitytn.ui.components.StatusChip
import com.example.pharmacitytn.ui.theme.PharmaCityTNTheme

@Composable
fun WelcomeScreen(
    title: String,
    subtitle: String,
    uiState: WelcomeUiState,
    onNextStatusClick: () -> Unit,
    onRetryClick: () -> Unit,
    onNextClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(text = title, style = MaterialTheme.typography.headlineLarge)
        Text(text = subtitle, style = MaterialTheme.typography.bodyLarge)

        when (uiState) {
            WelcomeUiState.Loading -> {
                CircularProgressIndicator()
                Text(text = "Chargement du statut…")
            }
            is WelcomeUiState.Error -> {
                Text(
                    text = uiState.message,
                    color = MaterialTheme.colorScheme.error
                )
                Button(onClick = onRetryClick) {
                    Text(text = "Réessayer")
                }
            }
            is WelcomeUiState.Success -> {
                StatusChip(label = uiState.status.label, tone = uiState.status.tone)
                Button(onClick = onNextStatusClick) {
                    Text(text = "Statut suivant")
                }
            }
        }

        Button(onClick = onNextClick) {
            Text(text = "Aller au deuxième écran")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun WelcomeScreenSuccessPreview() {
    PharmaCityTNTheme {
        WelcomeScreen(
            title = "PharmaCityTN",
            subtitle = "Disponibilité des médicaments en Tunisie",
            uiState = WelcomeUiState.Success(DemoStatus.Deposee),
            onNextStatusClick = {},
            onRetryClick = {},
            onNextClick = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
fun WelcomeScreenLoadingPreview() {
    PharmaCityTNTheme {
        WelcomeScreen(
            title = "PharmaCityTN",
            subtitle = "Disponibilité des médicaments en Tunisie",
            uiState = WelcomeUiState.Loading,
            onNextStatusClick = {},
            onRetryClick = {},
            onNextClick = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
fun WelcomeScreenErrorPreview() {
    PharmaCityTNTheme {
        WelcomeScreen(
            title = "PharmaCityTN",
            subtitle = "Disponibilité des médicaments en Tunisie",
            uiState = WelcomeUiState.Error("Impossible de charger le statut."),
            onNextStatusClick = {},
            onRetryClick = {},
            onNextClick = {}
        )
    }
}