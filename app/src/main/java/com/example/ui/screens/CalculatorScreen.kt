package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.ui.TradingUiState
import com.example.ui.theme.JetBrainsMonoFontFamily
import java.text.NumberFormat
import java.util.Locale
import kotlin.math.abs
import kotlin.math.floor
import kotlin.math.roundToInt

private enum class CalcMode(val label: String) {
    SIZING("Position Size"),
    RR_SIM("Simulasi R:R"),
    RECOVERY("Recovery Rugi")
}

@Composable
fun CalculatorScreen(
    uiState: TradingUiState,
    onCurrencyChange: (String) -> Unit,
    onCapitalChange: (String) -> Unit,
    onRiskPercentChange: (Float) -> Unit,
    onEntryChange: (String) -> Unit,
    onStopLossChange: (String) -> Unit,
    onTakeProfitChange: (String) -> Unit,
    onToggleIdxLot: (Boolean) -> Unit,
    onSimWinRateChange: (Float) -> Unit,
    onSimRewardRatioChange: (Float) -> Unit,
    onDrawdownChange: (Float) -> Unit,
    modifier: Modifier = Modifier
) {
    var mode by remember { mutableStateOf(CalcMode.SIZING) }

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 760.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = "Kalkulator Anti Boncos",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = "Hitung ukuran posisi & risiko secara matematis sebelum klik entry.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Segmented mode selector
            item {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surfaceContainer,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(4.dp),
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        CalcMode.entries.forEach { tab ->
                            val selected = mode == tab
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(
                                        if (selected) MaterialTheme.colorScheme.primaryContainer
                                        else Color.Transparent
                                    )
                                    .clickable { mode = tab }
                                    .padding(vertical = 12.dp, horizontal = 4.dp)
                                    .testTag("calc_mode_${tab.name.lowercase()}"),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = tab.label,
                                    style = MaterialTheme.typography.labelLarge,
                                    color = if (selected) MaterialTheme.colorScheme.onPrimaryContainer
                                    else MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    }
                }
            }

            when (mode) {
                CalcMode.SIZING -> item {
                    PositionSizingSection(
                        uiState = uiState,
                        onCurrencyChange = onCurrencyChange,
                        onCapitalChange = onCapitalChange,
                        onRiskPercentChange = onRiskPercentChange,
                        onEntryChange = onEntryChange,
                        onStopLossChange = onStopLossChange,
                        onTakeProfitChange = onTakeProfitChange,
                        onToggleIdxLot = onToggleIdxLot
                    )
                }

                CalcMode.RR_SIM -> item {
                    RiskRewardSimSection(
                        winRate = uiState.simWinRate,
                        rewardRatio = uiState.simRewardRatio,
                        onWinRateChange = onSimWinRateChange,
                        onRewardRatioChange = onSimRewardRatioChange
                    )
                }

                CalcMode.RECOVERY -> item {
                    DrawdownRecoverySection(
                        drawdownPercent = uiState.drawdownPercent,
                        onDrawdownChange = onDrawdownChange
                    )
                }
            }

            item { Spacer(modifier = Modifier.height(12.dp)) }
        }
    }
}

