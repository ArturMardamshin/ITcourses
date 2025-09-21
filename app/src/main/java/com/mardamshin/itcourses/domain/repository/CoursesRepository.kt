package com.mardamshin.itcourses.domain.repository

import com.mardamshin.itcourses.domain.pojo.CourseInfo
import io.reactivex.rxjava3.core.Completable
import io.reactivex.rxjava3.core.Single

interface CoursesRepository {

    /** Все курсы (из БД) */
    fun getCourses(): Single<List<CourseInfo>>

    /** Курсы, отсортированные по дате публикации */
    fun getCoursesSortedByPublishDate(): Single<List<CourseInfo>>

    /** Обновление/вставка с API */
    fun fetchCourses(): Single<List<CourseInfo>>

    /** Избранное */
    fun getFavorites(): Single<List<CourseInfo>>

    fun addFavorite(courseId: Int): Completable
    fun removeFavorite(courseId: Int): Completable

    /** Проверка избранного */
    fun isFavorite(courseId: Int): Single<Boolean>
}
