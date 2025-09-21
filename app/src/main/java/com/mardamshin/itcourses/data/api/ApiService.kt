package com.mardamshin.itcourses.data.api

import com.mardamshin.itcourses.domain.pojo.CourseInfoListOfData
import io.reactivex.rxjava3.core.Single
import okhttp3.ResponseBody
import retrofit2.http.GET
import retrofit2.http.Query
import retrofit2.http.Streaming

interface ApiService {

    @GET("/u/0/uc")
    @Streaming
    fun getCoursesRaw(
        @Query(QUERY_PARAM_ID) id: String = "15arTK7XT2b7Yv4BJsmDctA4Hg-BbS8-q",
        @Query(QUERY_PARAM_EXPORT) export: String = "download"
    ): Single<ResponseBody>

    companion object {
        private const val QUERY_PARAM_API_KEY = "api_key"
        private const val QUERY_PARAM_ID = "id"
        private const val QUERY_PARAM_EXPORT = "export"


        fun getCourses(apiService: ApiService): Single<CourseInfoListOfData> {
            return apiService.getCoursesRaw()
                .map { responseBody ->
                    val jsonString = responseBody.string()
                    // Логируем для отладки
                    android.util.Log.d("API_DEBUG", "JSON из файла: $jsonString")
                    // Парсим JSON в CourseInfoListOfData
                    com.google.gson.Gson().fromJson(jsonString, CourseInfoListOfData::class.java)
                }
        }
    }
}