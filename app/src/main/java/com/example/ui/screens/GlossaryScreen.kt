package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.SearchOff
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.StockGlossaryData
import com.example.model.GlossaryCategory
import com.example.model.StockTerm
import com.example.ui.TradingUiState
import com.example.ui.theme.JetBrainsMonoFontFamily

@Composable
fun GlossaryScreen(
    uiState: TradingUiState,
    onCategorySelected: (GlossaryCategory) -> Unit,
    onSearchChange: (String) -> Unit,
    onTermClick: (StockTerm) -> Unit,
    onToggleBookmark: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val filteredTerms = remember(uiState.selectedGlossaryCategory, uiState.glossarySearchQuery, uiState.bookmarkedTermIds) {
        val query = uiState.glossarySearchQuery.trim().lowercase()
        StockGlossaryData.terms
            .filter { term ->
                val matchesCategory = when (uiState.selectedGlossaryCategory) {
                    GlossaryCategory.ALL -> true
                    GlossaryCategory.SAVED -> term.id in uiState.bookmarkedTermIds
                    else -> term.category == uiState.selectedGlossaryCategory
                }
                val matchesSearch = if (query.isEmpty()) true else {
                    term.term.lowercase().contains(query) ||
                        term.abbreviation.lowercase().contains(query) ||
                        term.shortDefinition.lowercase().contains(query) ||
                        term.detailedExplanation.lowercase().contains(query) ||
                        term.category.label.lowercase().contains(query)
                }
                matchesCategory && matchesSearch
            }
            .sortedBy { it.term.lowercase() }
    }

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 760.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        text = "Kamus Istilah Saham",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = "${StockGlossaryData.terms.size} istilah lengkap BEI, fundamental, teknikal & risiko.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                OutlinedTextField(
                    value = uiState.glossarySearchQuery,
                    onValueChange = onSearchChange,
                    placeholder = {
                        Text(
                            text = "Cari PER, ARA, HAKA, dividen, RSI...",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Rounded.Search,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    },
                    trailingIcon = {
                        if (uiState.glossarySearchQuery.isNotEmpty()) {
                            IconButton(
                                onClick = { onSearchChange("") },
                                modifier = Modifier.testTag("clear_glossary_search_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Close,
                                    contentDescription = stringResource(R.string.action_clear_search)
                                )
                            }
                        }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = MaterialTheme.colorScheme.surfaceContainer,
                        unfocusedContainerColor = MaterialTheme.colorScheme.surfaceContainer,
                        focusedBorderColor = MaterialTheme.colorScheme.primary,
                        unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("search_glossary_input")
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    GlossaryCategory.entries.forEach { category ->
                        val selected = uiState.selectedGlossaryCategory == category
                        val labelText = if (category == GlossaryCategory.SAVED && uiState.bookmarkedTermIds.isNotEmpty()) {
                            "${category.label} (${uiState.bookmarkedTermIds.size})"
                        } else {
                            category.label
                        }
                        FilterChip(
                            selected = selected,
                            onClick = { onCategorySelected(category) },
                            label = {
                                Text(
                                    text = labelText,
                                    style = MaterialTheme.typography.labelLarge
                                )
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                            ),
                            border = FilterChipDefaults.filterChipBorder(
                                enabled = true,
                                selected = selected,
                                borderColor = MaterialTheme.colorScheme.outlineVariant,
                                selectedBorderColor = MaterialTheme.colorScheme.primary
                            ),
                            modifier = Modifier.testTag("glossary_chip_${category.name.lowercase()}")
                        )
                    }
                }
            }

            if (filteredTerms.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(32.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(
                            imageVector = if (uiState.selectedGlossaryCategory == GlossaryCategory.SAVED) {
                                Icons.Outlined.BookmarkBorder
                            } else {
                                Icons.Rounded.SearchOff
                            },
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(48.dp)
                        )
                        Text(
                            text = if (uiState.selectedGlossaryCategory == GlossaryCategory.SAVED) {
                                "Belum ada istilah yang disimpan"
                            } else {
                                "Istilah tidak ditemukan"
                            },
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = if (uiState.selectedGlossaryCategory == GlossaryCategory.SAVED) {
                                "Ketuk ikon bookmark pada istilah saham yang ingin kamu hafalkan."
                            } else {
                                "Coba kata kunci lain seperti 'PBV', 'HAKA', 'breakout', 'cum date', atau 'FOMO'."
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 20.dp, top = 4.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    item {
                        Text(
                            text = "Menampilkan ${filteredTerms.size} istilah (urut A–Z)",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(bottom = 2.dp)
                        )
                    }
                    items(filteredTerms, key = { it.id }) { term ->
                        StockTermCard(
                            term = term,
                            isBookmarked = term.id in uiState.bookmarkedTermIds,
                            onClick = { onTermClick(term) },
                            onBookmarkClick = { onToggleBookmark(term.id) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun StockTermCard(
    term: StockTerm,
    isBookmarked: Boolean,
    onClick: () -> Unit,
    onBookmarkClick: () -> Unit
) {
    val accent = glossaryCategoryColor(term.category)

    Surface(
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surfaceContainer,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onClick)
            .testTag("term_card_${term.id}")
    ) {
        Row(
            modifier = Modifier.padding(start = 14.dp, end = 4.dp, top = 12.dp, bottom = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(10.dp))
                    .background(accent.copy(alpha = 0.14f))
                    .padding(horizontal = 8.dp, vertical = 10.dp)
                    .widthIn(min = 52.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = term.abbreviation,
                    style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFontFamily),
                    color = accent,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1
                )
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(3.dp)
            ) {
                Text(
                    text = term.term,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = term.shortDefinition,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = term.category.label,
                    style = MaterialTheme.typography.labelSmall,
                    color = accent.copy(alpha = 0.9f)
                )
            }

            IconButton(
                onClick = onBookmarkClick,
                modifier = Modifier.testTag("bookmark_term_${term.id}")
            ) {
                Icon(
                    imageVector = if (isBookmarked) Icons.Rounded.Bookmark else Icons.Outlined.BookmarkBorder,
                    contentDescription = stringResource(
                        if (isBookmarked) R.string.action_remove_bookmark else R.string.action_bookmark
                    ),
                    tint = if (isBookmarked) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(21.dp)
                )
            }
        }
    }
}

@Composable
fun glossaryCategoryColor(category: GlossaryCategory): Color = when (category) {
    GlossaryCategory.BASICS -> MaterialTheme.colorScheme.tertiary
    GlossaryCategory.FUNDAMENTAL -> MaterialTheme.colorScheme.primary
    GlossaryCategory.TECHNICAL -> MaterialTheme.colorScheme.secondary
    GlossaryCategory.CORPORATE -> MaterialTheme.colorScheme.primary
    GlossaryCategory.FLOW -> MaterialTheme.colorScheme.tertiary
    GlossaryCategory.RISK_PSY -> MaterialTheme.colorScheme.error
    else -> MaterialTheme.colorScheme.primary
}