@Composable
private fun PositionSizingSection(
    uiState: TradingUiState,
    onCurrencyChange: (String) -> Unit,
    onCapitalChange: (String) -> Unit,
    onRiskPercentChange: (Float) -> Unit,
    onEntryChange: (String) -> Unit,
    onStopLossChange: (String) -> Unit,
    onTakeProfitChange: (String) -> Unit,
    onToggleIdxLot: (Boolean) -> Unit
) {
    val capital = uiState.capitalInput.toDoubleOrNull() ?: 0.0
    val entry = uiState.entryPriceInput.toDoubleOrNull() ?: 0.0
    val sl = uiState.stopLossPriceInput.toDoubleOrNull() ?: 0.0
    val tp = uiState.takeProfitPriceInput.toDoubleOrNull() ?: 0.0

    val riskMoney = capital * (uiState.riskPercent / 100.0)
    val slDistance = abs(entry - sl)
    val slPercent = if (entry > 0) (slDistance / entry) * 100.0 else 0.0
    val rawUnits = if (slDistance > 0) riskMoney / slDistance else 0.0
    val idxLots = if (uiState.useIdxLot) floor(rawUnits / 100.0) else 0.0
    val effectiveUnits = if (uiState.useIdxLot) idxLots * 100.0 else rawUnits
    val positionValue = effectiveUnits * entry
    val allocationPct = if (capital > 0) (positionValue / capital) * 100.0 else 0.0

    val isShort = sl > entry && entry > 0
    val validTp = if (!isShort) tp > entry else (tp > 0 && tp < entry)
    val tpDistance = if (validTp && entry > 0) abs(tp - entry) else 0.0
    val rrRatio = if (slDistance > 0 && tpDistance > 0) tpDistance / slDistance else 0.0
    val estProfit = effectiveUnits * tpDistance

    val isRiskHigh = uiState.riskPercent > 2.0f

    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        // Currency & Preset Row
        Surface(
            shape = RoundedCornerShape(18.dp),
            color = MaterialTheme.colorScheme.surfaceContainer,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Modal & Batas Risiko",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        listOf("IDR", "USD").forEach { curr ->
                            FilterChip(
                                selected = uiState.currency == curr,
                                onClick = { onCurrencyChange(curr) },
                                label = {
                                    Text(
                                        text = curr,
                                        style = MaterialTheme.typography.labelSmall
                                    )
                                },
                                modifier = Modifier.testTag("currency_$curr")
                            )
                        }
                    }
                }

                OutlinedTextField(
                    value = uiState.capitalInput,
                    onValueChange = onCapitalChange,
                    label = { Text("Total Modal (${uiState.currency})") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    textStyle = MaterialTheme.typography.titleMedium.copy(fontFamily = JetBrainsMonoFontFamily),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = MaterialTheme.colorScheme.primary,
                        unfocusedBorderColor = MaterialTheme.colorScheme.outline
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("capital_input")
                )

                // Preset buttons
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    val presets = listOf(
                        "Aman 0.5%" to 0.5f,
                        "Day 1%" to 1.0f,
                        "Swing 1.5%" to 1.5f,
                        "Max 2%" to 2.0f
                    )
                    presets.forEach { (label, pct) ->
                        val active = abs(uiState.riskPercent - pct) < 0.05f
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = if (active) MaterialTheme.colorScheme.primaryContainer
                            else MaterialTheme.colorScheme.surfaceContainerHigh,
                            border = BorderStroke(
                                1.dp,
                                if (active) MaterialTheme.colorScheme.primary else Color.Transparent
                            ),
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(10.dp))
                                .clickable { onRiskPercentChange(pct) }
                                .padding(vertical = 8.dp)
                        ) {
                            Text(
                                text = label,
                                style = MaterialTheme.typography.labelSmall,
                                color = if (active) MaterialTheme.colorScheme.onPrimaryContainer
                                else MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(horizontal = 2.dp),
                                maxLines = 1,
                                textAlign = androidx.compose.ui.text.style.TextAlign.Center
                            )
                        }
                    }
                }

                // Risk slider
                Column {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Risiko per Transaksi",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = String.format(Locale.US, "%.2f%%", uiState.riskPercent),
                            style = MaterialTheme.typography.titleMedium.copy(fontFamily = JetBrainsMonoFontFamily),
                            color = if (isRiskHigh) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Slider(
                        value = uiState.riskPercent,
                        onValueChange = {
                            val snapped = (it * 4f).roundToInt() / 4f
                            onRiskPercentChange(snapped)
                        },
                        valueRange = 0.25f..5.0f,
                        colors = SliderDefaults.colors(
                            thumbColor = if (isRiskHigh) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary,
                            activeTrackColor = if (isRiskHigh) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary
                        ),
                        modifier = Modifier.testTag("risk_slider")
                    )
                    if (isRiskHigh) {
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = MaterialTheme.colorScheme.errorContainer,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(10.dp),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Warning,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.error,
                                    modifier = Modifier.size(18.dp)
                                )
                                Text(
                                    text = "Peringatan! Risiko > 2% per trade mempercepat boncos saat kena rentetan loss.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onErrorContainer
                                )
                            }
                        }
                    }
                }
            }
        }

        // Price Inputs
        Surface(
            shape = RoundedCornerShape(18.dp),
            color = MaterialTheme.colorScheme.surfaceContainer,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "Rencana Harga",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    PriceField(
                        value = uiState.entryPriceInput,
                        onValueChange = onEntryChange,
                        label = "Harga Entry",
                        modifier = Modifier
                            .weight(1f)
                            .testTag("entry_input")
                    )
                    PriceField(
                        value = uiState.stopLossPriceInput,
                        onValueChange = onStopLossChange,
                        label = "Stop Loss",
                        modifier = Modifier
                            .weight(1f)
                            .testTag("sl_input")
                    )
                }
                PriceField(
                    value = uiState.takeProfitPriceInput,
                    onValueChange = onTakeProfitChange,
                    label = "Target Take Profit (opsional)",
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("tp_input")
                )
                if (uiState.currency == "IDR") {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Mode Lot Saham IDX",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "1 Lot = 100 lembar saham",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Switch(
                            checked = uiState.useIdxLot,
                            onCheckedChange = onToggleIdxLot,
                            modifier = Modifier.testTag("idx_lot_switch")
                        )
                    }
                }
            }
        }

        // Result Card
        Surface(
            shape = RoundedCornerShape(20.dp),
            color = MaterialTheme.colorScheme.surfaceContainerHigh,
            border = BorderStroke(
                1.5.dp,
                if (isRiskHigh) MaterialTheme.colorScheme.error.copy(alpha = 0.6f)
                else MaterialTheme.colorScheme.primary.copy(alpha = 0.55f)
            ),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("sizing_result_card")
        ) {
            Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (isShort) "HASIL (SHORT)" else "HASIL (LONG / BUY)",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = "Jarak SL: ${String.format(Locale.US, "%.2f%%", slPercent)}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        text = "Ukuran Posisi Maksimal",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    val unitDisplay = if (slDistance <= 0.0 || capital <= 0.0) {
                        "—"
                    } else if (uiState.useIdxLot && uiState.currency == "IDR") {
                        "${formatInt(idxLots)} Lot (${formatInt(effectiveUnits)} lbr)"
                    } else {
                        "${formatDecimal(rawUnits)} Unit"
                    }
                    Text(
                        text = unitDisplay,
                        style = MaterialTheme.typography.headlineMedium.copy(fontFamily = JetBrainsMonoFontFamily),
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold
                    )
                }

                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                ResultRow(
                    label = "Batas Rugi Maksimal (1R)",
                    value = formatCurrency(riskMoney, uiState.currency),
                    valueColor = MaterialTheme.colorScheme.error
                )
                ResultRow(
                    label = "Nilai Pembelian Posisi",
                    value = formatCurrency(positionValue, uiState.currency),
                    valueColor = MaterialTheme.colorScheme.onSurface
                )
                ResultRow(
                    label = "Alokasi terhadap Modal",
                    value = String.format(Locale.US, "%.1f%%", allocationPct),
                    valueColor = if (allocationPct > 100.0) MaterialTheme.colorScheme.secondary
                    else MaterialTheme.colorScheme.onSurface
                )

                if (allocationPct > 100.0) {
                    Text(
                        text = "Nilai posisi melebihi 100% modal (butuh margin/leverage atau lebarkan jarak SL).",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.secondary
                    )
                }

                if (rrRatio > 0.0) {
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                    val isGoodRR = rrRatio >= 2.0
                    ResultRow(
                        label = "Estimasi Profit di TP",
                        value = formatCurrency(estProfit, uiState.currency),
                        valueColor = MaterialTheme.colorScheme.primary
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Rasio Risk : Reward",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(5.dp)
                        ) {
                            Icon(
                                imageVector = if (isGoodRR) Icons.Rounded.CheckCircle else Icons.Rounded.Warning,
                                contentDescription = null,
                                tint = if (isGoodRR) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondary,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = String.format(Locale.US, "1 : %.2f (%s)", rrRatio, if (isGoodRR) "Ideal" else "Kurang"),
                                style = MaterialTheme.typography.titleSmall.copy(fontFamily = JetBrainsMonoFontFamily),
                                color = if (isGoodRR) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondary
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun RiskRewardSimSection(
    winRate: Float,
    rewardRatio: Float,
    onWinRateChange: (Float) -> Unit,
    onRewardRatioChange: (Float) -> Unit
) {
    val winProb = winRate / 100f
    val lossProb = 1f - winProb
    val expectancyR = (winProb * rewardRatio) - (lossProb * 1f)
    val breakEvenWinRate = (1f / (1f + rewardRatio)) * 100f
    val total20R = expectancyR * 20f
    val winsIn20 = (20f * winProb).roundToInt()
    val lossesIn20 = 20 - winsIn20

    val positiveColor = MaterialTheme.colorScheme.primary
    val negativeColor = MaterialTheme.colorScheme.error
    val trackColor = MaterialTheme.colorScheme.surfaceContainerHighest

    Surface(
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surfaceContainer,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = "Uji Matematika Win Rate vs R:R",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = "Lihat kenapa trader bisa tetap untung meski sering salah analisa.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Win Rate Kamu", style = MaterialTheme.typography.bodyMedium)
                    Text(
                        "${winRate.roundToInt()}%",
                        style = MaterialTheme.typography.titleMedium.copy(fontFamily = JetBrainsMonoFontFamily),
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                Slider(
                    value = winRate,
                    onValueChange = onWinRateChange,
                    valueRange = 20f..80f
                )
            }

            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Rasio Risk : Reward", style = MaterialTheme.typography.bodyMedium)
                    Text(
                        String.format(Locale.US, "1 : %.1f", rewardRatio),
                        style = MaterialTheme.typography.titleMedium.copy(fontFamily = JetBrainsMonoFontFamily),
                        color = MaterialTheme.colorScheme.secondary
                    )
                }
                Slider(
                    value = rewardRatio,
                    onValueChange = { onRewardRatioChange((it * 2f).roundToInt() / 2f) },
                    valueRange = 1f..5f,
                    colors = SliderDefaults.colors(
                        thumbColor = MaterialTheme.colorScheme.secondary,
                        activeTrackColor = MaterialTheme.colorScheme.secondary
                    )
                )
            }

            // Visual 20-trade outcome Canvas bar
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    text = "Simulasi 20 Transaksi ($winsIn20 Menang • $lossesIn20 Kalah)",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Canvas(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(34.dp)
                ) {
                    val gap = 4.dp.toPx()
                    val count = 20
                    val barWidth = (size.width - gap * (count - 1)) / count
                    for (i in 0 until count) {
                        val isWin = i < winsIn20
                        drawRoundRect(
                            color = if (isWin) positiveColor else negativeColor,
                            topLeft = Offset(i * (barWidth + gap), if (isWin) 0f else size.height * 0.25f),
                            size = Size(barWidth, if (isWin) size.height else size.height * 0.75f),
                            cornerRadius = CornerRadius(4.dp.toPx(), 4.dp.toPx())
                        )
                    }
                }
            }

            Surface(
                shape = RoundedCornerShape(16.dp),
                color = if (expectancyR >= 0f) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f)
                else MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.7f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    ResultRow(
                        label = "Expectancy per Trade",
                        value = String.format(Locale.US, "%+.2fR", expectancyR),
                        valueColor = if (expectancyR >= 0f) positiveColor else negativeColor
                    )
                    ResultRow(
                        label = "Hasil Bersih 20 Trade",
                        value = String.format(Locale.US, "%+.1fR", total20R),
                        valueColor = if (total20R >= 0f) positiveColor else negativeColor
                    )
                    ResultRow(
                        label = "Minimal Win Rate Impas",
                        value = String.format(Locale.US, "%.1f%%", breakEvenWinRate),
                        valueColor = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(6.dp)
                            .clip(RoundedCornerShape(3.dp))
                            .background(trackColor)
                    ) {
                        val progress = (winRate / 100f).coerceIn(0f, 1f)
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(progress)
                                .height(6.dp)
                                .clip(RoundedCornerShape(3.dp))
                                .background(if (expectancyR >= 0f) positiveColor else negativeColor)
                        )
                    }
                    Text(
                        text = if (expectancyR > 0.05f) {
                            "Sistem ini menguntungkan secara statistik jika dijalankan konsisten dengan risiko 1%."
                        } else if (expectancyR < -0.05f) {
                            "Sistem ini merugikan! Naikkan rasio R:R minimal ke 1:2 atau perketat seleksi setup."
                        } else {
                            "Mendekati titik impas (break-even). Tingkatkan disiplin entry agar profit bersih."
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }
    }
}

