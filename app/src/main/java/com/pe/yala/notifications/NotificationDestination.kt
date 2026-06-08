package com.pe.yala.notifications

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

sealed class NotificationDestination : Parcelable {

    @Parcelize
    data object Home : NotificationDestination()

    @Parcelize
    data object Catalog : NotificationDestination()

    @Parcelize
    data class CollectionDetail(val collectionId: String) : NotificationDestination()

    @Parcelize
    data class CatalogDetail(val catalogId: String) : NotificationDestination()

    companion object {
        fun fromData(data: Map<String, String>): NotificationDestination? {
            val destination = data["destination"] ?: return null
            return when (destination) {
                "home" -> Home
                "catalog" -> Catalog
                "collection_detail" -> {
                    val collectionId = data["param_collection_id"] ?: return null
                    CollectionDetail(collectionId = collectionId)
                }
                "catalog_detail" -> {
                    val catalogId = data["param_catalog_id"] ?: return null
                    CatalogDetail(catalogId = catalogId)
                }
                else -> null
            }
        }
    }
}