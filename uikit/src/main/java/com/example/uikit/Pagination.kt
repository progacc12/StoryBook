package com.example.uikit

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.uikit.ui.theme.AppTheme
import com.example.uikit.ui.theme.MainTheme


@Composable
fun Pagination(
    modifier: Modifier = Modifier,
    mainTheme: MainTheme = MainTheme(
        MaterialTheme.colorScheme, MaterialTheme.shapes, MaterialTheme.typography
    ),
    selected: Int = 0
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        for(i in 0..2)
            Box(
                modifier = Modifier
                    .size(10.dp)
                    .clip(mainTheme.shapes.extraLarge)
                    .alpha(if(i == selected) 1f else 0.6f)
                    .background(mainTheme.colorScheme.primary)
            )
    }
}

@Composable
@Preview
private fun PreviewPagination() {
    AppTheme {
        Pagination()
    }
}
