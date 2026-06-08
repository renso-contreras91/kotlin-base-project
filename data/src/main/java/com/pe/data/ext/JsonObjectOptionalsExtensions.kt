package com.pe.data.ext

import com.google.gson.JsonDeserializationContext
import com.google.gson.JsonObject
import com.google.gson.JsonParseException
import com.google.gson.reflect.TypeToken
import com.pe.common.utils.firebase.CrashlyticsLogger
import com.pe.data.utils.DataUtils
import timber.log.Timber

/* Example
val element = jsonObject.get("field")
when {
    element == null -> println("El campo 'field' no existe")
    element.isJsonNull -> println("El campo 'field' existe pero su valor es null")
    else -> println("El campo 'field' existe y tiene un valor válido")
}
 */

fun JsonObject.getStringOrNull(
    field: String
): String? {
    val isDebug = DataUtils.isDebug()
    val element = this.get(field)
    if (element == null) {
        return null
    }
    if (element.isJsonNull) {
        return null
    }
    if (element.isJsonPrimitive && element.asJsonPrimitive.isString) {
        return try {
            element.asString
        } catch (e: Exception) {
            Timber.e(t = e)
            val ex = JsonParseException("Error parsing string field '$field': ${e.message}")
            if (isDebug) {
                throw ex
            } else {
                CrashlyticsLogger.recordException(throwable = ex)
                return null
            }
        }
    }
    val ex = JsonParseException("Invalid string field: '$field'. Expected JsonString but got ${element.javaClass.simpleName}")
    if (isDebug) {
        throw ex
    } else {
        CrashlyticsLogger.recordException(throwable = ex)
        return null
    }
}

fun JsonObject.getIntOrNull(
    field: String
): Int? {
    val isDebug = DataUtils.isDebug()
    val element = this.get(field)
    if (element == null) {
        return null
    }
    if (element.isJsonNull) {
        return null
    }
    if (element.isJsonPrimitive && element.asJsonPrimitive.isNumber) {
        return try {
            element.asInt
        } catch (e: Exception) {
            Timber.e(t = e)
            val ex = JsonParseException("Error parsing int field '$field': ${e.message}")
            if (isDebug) {
                throw ex
            } else {
                CrashlyticsLogger.recordException(throwable = ex)
                return null
            }
        }
    }
    val ex = JsonParseException("Invalid int field: '$field'. Expected JsonNumber but got ${element.javaClass.simpleName}")
    if (isDebug) {
        throw ex
    } else {
        CrashlyticsLogger.recordException(throwable = ex)
        return null
    }
}

fun JsonObject.getFloatOrNull(
    field: String
): Float? {
    val isDebug = DataUtils.isDebug()
    val element = this.get(field)
    if (element == null) {
        return null
    }
    if (element.isJsonNull) {
        return null
    }
    if (element.isJsonPrimitive && element.asJsonPrimitive.isNumber) {
        return try {
            element.asFloat
        } catch (e: Exception) {
            Timber.e(t = e)
            val ex = JsonParseException("Error parsing float field '$field': ${e.message}")
            if (isDebug) {
                throw ex
            } else {
                CrashlyticsLogger.recordException(throwable = ex)
                return null
            }
        }
    }
    val ex = JsonParseException("Invalid float field: '$field'. Expected JsonNumber but got ${element.javaClass.simpleName}")
    if (isDebug) {
        throw ex
    } else {
        CrashlyticsLogger.recordException(throwable = ex)
        return null
    }
}

fun JsonObject.getLongOrNull(
    field: String
): Long? {
    val isDebug = DataUtils.isDebug()
    val element = this.get(field)
    if (element == null) {
        return null
    }
    if (element.isJsonNull) {
        return null
    }
    if (element.isJsonPrimitive && element.asJsonPrimitive.isNumber) {
        return try {
            element.asLong
        } catch (e: Exception) {
            Timber.e(t = e)
            val ex = JsonParseException("Error parsing long field '$field': ${e.message}")
            if (isDebug) {
                throw ex
            } else {
                CrashlyticsLogger.recordException(throwable = ex)
                return null
            }
        }
    }
    val ex = JsonParseException("Invalid long field: '$field'. Expected JsonNumber but got ${element.javaClass.simpleName}")
    if (isDebug) {
        throw ex
    } else {
        CrashlyticsLogger.recordException(throwable = ex)
        return null
    }
}