@Composable
private fun DrawdownRecoverySection(
    drawdownPercent: Float,
    onDrawdownChange: (Float) -> Unit
) {
    val dd = drawdownPercent / 100.0
    val neededGain = (dd / (1.0 - dd)) * 100.0
    val remaining = 100.0 - drawdownPercent

    val samples = listOf(10, 20, 30, 50, 70, 90)
    val barColor = MaterialTheme.colorScheme.error
    val goldColor = MaterialTheme.colorScheme.secondary
    val safeColor = MaterialTheme.colorScheme.primary

    Surface(
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surfaceContainer,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = "Matematika Recovery Drawdown",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = "Alasan terbesar mengapa memotong kerugian kecil wajib hukumnya.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Simulasi Modal Turun", style = MaterialTheme.typography.bodyMedium)
                    Text(
                        "-${drawdownPercent.roundToInt()}%",
                        style = MaterialTheme.typography.titleMedium.copy(fontFamily = JetBrainsMonoFontFamily),
                        color = MaterialTheme.colorScheme.error,
                        fontWeight = FontWeight.Bold
                    )
                }
                Slider(
                    value = drawdownPercent,
                    onValueChange = { onDrawdownChange((it / 5f).roundToInt() * 5f) },
                    valueRange = 5f..90f,
                    colors = SliderDefaults.colors(
                        thumbColor = MaterialTheme.colorScheme.error,
                        activeTrackColor = MaterialTheme.colorScheme.error
                    )
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerHigh,
                    modifier = Modifier.weight(1f)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text("Sisa Modal", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Text(
                            String.format(Locale.US, "%.0f%%", remaining),
                            style = MaterialTheme.typography.headlineMedium.copy(fontFamily = JetBrainsMonoFontFamily),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.7f),
                    modifier = Modifier.weight(1f)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text("Wajib Profit", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onErrorContainer)
                        Text(
                            String.format(Locale.US, "+%.1f%%", neededGain),
                            style = MaterialTheme.typography.headlineMedium.copy(fontFamily = JetBrainsMonoFontFamily),
                            color = MaterialTheme.colorScheme.error
                        )
                    }
                }
            }

            // Exponential Chart
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(
                    text = "Grafik Beban Balik Modal",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                samples.forEach { lossPct ->
                    val gainNeeded = (lossPct.toDouble() / (100.0 - lossPct)) * 100.0
                    val barFraction = (gainNeeded / 900.0).toFloat().coerceIn(0.03f, 1f)
                    val color = when {
                        lossPct <= 20 -> safeColor
                        lossPct <= 40 -> goldColor
                        else -> barColor
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = "-$lossPct%",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.widthIn(min = 42.dp)
                        )
                        Canvas(
                            modifier = Modifier
                                .weight(1f)
                                .height(16.dp)
                        ) {
                            drawRoundRect(
                                color = Color.Gray.copy(alpha = 0.16f),
                                cornerRadius = CornerRadius(6.dp.toPx(), 6.dp.toPx())
                            )
                            drawRoundRect(
                                color = color,
                                size = Size(size.width * barFraction, size.height),
                                cornerRadius = CornerRadius(6.dp.toPx(), 6.dp.toPx())
                            )
                        }
                        Text(
                            text = String.format(Locale.US, "+%.0f%%", gainNeeded),
                            style = MaterialTheme.typography.labelMedium,
                            color = color,
                            modifier = Modifier.widthIn(min = 52.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun PriceField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label, maxLines = 1, overflow = TextOverflow.Ellipsis) },
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
        textStyle = MaterialTheme.typography.bodyLarge.copy(fontFamily = JetBrainsMonoFontFamily),
        shape = RoundedCornerShape(12.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = MaterialTheme.colorScheme.primary,
            unfocusedBorderColor = MaterialTheme.colorScheme.outline
        ),
        modifier = modifier
    )
}

@Composable
private fun ResultRow(
    label: String,
    value: String,
    valueColor: Color
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = value,
            style = MaterialTheme.typography.titleSmall.copy(fontFamily = JetBrainsMonoFontFamily),
            color = valueColor,
            fontWeight = FontWeight.SemiBold
        )
    }
}

private fun formatCurrency(value: Double, currency: String): String {
    return if (currency == "USD") {
        val formatter = NumberFormat.getCurrencyInstance(Locale.US)
        formatter.maximumFractionDigits = 2
        formatter.format(value)
    } else {
        val formatter = NumberFormat.getNumberInstance(Locale.forLanguageTag("id-ID"))
        formatter.maximumFractionDigits = 0
        "Rp${formatter.format(value)}"
    }
}

private fun formatInt(value: Double): String {
    val formatter = NumberFormat.getNumberInstance(Locale.forLanguageTag("id-ID"))
    formatter.maximumFractionDigits = 0
    return formatter.format(value)
}

private fun formatDecimal(value: Double): String {
    return if (value >= 100) String.format(Locale.US, "%.2f", value)
    else String.format(Locale.US, "%.4f", value)
}
