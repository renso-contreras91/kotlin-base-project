package com.pe.common.ui.components

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import com.pe.common.ui.ext.nunitoFamily
import com.pe.common.ui.theme.Dimens
import com.pe.common.ui.theme.TextSize
import com.pe.common.ui.theme.YalaTheme

enum class ButtonType {
    Primary,
    Secondary,
    Tertiary
}

@Composable
fun ComponentButton(
    modifier: Modifier = Modifier,
    type: ButtonType = ButtonType.Primary,
    colors: ButtonColors? = null,
    height: Dp = Dimens.Component.buttonHeight,
    isFillMaxWidth: Boolean = true,
    roundedCornerSize: Dp = Dimens.Shape.field,
    isEnabled: Boolean = true,
    contentPadding: PaddingValues = ButtonDefaults.ContentPadding,
    textValue: String,
    onClickBtn: () -> Unit
) {
    //background(colorResource(com.pe.common.R.color.black) )
    val shape = RoundedCornerShape(size = roundedCornerSize)

    val sizeModifier = if (isFillMaxWidth) {
        modifier.fillMaxWidth()
    } else {
        modifier
    }.height(height = height)

    val label: @Composable () -> Unit = {
        Text(
            text = textValue,
            style = TextStyle(
                fontSize = TextSize.bodyMedium,
                fontFamily = nunitoFamily,
                fontStyle = FontStyle.Normal
            )
        )
    }

    when (type) {
        ButtonType.Primary -> {
            Button(
                modifier = sizeModifier,
                onClick = onClickBtn,
                enabled = isEnabled,
                colors = colors ?: ButtonDefaults.buttonColors(contentColor = Color.White),
                shape = shape,
                contentPadding = contentPadding,
                content = {
                    label()
                }
            )
        }

        ButtonType.Secondary -> {
            OutlinedButton(
                modifier = sizeModifier,
                onClick = onClickBtn,
                enabled = isEnabled,
                colors = colors ?: ButtonDefaults.outlinedButtonColors(),
                shape = shape,
                contentPadding = contentPadding,
                content = {
                    label()
                }
            )
        }

        ButtonType.Tertiary -> {
            TextButton(
                modifier = sizeModifier,
                onClick = onClickBtn,
                enabled = isEnabled,
                colors = colors ?: ButtonDefaults.outlinedButtonColors(),
                shape = shape,
                contentPadding = contentPadding,
                content = {
                    label()
                }
            )
        }
    }
}

@Preview(showBackground = false, name = "Primary")
@Composable
fun PreviewComponentButton() {
    YalaTheme(darkTheme = false) {
        Surface(color = MaterialTheme.colorScheme.background) {
            ComponentButton(
                type = ButtonType.Primary,
                textValue = "Primary"
            ) {}
        }
    }
}