fun JsonObject.getBooleanOrNull(
    field: String
): Boolean? {
    val isDebug = DataUtils.isDebug()
    val element = this.get(field)
    if (element == null) {
        return null
    }
    if (element.isJsonNull) {
        return null
    }
    if (element.isJsonPrimitive && element.asJsonPrimitive.isBoolean) {
        return element.asBoolean
    }
    val ex = JsonParseException("Invalid boolean field: '$field'. Expected JsonBoolean but got ${element.javaClass.simpleName}")
    if (isDebug) {
        throw ex
    } else {
        CrashlyticsLogger.recordException(throwable = ex)
        return null
    }
}

fun <T> JsonObject.getObjectOrNull(
    field: String,
    context: JsonDeserializationContext,
    clazz: Class<T>
): T? {
    val isDebug = DataUtils.isDebug()
    val element = this.get(field)
    if (element == null) {
        return null
    }
    if (element.isJsonNull) {
        return null
    }
    if (element.isJsonObject) {
        return try {
            context.deserialize(element, clazz)
        } catch (e: Exception) {
            Timber.e(t = e)
            val ex = JsonParseException("Error deserializing object field '$field': ${e.message}")
            if (isDebug) {
                throw ex
            } else {
                CrashlyticsLogger.recordException(throwable = ex)
                return null
            }
        }
    }
    val ex = JsonParseException("Invalid object field: '$field'. Expected JsonObject but got ${element.javaClass.simpleName}")
    if (isDebug) {
        throw ex
    } else {
        CrashlyticsLogger.recordException(throwable = ex)
        return null
    }
}

inline fun <reified T> JsonObject.getListOrNull(
    field: String,
    context: JsonDeserializationContext
): List<T>? {
    val isDebug = DataUtils.isDebug()
    val element = this.get(field)
    if (element == null) {
        return null
    }
    if (element.isJsonNull) {
        return null
    }
    if (element.isJsonArray) {
        return try {
            val type = object : TypeToken<List<T>>() {}.type
            context.deserialize<List<T>>(element, type)
        } catch (e: Exception) {
            Timber.e(t = e)
            val ex = JsonParseException("Error deserializing list field '$field': ${e.message}")
            if (isDebug) {
                throw ex
            } else {
                CrashlyticsLogger.recordException(throwable = ex)
                return null
            }
        }
    }
    val ex = JsonParseException("Invalid list field: '$field'. Expected JsonArray but got ${element.javaClass.simpleName}")
    if (isDebug) {
        throw ex
    } else {
        CrashlyticsLogger.recordException(throwable = ex)
        return null
    }
}

inline fun <reified T : Enum<T>> JsonObject.getEnumOrNull(
    field: String
): T? {
    val isDebug = DataUtils.isDebug()
    val element = this.get(field)
    if (element == null) {
        return null
    }
    if (element.isJsonNull) {
        return null
    }
    if (element.isJsonPrimitive && element.asJsonPrimitive.isString) {
        val rawValue = element.asString
        return try {
            enumValueOf<T>(rawValue.uppercase())
        } catch (e: Exception) {
            Timber.e(t = e)
            val ex = JsonParseException("Invalid value for enum '${T::class.simpleName}': '$rawValue'")
            if (isDebug) {
                throw ex
            } else {
                CrashlyticsLogger.recordException(throwable = ex)
                return null
            }
        }
    }
    val ex = JsonParseException("Invalid enum field: '$field'")
    if (isDebug) {
        throw ex
    } else {
        CrashlyticsLogger.recordException(throwable = ex)
        return null
    }
}
