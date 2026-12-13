package com.example.uikit

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.uikit.ui.theme.AppTheme
import com.example.uikit.ui.theme.MainTheme
import com.example.uikit.ui.theme.appGradient

@Composable
fun TextField(
    modifier: Modifier = Modifier,
    mainTheme: MainTheme = MainTheme(
        colorScheme = MaterialTheme.colorScheme,
        shapes = MaterialTheme.shapes,
        typography = MaterialTheme.typography.copy(
            bodySmall = MaterialTheme.typography.bodySmall.copy(color = Color.Black)
        ),
    ),
    text: TextFieldState = TextFieldState(initialText = ""),
    placeholder: String = "Input text...",
    icon: @Composable (() -> Unit)? = null
) {
    BasicTextField(
        modifier = modifier,
        state = text,
        textStyle = mainTheme.typography.bodySmall,
        cursorBrush = SolidColor(Color.Blue),
        decorator = { innerTextField ->
            Column {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(modifier = Modifier.weight(1f)) {
                        if (text.text.isEmpty()) {
                            Text(
                                text = placeholder,
                                style = mainTheme.typography.bodySmall
                            )
                        }
                        innerTextField()
                    }
                    icon?.invoke()
                }
                Box(
                    modifier = modifier
                        .padding(top = 8.dp)
                        .fillMaxWidth()
                        .height(1.dp)
                        .background(brush = appGradient)
                )
            }
        }
    )
}

@Composable
@Preview(showBackground = true)
private fun PreviewTextField() {
    AppTheme {
        TextField {
            Box(
                Modifier
                    .background(Color.Black)
                    .size(15.dp)
            )
        }
    }
}
