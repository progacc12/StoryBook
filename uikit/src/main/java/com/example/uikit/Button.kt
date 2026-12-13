package com.example.uikit

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.uikit.ui.theme.AppTheme
import com.example.uikit.ui.theme.MainTheme
import com.example.uikit.ui.theme.appGradient


@Composable
fun Button(
    text: String,
    modifier: Modifier = Modifier,
    mainTheme: MainTheme = MainTheme(
        MaterialTheme.colorScheme,
        MaterialTheme.shapes,
        MaterialTheme.typography.copy(
            titleLarge = MaterialTheme.typography.titleLarge.copy(fontSize = 14.sp)
        )
    ),
    onClick: () -> Unit = { }
) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .width(210.dp)
            .height(58.dp)
            .clip(mainTheme.shapes.extraLarge)
            .background(appGradient)
            .clickable(onClick = onClick)
    ) {
        Text(
            text = text,
            style = mainTheme.typography.titleLarge
        )
    }
}

@Composable
@Preview
private fun PreviewButton() {
    AppTheme {
        Button("Placeholder")
    }
}
