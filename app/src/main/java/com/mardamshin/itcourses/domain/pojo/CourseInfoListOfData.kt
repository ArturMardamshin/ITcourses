package com.mardamshin.itcourses.domain.pojo

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class CourseInfoListOfData(

    @SerializedName("courses")
    @Expose
    val course: List<CourseInfo>? = null
)