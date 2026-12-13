package com.example.uikit

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.uikit.ui.theme.AppTheme
import com.example.uikit.ui.theme.MainTheme


@Composable
fun TertiaryButton(
    text: String,
    modifier: Modifier = Modifier,
    mainTheme: MainTheme = MainTheme(
        MaterialTheme.colorScheme,
        MaterialTheme.shapes,
        MaterialTheme.typography.copy(
            bodyLarge = MaterialTheme.typography.bodyLarge.copy(
                color = Color.Black
            )
        )
    ),
    icon: @Composable () -> Unit
) {
    Row(modifier = modifier, verticalAlignment = Alignment.CenterVertically) {
        icon()
        Text(
            modifier = Modifier.padding(start = 25.dp),
            text = text,
            style = mainTheme.typography.bodyLarge
        )
    }
}

@Composable
@Preview(showBackground = true)
private fun PreviewTertiaryButton() {
    AppTheme {
        TertiaryButton("Placeholder") {
            Box(Modifier.size(16.dp).background(Color.Black))
        }
    }
}
