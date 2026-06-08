package com.pe.common.ui.components

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.ArrowDropUp
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.focusProperties
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
import com.pe.common.EMPTY_STRING
import com.pe.common.NUMBER_ONE
import com.pe.common.ui.R
import com.pe.common.ui.enums.InputTypeEnum
import com.pe.common.ui.ext.nunitoFamily
import com.pe.common.ui.theme.Dimens
import com.pe.common.ui.theme.TextSize
import com.pe.common.ui.theme.YalaTheme

@Composable
fun ComponentBasicTextField(
    modifier: Modifier = Modifier,
    textValue: String = EMPTY_STRING,
    textTitle: String = EMPTY_STRING,
    textPlaceHolder: String = EMPTY_STRING,
    messageError: String = EMPTY_STRING,
    isError: Boolean = false,
    isOpened: Boolean = false,
    disableError: Boolean = false,
    disableClear: Boolean = false,
    singleLine: Boolean = true,
    isEnabled: Boolean = true,
    isReadOnly: Boolean = false,
    isFocusable: Boolean = true,
    maxLength: Int = Int.MAX_VALUE,
    maxLines: Int = Int.MAX_VALUE,
    textAlign: TextAlign = TextAlign.Start,
    fontSize: TextUnit = TextSize.bodyMedium,
    fontWeight: FontWeight = FontWeight.Normal,
    overflow: TextOverflow = TextOverflow.Ellipsis,
    inputTypeEnum: InputTypeEnum = InputTypeEnum.ALL,
    textColor: Color = MaterialTheme.colorScheme.onSurface,
    titleFocusedColor: Color = MaterialTheme.colorScheme.primary,
    leadingIcon: (@Composable () -> Unit)? = null,
    onValueChange: ((value: String) -> Unit)? = null,
    onOpenedValue: ((value: Boolean) -> Unit)? = null,
    onFocusChanged: ((value: Boolean) -> Unit)? = null,
    keyboardOptions: KeyboardOptions = KeyboardOptions(),
    keyboardActions: KeyboardActions = KeyboardActions()
) {
    var isPasswordVisible by remember {
        mutableStateOf(value = false)
    }
    var hasFocus by remember {
        mutableStateOf(value = false)
    }

    val interactionSource = remember {
        MutableInteractionSource()
    }

    val mergedTextStyle = LocalTextStyle.current.merge(
        other = TextStyle(
            fontSize = fontSize,
            fontFamily = nunitoFamily,
            fontWeight = fontWeight,
            color = if (isEnabled) {
                textColor
            } else {
                textColor.copy(alpha = 0.38f)
            },
            textAlign = textAlign
        )
    )

    val isVisuallyFocused = hasFocus || isOpened

    val titleColor = when {
        isError && !disableError -> MaterialTheme.colorScheme.error
        isVisuallyFocused -> titleFocusedColor
        else -> MaterialTheme.colorScheme.onSurface
    }

    val borderColor = when {
        isError && !disableError -> MaterialTheme.colorScheme.error
        isVisuallyFocused -> titleFocusedColor
        else -> MaterialTheme.colorScheme.outline
    }

    val cursorBrush = if (isEnabled) {
        SolidColor(value = MaterialTheme.colorScheme.primary)
    } else {
        SolidColor(value = Color.Transparent)
    }

    val visual = if (inputTypeEnum == InputTypeEnum.PASSWORD && !isPasswordVisible) {
        PasswordVisualTransformation()
    } else {
        VisualTransformation.None
    }

    val effectiveKeyboardOptions = if (inputTypeEnum == InputTypeEnum.PASSWORD) {
        keyboardOptions.copy(keyboardType = KeyboardType.Password)
    } else {
        keyboardOptions
    }

    val trailing: (@Composable () -> Unit)? = when {
        inputTypeEnum == InputTypeEnum.PASSWORD -> {
            {
                IconButton(
                    enabled = isEnabled,
                    onClick = { isPasswordVisible = !isPasswordVisible }
                ) {
                    Icon(
                        imageVector = if (isPasswordVisible) {
                            ImageVector.vectorResource(id = R.drawable.ic_visibility_on_eye)
                        } else {
                            ImageVector.vectorResource(id = R.drawable.ic_visibility_off_eye)
                        },
                        tint = if (isError && !disableError) {
                            MaterialTheme.colorScheme.error
                        } else {
                            LocalContentColor.current
                        },
                        contentDescription = null
                    )
                }
            }
        }

        isError && !disableError -> {
            {
                Icon(
                    imageVector = Icons.Filled.Warning,
                    tint = MaterialTheme.colorScheme.error,
                    contentDescription = null
                )
            }
        }

        inputTypeEnum == InputTypeEnum.ALL && textValue.isNotBlank() && !disableClear && isEnabled -> {
            {
                IconButton(
                    enabled = isEnabled,
                    onClick = {
                        onValueChange?.invoke(EMPTY_STRING)
                    }
                ) {
                    Icon(
                        imageVector = Icons.Filled.Clear,
                        contentDescription = null
                    )
                }
            }
        }

        inputTypeEnum == InputTypeEnum.DROPDOWN -> {
            {
                Box(
                    modifier = Modifier
                        .size(Dimens.Icon.xs)
                        .clickable(
                            enabled = isEnabled,
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null
                        ) {
                            onOpenedValue?.invoke(!isOpened)
                        },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = if (isOpened) {
                            Icons.Filled.ArrowDropUp
                        } else {
                            Icons.Filled.ArrowDropDown
                        },
                        contentDescription = null,
                        tint = when {
                            !isEnabled -> LocalContentColor.current.copy(alpha = 0.38f)
                            isError && !disableError -> MaterialTheme.colorScheme.error
                            else -> LocalContentColor.current
                        }
                    )
                }
            }
        }

        else -> null
    }

    Column(modifier = modifier.fillMaxWidth()) {
        if (textTitle.isNotBlank()) {
            Text(
                text = textTitle,
                style = TextStyle(
                    fontSize = fontSize,
                    fontFamily = nunitoFamily,
                    fontWeight = FontWeight.Normal,
                    color = titleColor
                ),
                maxLines = 1,
                overflow = overflow
            )
            Spacer(
                modifier = Modifier
                    .height(height = Dimens.Spacing.xxs)
            )
        }

        BasicTextField(
            value = textValue,
            onValueChange = { new ->
                val safe = when {
                    inputTypeEnum == InputTypeEnum.CODE -> {
                        val added = new.replace(
                            oldValue = textValue,
                            newValue = EMPTY_STRING,
                            ignoreCase = false
                        )
                        added.take(n = 1)
                    }

                    maxLength != Int.MAX_VALUE -> {
                        val cp = new.codePointCount(
                            beginIndex = 0,
                            endIndex = new.length
                        )
                        if (cp <= maxLength) {
                            new
                        } else {
                            textValue
                        }
                    }

                    else -> {
                        new
                    }
                }
                onValueChange?.invoke(safe)
            },
            modifier = Modifier
                .fillMaxWidth()
                .then(
                    other = if (singleLine) {
                        Modifier.height(height = Dimens.Component.fieldHeight)
                    } else {
                        Modifier.heightIn(min = Dimens.Component.fieldHeight)
                    }
                )
                .then(
                    other = if (!isFocusable) {
                        Modifier.focusProperties { canFocus = false }
                    } else {
                        Modifier
                    }
                )
                .onFocusChanged { focusState ->
                    val effectiveFocus = focusState.isFocused && isFocusable
                    hasFocus = effectiveFocus
                    onFocusChanged?.invoke(effectiveFocus)
                }
                .border(
                    width = Dimens.Stroke.divider,
                    color = borderColor,
                    shape = RoundedCornerShape(size = Dimens.Shape.field)
                )
                .padding(
                    horizontal = Dimens.Spacing.lg,
                    vertical = Dimens.Spacing.md
                ),
            enabled = isEnabled,
            readOnly = isReadOnly,
            textStyle = mergedTextStyle,
            singleLine = singleLine,
            maxLines = if (singleLine) {
                NUMBER_ONE
            } else {
                maxLines
            },
            visualTransformation = visual,
            keyboardOptions = effectiveKeyboardOptions,
            keyboardActions = keyboardActions,
            cursorBrush = cursorBrush,
            interactionSource = interactionSource,
            decorationBox = { innerTextField ->
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.wrapContentHeight()
                ) {
                    if (leadingIcon != null) {
                        leadingIcon()
                        Spacer(
                            modifier = Modifier
                                .width(width = Dimens.Spacing.sm)
                        )
                    }
                    Box(
                        modifier = Modifier
                            .weight(weight = 1f),
                        contentAlignment = Alignment.CenterStart
                    ) {
                        if (textValue.isEmpty() && textPlaceHolder.isNotBlank()) {
                            Text(
                                modifier = Modifier.fillMaxWidth(),
                                text = textPlaceHolder,
                                style = TextStyle(
                                    fontSize = TextSize.bodyMedium,
                                    fontFamily = nunitoFamily,
                                    fontWeight = FontWeight.Normal,
                                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f),
                                    textAlign = textAlign
                                ),
                                maxLines = 1,
                                overflow = overflow
                            )
                        }
                        innerTextField()
                    }
                    if (trailing != null) {
                        Spacer(
                            modifier = Modifier
                                .width(width = Dimens.Spacing.sm)
                        )
                        trailing()
                    }
                }
            }
        )

        if (isError && !disableError && messageError.isNotBlank()) {
            Spacer(
                modifier = Modifier.height(
                    height = Dimens.Spacing.xxs
                )
            )
            Text(
                modifier = Modifier.fillMaxWidth(),
                text = messageError,
                style = TextStyle(
                    fontSize = TextSize.bodyMedium,
                    fontFamily = nunitoFamily,
                    fontWeight = FontWeight.Normal,
                    color = MaterialTheme.colorScheme.error,
                    textAlign = textAlign
                )
            )
        }
    }
}

@Preview(
    showSystemUi = false,
    showBackground = false,
    name = "Light mode"
)
@Composable
fun ComponentBasicTextFieldPreview() {
    YalaTheme(
        darkTheme = false
    ) {
        Surface(
            color = MaterialTheme.colorScheme.background
        ) {
            ComponentBasicTextField(
                textValue = "Text",
                textTitle = "Title"
            )
        }
    }
}