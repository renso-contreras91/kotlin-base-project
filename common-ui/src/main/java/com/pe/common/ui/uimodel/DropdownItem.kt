package com.pe.common.ui.uimodel

import com.pe.common.EMPTY_STRING

interface DropdownItem {
    val itemId: String
    val itemName: String
    val itemSubTitle: String get() = EMPTY_STRING
}