package com.example.uikit

import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.example.uikit.ui.theme.AppTheme
import com.example.uikit.ui.theme.MainTheme
import com.example.uikit.ui.theme.appGradient


private class BumpShape(
    private val bumpWidth: Dp = 150.dp,
    private val bumpHeight: Dp = 28.dp
) : Shape {
    override fun createOutline(
        size: Size,
        layoutDirection: LayoutDirection,
        density: Density
    ): Outline {
        val bw = with(density) { bumpWidth.toPx() }
        val bh = with(density) { bumpHeight.toPx() }
        val cx = size.width / 2

        val path = Path().apply {
            moveTo(0f, bh)
            lineTo(cx - bw / 2, bh)
            cubicTo(cx-50f, bh, cx-70f, 15f, cx, 15f)
            cubicTo(cx+70f, 15f, cx+50f, bh, cx+bw/2, bh)
            lineTo(size.width, bh)
            lineTo(size.width, size.height)
            lineTo(0f, size.height)
            close()
        }
        return Outline.Generic(path)
    }
}

@Composable
private fun BottomBarButton(
    modifier: Modifier,
    label: String,
    @DrawableRes icon: Int,
    onClick: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier.clickable(
            indication = null,
            interactionSource = remember { MutableInteractionSource() },
            onClick = onClick
        )
    ) {
        Icon(
            modifier = Modifier.padding(bottom = 2.dp),
            painter = painterResource(icon),
            contentDescription = null,
            tint = Color.White
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelLarge
        )
    }
}

@Composable
fun BottomBar(
    modifier: Modifier = Modifier,
    mainTheme: MainTheme = MainTheme(
        colorScheme = MaterialTheme.colorScheme,
        shapes = MaterialTheme.shapes,
        typography = MaterialTheme.typography
    ),
    onClicks: Array<() -> Unit>
) {
    Box(
        modifier
            .size(375.dp, 110.dp)
            .background(appGradient, BumpShape())
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .offset(y = 15.dp)
                .size(56.dp)
                .border(5.dp, Color.White, mainTheme.shapes.extraLarge)
                .align(Alignment.TopCenter)
                .clickable(
                    indication = null,
                    interactionSource = remember { MutableInteractionSource() },
                    onClick = onClicks[2]
                )
        ) {
            Icon(
                painter = painterResource(R.drawable.schedule),
                contentDescription = null,
                tint = Color.White
            )
        }
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    start = 20.dp,
                    end = 20.dp,
                    top = 45.dp
                )
        ) {
            MaterialTheme(
                mainTheme.colorScheme, mainTheme.shapes, mainTheme.typography
            ) {
                BottomBarButton(
                    Modifier.padding(end = 26.dp),
                    "Statistics",
                    R.drawable.statistics_icon,
                    onClicks[0]
                )
                BottomBarButton(
                    Modifier.padding(end = 114.dp),
                    "Discover",
                    R.drawable.location_pin,
                    onClicks[1])
                BottomBarButton(
                    Modifier.padding(end = 38.dp),
                    "Chat",
                    R.drawable.chat,
                    onClicks[3]
                )
                BottomBarButton(
                    Modifier,
                    "Profile",
                    R.drawable.profile,
                    onClicks[4]
                )
            }
        }
    }
}

@Composable
@Preview
private fun PreviewBottomBar() {
    AppTheme {
        BottomBar(onClicks = arrayOf({}, {}, {}, {}, {}))
    }
}
