package com.example.uikit

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.uikit.ui.theme.AppTheme
import com.example.uikit.ui.theme.MainTheme


@Composable
fun Checkbox(
    isChecked: Boolean,
    modifier: Modifier = Modifier,
    mainTheme: MainTheme = MainTheme(
        colorScheme = MaterialTheme.colorScheme,
        shapes = MaterialTheme.shapes,
        typography = MaterialTheme.typography
    ),
    onClick: () -> Unit
) {
    Box(
        modifier = modifier
            .size(14.dp)
            .clickable(
                indication = null,
                interactionSource = remember { MutableInteractionSource() },
                onClick = onClick
            ),
        contentAlignment = Alignment.Center
    ) {
        val density = LocalDensity.current

        Checkbox(
            checked = isChecked,
            onCheckedChange = null,
            checkmarkStroke = Stroke(
                width = with(density) { 1.dp.toPx() },
                cap = StrokeCap.Round,
                join = StrokeJoin.Round
            ),
            outlineStroke = Stroke(width = with(density) { 1.dp.toPx() }),
            colors = CheckboxDefaults.colors().copy(
                checkedBoxColor = Color(0x00000000),
                checkedBorderColor = mainTheme.colorScheme.primary,
                checkedCheckmarkColor = mainTheme.colorScheme.primary,
                uncheckedBorderColor = mainTheme.colorScheme.primary
            ),
            modifier = Modifier.scale(14f / 48f)
        )
    }
}

@Composable
@Preview(showBackground = true)
private fun PreviewCheckbox() {
    AppTheme {
        Row {
            Checkbox(false) {}
            Checkbox(true) {}
        }
    }
}
