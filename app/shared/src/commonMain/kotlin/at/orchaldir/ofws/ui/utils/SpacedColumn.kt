package at.orchaldir.ofws.ui.utils

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
fun SpacedMainColumn(
    modifier: Modifier = Modifier,
    horizontalAlignment: Alignment.Horizontal = Alignment.CenterHorizontally,
    spacedBy: Dp = 10.dp,
    content: @Composable () -> Unit,
) = SpacedColumn(
    modifier
        .padding(20.dp)
        .verticalScroll(rememberScrollState()),
    horizontalAlignment,
    spacedBy,
    content,
)

@Composable
fun SpacedColumn(
    modifier: Modifier = Modifier,
    horizontalAlignment: Alignment.Horizontal = Alignment.CenterHorizontally,
    spacedBy: Dp = 10.dp,
    content: @Composable () -> Unit,
) = Column(
    modifier = modifier.fillMaxWidth(),
    horizontalAlignment = horizontalAlignment,
    verticalArrangement = Arrangement.spacedBy(spacedBy),
) {
    content()
}

@Composable
fun SpacedLazyColumn(
    modifier: Modifier = Modifier,
    maxHeight: Dp = 1000.dp,
    spacedBy: Dp = 10.dp,
    content: LazyListScope.() -> Unit,
) = LazyColumn(
    modifier = modifier
        .fillMaxWidth()
        // needed to avoid the exception "Vertically scrollable component was measured with an infinity maximum height constraints"
        .heightIn(max = maxHeight),
    horizontalAlignment = Alignment.CenterHorizontally,
    verticalArrangement = Arrangement.spacedBy(spacedBy),
) {
    content()
}