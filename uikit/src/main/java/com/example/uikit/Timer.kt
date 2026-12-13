package com.example.uikit

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.uikit.ui.theme.AppTheme
import com.example.uikit.ui.theme.MainTheme
import com.example.uikit.ui.theme.appGradient


@Composable
fun Timer(
    modifier: Modifier = Modifier,
    mainTheme: MainTheme = MainTheme(
        MaterialTheme.colorScheme, MaterialTheme.shapes, MaterialTheme.typography
    ),
    title: String = "Timer",
    timeInSeconds: Int = 0,
) {
    val formattedTime = run {
        fun formatPart(part: Int): String = (if(part > 9) "" else "0") + "$part"

        val fullMinutes = timeInSeconds / 60
        val formattedMinutes = formatPart(fullMinutes)

        val remainingSeconds = timeInSeconds % 60
        val formattedSeconds = formatPart(remainingSeconds)

        "$formattedMinutes:$formattedSeconds"
    }
    Box(
        modifier = modifier
            .width(295.dp)
            .height(100.dp)
            .clip(mainTheme.shapes.medium)
            .background(appGradient),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier.padding(7.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = title,
                style = mainTheme.typography.bodySmall,
                modifier = Modifier.weight(1f)
            )
            Text(
                text = formattedTime,
                style = mainTheme.typography.displayLarge,
                modifier = Modifier.weight(1.7f)
            )
        }
    }
}

@Composable
@Preview
private fun PreviewTimer() {
    AppTheme {
        Timer()
    }
}

