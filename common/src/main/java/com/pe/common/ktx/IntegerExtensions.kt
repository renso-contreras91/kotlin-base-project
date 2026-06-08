package com.pe.common.ktx

import com.pe.common.NUMBER_ONE
import com.pe.common.NUMBER_ZERO

fun Int?.orZero(): Int {
    return this ?: NUMBER_ZERO
}

fun Int?.orNegative(): Int {
    return this ?: (NUMBER_ONE.times(other = -1))
}