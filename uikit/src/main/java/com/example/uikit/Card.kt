package com.example.uikit

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.uikit.ui.theme.AppTheme
import com.example.uikit.ui.theme.MainTheme
import com.example.uikit.ui.theme.appGradient

@Composable
fun Card(
    modifier: Modifier = Modifier,
    mainTheme: MainTheme = MainTheme(
        MaterialTheme.colorScheme, MaterialTheme.shapes, MaterialTheme.typography
    ),
    title: String = "Title",
    description: String = "Description",
    content: @Composable () -> Unit
) {
    Box(
        modifier = modifier
            .width(315.dp)
            .height(169.dp)
            .clip(mainTheme.shapes.medium)
            .background(appGradient)
    ) {
        Row {
            Column(
                modifier = Modifier
                    .padding(
                        start = 24.dp,
                        top = 30.dp,
                        bottom = 24.dp
                    )
                    .width(165.dp)
            ) {
                val density = LocalDensity.current

                Text(
                    modifier = Modifier.padding(bottom = 14.dp),
                    text = title,
                    style = mainTheme.typography.titleLarge
                )
                Text(
                    modifier = Modifier.padding(),
                    text = description,
                    style = mainTheme.typography.labelLarge
                )
                Spacer(modifier = Modifier.weight(1f))
                Canvas(Modifier.size(14.dp, 10.dp)) {
                    val strokeWidth = with(density) { 1.dp.toPx() }

                    drawLine(
                        start = Offset(0f, size.height / 2f),
                        end = Offset(size.width, size.height / 2f),
                        color = Color.White,
                        cap = StrokeCap.Round,
                        strokeWidth = strokeWidth
                    )
                    drawLine(
                        start = Offset(size.width - 5f.dp.toPx(), size.height),
                        end = Offset(size.width, size.height / 2f),
                        color = Color.White,
                        cap = StrokeCap.Round,
                        strokeWidth = strokeWidth
                    )
                    drawLine(
                        start = Offset(size.width - 5f.dp.toPx(), 0f),
                        end = Offset(size.width, size.height / 2f),
                        color = Color.White,
                        cap = StrokeCap.Round,
                        strokeWidth = strokeWidth
                    )
                }
            }
            content()
        }
    }
}

@Composable
@Preview
private fun PreviewCard() {
    AppTheme {
        Card(
            title = "Title",
            description =
                "Lorem ipsum dolor sit amet, consectetur adipiscing elit. " +
                "Etiam non semper nulla. Donec vitae ornare enim."
        ) {
            Box(
                modifier = Modifier.size(50.dp).offset(35.dp, 50.dp).background(Color.White)
            )
        }
    }
}
