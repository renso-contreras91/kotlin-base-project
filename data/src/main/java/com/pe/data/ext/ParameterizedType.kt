package com.pe.data.ext

import com.google.gson.reflect.TypeToken
import java.lang.reflect.Type

inline fun <reified T> javaTypeOf(): Type = object : TypeToken<T>() {}.type
