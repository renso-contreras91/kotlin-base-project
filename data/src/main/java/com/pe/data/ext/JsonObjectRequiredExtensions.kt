package com.pe.data.ext

import com.google.gson.JsonDeserializationContext
import com.google.gson.JsonObject
import com.google.gson.JsonParseException
import com.google.gson.reflect.TypeToken
import timber.log.Timber

fun JsonObject.requireString(field: String): String {
    val element = this.get(field)
        ?: throw JsonParseException("Missing required string field: '$field'")
    if (element.isJsonNull) {
        throw JsonParseException("Required string field '$field' is null")
    }
    if (element.isJsonPrimitive && element.asJsonPrimitive.isString) {
        return try {
            element.asString
        } catch (e: Exception) {
            Timber.e(t = e)
            throw JsonParseException("Error parsing string field '$field': ${e.message}")
        }
    }
    throw JsonParseException("Invalid string field: '$field'. Expected JsonString but got ${element.javaClass.simpleName}")
}

fun JsonObject.requireInt(field: String): Int {
    val element = this.get(field)
        ?: throw JsonParseException("Missing required int field: '$field'")
    if (element.isJsonNull) {
        throw JsonParseException("Required int field '$field' is null")
    }
    if (element.isJsonPrimitive && element.asJsonPrimitive.isNumber) {
        return try {
            element.asInt
        } catch (e: Exception) {
            Timber.e(t = e)
            throw JsonParseException("Error parsing int field '$field': ${e.message}")
        }
    }
    throw JsonParseException("Invalid int field: '$field'. Expected JsonNumber but got ${element.javaClass.simpleName}")
}

fun JsonObject.requireFloat(field: String): Float {
    val element = this.get(field)
        ?: throw JsonParseException("Missing required float field: '$field'")
    if (element.isJsonNull) {
        throw JsonParseException("Required float field '$field' is null")
    }
    if (element.isJsonPrimitive && element.asJsonPrimitive.isNumber) {
        return try {
            element.asFloat
        } catch (e: Exception) {
            Timber.e(t = e)
            throw JsonParseException("Error parsing float field '$field': ${e.message}")
        }
    }
    throw JsonParseException("Invalid float field: '$field'. Expected JsonNumber but got ${element.javaClass.simpleName}")
}

fun JsonObject.requireLong(field: String): Long {
    val element = this.get(field)
        ?: throw JsonParseException("Missing required long field: '$field'")
    if (element.isJsonNull) {
        throw JsonParseException("Required long field '$field' is null")
    }
    if (element.isJsonPrimitive && element.asJsonPrimitive.isNumber) {
        return try {
            element.asLong
        } catch (e: Exception) {
            Timber.e(t = e)
            throw JsonParseException("Error parsing long field '$field': ${e.message}")
        }
    }
    throw JsonParseException("Invalid long field: '$field'. Expected JsonNumber but got ${element.javaClass.simpleName}")
}

fun JsonObject.requireBoolean(field: String): Boolean {
    val element = this.get(field)
        ?: throw JsonParseException("Missing required boolean field: '$field'")
    if (element.isJsonNull) {
        throw JsonParseException("Required boolean field '$field' is null")
    }
    if (element.isJsonPrimitive && element.asJsonPrimitive.isBoolean) {
        return element.asBoolean
    }
    throw JsonParseException("Invalid boolean field: '$field'. Expected JsonBoolean but got ${element.javaClass.simpleName}")
}

fun <T> JsonObject.requireObject(
    field: String,
    context: JsonDeserializationContext,
    clazz: Class<T>
): T {
    val element = this.get(field)
        ?: throw JsonParseException("Missing required object field: '$field'")
    if (element.isJsonNull) {
        throw JsonParseException("Required object field '$field' is null")
    }
    if (element.isJsonObject) {
        return try {
            context.deserialize(element, clazz)
        } catch (e: Exception) {
            Timber.e(t = e)
            throw JsonParseException("Error deserializing object field '$field': ${e.message}")
        }
    }
    throw JsonParseException("Invalid object field: '$field'. Expected JsonObject but got ${element.javaClass.simpleName}")
}

inline fun <reified T> JsonObject.requireList(
    field: String,
    context: JsonDeserializationContext
): List<T> {
    val element = this.get(field)
        ?: throw JsonParseException("Missing required list field: '$field'")
    if (element.isJsonNull) {
        throw JsonParseException("Required list field '$field' is null")
    }
    if (element.isJsonArray) {
        return try {
            val type = object : TypeToken<List<T>>() {}.type
            context.deserialize(element, type)
        } catch (e: Exception) {
            Timber.e(t = e)
            throw JsonParseException("Error deserializing list field '$field': ${e.message}")
        }
    }
    throw JsonParseException("Invalid list field: '$field'. Expected JsonArray but got ${element.javaClass.simpleName}")
}

inline fun <reified T : Enum<T>> JsonObject.requireEnum(field: String): T {
    val element = this.get(field)
        ?: throw JsonParseException("Missing required enum field: '$field'")
    if (element.isJsonNull) {
        throw JsonParseException("Required enum field '$field' is null")
    }
    if (element.isJsonPrimitive && element.asJsonPrimitive.isString) {
        val rawValue = element.asString
        return try {
            enumValueOf<T>(rawValue.uppercase())
        } catch (e: Exception) {
            Timber.e(t = e)
            throw JsonParseException("Invalid value for enum '${T::class.simpleName}': '$rawValue'")
        }
    }
    throw JsonParseException("Invalid enum field: '$field'. Expected JsonString but got ${element.javaClass.simpleName}")
}
