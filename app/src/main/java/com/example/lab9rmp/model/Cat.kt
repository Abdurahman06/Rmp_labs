package com.example.lab9rmp.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.google.gson.annotations.SerializedName

@Entity(tableName = "cats")
data class Cat(
    @PrimaryKey
    @SerializedName("id")
    val id: String,
    @SerializedName("url")
    val url: String
)
