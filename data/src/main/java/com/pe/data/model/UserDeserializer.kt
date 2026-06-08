package com.pe.data.model

import com.google.gson.JsonDeserializationContext
import com.google.gson.JsonDeserializer
import com.google.gson.JsonElement
import com.pe.common.model.domain.User
import com.pe.data.ext.getStringOrNull
import com.pe.data.ext.requireString
import java.lang.reflect.Type

class UserDeserializer : JsonDeserializer<User> {
    override fun deserialize(
        json: JsonElement?,
        typeOfT: Type?,
        context: JsonDeserializationContext?
    ): User? {
        if (json == null) {
            return null
        }
        val jsonObject = json.asJsonObject
        if (jsonObject == null) {
            return null
        }
        return User(
            id = jsonObject.requireString(field = "id"),
            email = jsonObject.requireString(field = "email"),
            fullName = jsonObject.requireString(field = "fullName"),
            birthdate = jsonObject.getStringOrNull(field = "birthdate").orEmpty(),
            countryCode = jsonObject.requireString(field = "countryCode")
        )
    }
}