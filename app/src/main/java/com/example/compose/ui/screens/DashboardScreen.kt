package com.example.compose.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.graphics.Color
import androidx.compose.runtime.saveable.rememberSaveable
import com.example.compose.R

data class MetricTile(
    val title: String,
    val value: String,
    val delta: String,
    val accent: Color
)

@Composable
fun DashboardScreen(modifier: Modifier = Modifier) {
    val tiles = listOf(
        MetricTile(title = "Revenue",    value = "$ 24.3K", delta = "+8.2%", accent = Color(0xFF2563EB)),
        MetricTile(title = "Orders",     value = "1,284",   delta = "+3.5%", accent = Color(0xFF16A34A)),
        MetricTile(title = "Conversion", value = "2.41%",   delta = "+0.4%", accent = Color(0xFFF59E0B)),
        MetricTile(title = "Customers",  value = "7,032",   delta = "+1.2%", accent = Color(0xFF9333EA))
    )

    var selectedIndex by rememberSaveable { mutableStateOf(0) }

    Scaffold { inner ->
        Column(
            modifier = modifier
                .padding(inner)
                .fillMaxSize()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Header
            Text(
                text = MaterialTheme.localize(R.string.dashboard_title),
                style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold)
            )

            // Tiles: 2 por fila, responsive simple
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                tiles.chunked(2).forEach { rowItems ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        rowItems.forEachIndexed { i, item ->
                            val absoluteIndex = tiles.indexOf(item)
                            TileCard(
                                data = item,
                                selected = absoluteIndex == selectedIndex,
                                onClick = { selectedIndex = absoluteIndex },
                                modifier = Modifier.weight(1f)
                            )
                        }
                        // Si la fila tiene solo 1, agregamos un spacer para balancear
                        if (rowItems.size == 1) Spacer(Modifier.weight(1f))
                    }
                }
            }

            // Panel detalle de la métrica seleccionada
            val sel = tiles[selectedIndex]
            DetailCard(sel)
        }
    }
}

@Composable
private fun TileCard(
    data: MetricTile,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onClick,
        tonalElevation = if (selected) 6.dp else 2.dp,
        shape = RoundedCornerShape(16.dp),
        color = if (selected) data.accent.copy(alpha = 0.10f) else MaterialTheme.colorScheme.surface,
        modifier = modifier
    ) {
        Column(
            modifier = Modifier
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = data.title,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = data.value,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
            AssistChip(
                onClick = onClick,
                label = { Text(text = data.delta) },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.ArrowUpward,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                },
                colors = AssistChipDefaults.assistChipColors(
                    labelColor = MaterialTheme.colorScheme.onSurface,
                    leadingIconContentColor = MaterialTheme.colorScheme.onSurface,
                    containerColor = data.accent.copy(alpha = 0.18f)
                )
            )
        }
    }
}

@Composable
private fun DetailCard(sel: MetricTile) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        tonalElevation = 4.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                text = "${MaterialTheme.localize(R.string.selected_metric)} ${sel.title}",
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = "Value: ${sel.value}",
                style = MaterialTheme.typography.bodyLarge
            )
            Text(
                text = "Delta: ${sel.delta}",
                style = MaterialTheme.typography.bodyLarge
            )
            // Aquí podrías colocar un gráfico, lista o detalles según tu caso
            LinearProgressIndicator(
                progress = sel.delta.filter { it.isDigit() || it == '.' }.toFloatOrNull()?.let { (it / 100f).coerceIn(0f, 1f) } ?: 0.4f,
                trackColor = MaterialTheme.colorScheme.surfaceVariant,
                color = sel.accent,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
            )
        }
    }
}

/** Helper para strings con MaterialTheme */
@Composable
private fun MaterialTheme.localize(id: Int): String =
    androidx.compose.ui.platform.LocalContext.current.getString(id)
