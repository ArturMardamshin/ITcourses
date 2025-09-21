package com.mardamshin.itcourses.domain.pojo

import android.os.Parcelable
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize

@Parcelize
@Entity("courses")
data class CourseInfo (
    @SerializedName("id")
    @Expose
    @PrimaryKey
    val id: Int,
    @SerializedName("title")
    @Expose
    val title: String,
    @SerializedName("text")
    @Expose
    val text: String,
    @SerializedName("price")
    @Expose
    val price: String,
    @SerializedName("rate")
    @Expose
    val rate: String,
    @SerializedName("startDate")
    @Expose
    val startDate: String,
    @SerializedName("hasLike")
    @Expose
    val hasLike: Boolean,
    @SerializedName("publishDate")
    @Expose
    val publishDate: String
) : Parcelable {
    fun toEntity(): CourseInfo = CourseInfo(
        id = id,
        title = title,
        text = text,
        price = price,
        rate = rate,
        startDate = startDate,
        publishDate = publishDate,
        hasLike = hasLike
    )
}