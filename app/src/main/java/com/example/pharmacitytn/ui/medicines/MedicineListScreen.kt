package com.example.pharmacitytn.ui.medicines

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.pharmacitytn.ui.components.StatusChip
import com.example.pharmacitytn.ui.components.StatusTone
import com.example.pharmacitytn.ui.theme.PharmaCityTNTheme

@Composable
fun MedicineListScreen(
    uiState: MedicineListUiState,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(text = "Médicaments", style = MaterialTheme.typography.headlineMedium)

        when (uiState) {
            MedicineListUiState.Loading -> {
                CircularProgressIndicator()
            }
            is MedicineListUiState.Error -> {
                Text(
                    text = uiState.message,
                    color = MaterialTheme.colorScheme.error
                )
            }
            is MedicineListUiState.Success -> {
                if (uiState.items.isEmpty()) {
                    Text(text = "Aucun médicament pour le moment.")
                } else {
                    LazyColumn(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(uiState.items, key = { it.id }) { item ->
                            MedicineItemCard(item = item)
                        }
                    }
                }
            }
        }

        Button(onClick = onBackClick) {
            Text(text = "Retour")
        }
    }
}

@Composable
private fun MedicineItemCard(
    item: MedicineItem,
    modifier: Modifier = Modifier
) {
    Card(modifier = modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(text = item.name, style = MaterialTheme.typography.titleMedium)
            Text(text = item.details, style = MaterialTheme.typography.bodyMedium)
            Text(text = item.price, style = MaterialTheme.typography.bodyMedium)
            StatusChip(label = item.statusLabel, tone = item.statusTone)
        }
    }
}

// Exemples fictifs, uniquement pour les aperçus.
private val sampleItems = listOf(
    MedicineItem("1", "Paracétamol", "500 mg · Comprimé", "1,200 TND", "Disponible", StatusTone.Positive),
    MedicineItem("2", "Amoxicilline", "1 g · Comprimé", "4,500 TND", "Stock faible", StatusTone.Neutral),
    MedicineItem("3", "Vitamine C", "1000 mg · Effervescent", "6,900 TND", "Indisponible", StatusTone.Negative),
    MedicineItem("4", "Produit sur commande (exemple)", "40 mg/ml · Injectable", "950,000 TND", "Commande ferme (PCT)", StatusTone.Neutral)
)

@Preview(showBackground = true)
@Composable
fun MedicineListScreenSuccessPreview() {
    PharmaCityTNTheme {
        MedicineListScreen(
            uiState = MedicineListUiState.Success(sampleItems),
            onBackClick = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
fun MedicineListScreenEmptyPreview() {
    PharmaCityTNTheme {
        MedicineListScreen(
            uiState = MedicineListUiState.Success(emptyList()),
            onBackClick = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
fun MedicineListScreenErrorPreview() {
    PharmaCityTNTheme {
        MedicineListScreen(
            uiState = MedicineListUiState.Error("Impossible de charger les médicaments."),
            onBackClick = {}
        )
    }
}