package com.example.pharmacitytn.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.pharmacitytn.ui.theme.PharmaCityTNTheme

enum class StatusTone {
    Neutral,
    Positive,
    Negative
}

@Composable
fun StatusChip(
    label: String,
    tone: StatusTone,
    modifier: Modifier = Modifier
) {
    val backgroundColor = when (tone) {
        StatusTone.Neutral -> MaterialTheme.colorScheme.secondaryContainer
        StatusTone.Positive -> MaterialTheme.colorScheme.primaryContainer
        StatusTone.Negative -> MaterialTheme.colorScheme.errorContainer
    }
    val textColor = when (tone) {
        StatusTone.Neutral -> MaterialTheme.colorScheme.onSecondaryContainer
        StatusTone.Positive -> MaterialTheme.colorScheme.onPrimaryContainer
        StatusTone.Negative -> MaterialTheme.colorScheme.onErrorContainer
    }

    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(50),
        color = backgroundColor,
        contentColor = textColor
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun StatusChipPreview() {
    PharmaCityTNTheme {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            StatusChip(label = "Transmise à la CNAM", tone = StatusTone.Neutral)
            StatusChip(label = "Acceptée", tone = StatusTone.Positive)
            StatusChip(label = "Refusée", tone = StatusTone.Negative)
        }
    }
}