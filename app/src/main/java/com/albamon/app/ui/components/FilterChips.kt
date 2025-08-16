package com.albamon.app.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.albamon.app.data.model.Filter
import com.albamon.app.data.model.FilterType
import com.albamon.app.data.model.SampleData

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FilterChips(
    selectedFilters: List<Filter>,
    onFilterSelected: (Filter) -> Unit,
    modifier: Modifier = Modifier
) {
    val availableFilters = SampleData.sampleFilters
    
    LazyRow(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = PaddingValues(horizontal = 4.dp)
    ) {
        items(availableFilters) { filter ->
            val isSelected = selectedFilters.any { it.id == filter.id }
            
            FilterChip(
                onClick = { onFilterSelected(filter) },
                label = { Text(filter.name) },
                selected = isSelected,
                modifier = Modifier.wrapContentWidth()
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FilterChipsPreview() {
    val sampleSelectedFilters = listOf(
        Filter("seoul", "서울", FilterType.LOCATION, true),
        Filter("cafe", "카페", FilterType.JOB_TYPE, true)
    )
    
    FilterChips(
        selectedFilters = sampleSelectedFilters,
        onFilterSelected = {}
    )
}
