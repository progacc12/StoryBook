package com.example.uikit

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import com.example.uikit.ui.theme.AppTheme
import com.example.uikit.ui.theme.MainTheme

@Composable
fun Select(
    data: String,
    expanded: Boolean,
    onClick: () -> Unit,
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
    mainTheme: MainTheme = MainTheme(
        MaterialTheme.colorScheme,
        MaterialTheme.shapes,
        MaterialTheme.typography.copy(
            bodySmall = MaterialTheme.typography.bodySmall.copy(Color.Black),
            labelMedium =
                MaterialTheme.typography.labelMedium.copy(MaterialTheme.colorScheme.primary)
        )
    ),
    offset: DpOffset = DpOffset(0.dp, 4.dp),
    content: @Composable ColumnScope.() -> Unit
) {
    Column(modifier = modifier) {
        Text(
            text = "FROM",
            style = mainTheme.typography.labelMedium,
            modifier = Modifier.padding(bottom = 10.dp)
        )
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = data,
                style = mainTheme.typography.bodySmall
            )
            Box(
                modifier = Modifier.padding(start = 16.dp)
            ) {
                val density = LocalDensity.current

                Canvas(
                    Modifier
                        .size(8.dp, 4.dp)
                        .clickable(
                            indication = null,
                            interactionSource = remember { MutableInteractionSource() },
                            onClick = onClick
                        )
                ) {
                    val strokeWidth = with(density) { 1.dp.toPx() }

                    drawLine(
                        start = Offset(0f, 0f),
                        end = Offset(size.width / 2, size.height),
                        color = mainTheme.colorScheme.primary,
                        strokeWidth = strokeWidth,
                        cap = StrokeCap.Round
                    )
                    drawLine(
                        start = Offset(size.width, 0f),
                        end = Offset(size.width / 2, size.height),
                        color = mainTheme.colorScheme.primary,
                        strokeWidth = strokeWidth,
                        cap = StrokeCap.Round
                    )
                }
                DropdownMenu(
                    expanded = expanded,
                    onDismissRequest = onDismissRequest,
                    offset = offset,
                    content = content
                )
            }
        }
    }
}

@Composable
@Preview(showBackground = true)
private fun PreviewSelect() {
    AppTheme {
        Select("Placeholder", true, {}, {}) {}
    }
}
