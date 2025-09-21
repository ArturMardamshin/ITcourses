package com.mardamshin.itcourses.data.database

import androidx.lifecycle.LiveData
import androidx.room.*
import com.mardamshin.itcourses.domain.pojo.CourseInfo
import io.reactivex.rxjava3.core.Completable
import io.reactivex.rxjava3.core.Single

@Dao
interface CourseDao {

    /** Все курсы */
    @Query("SELECT * FROM courses ORDER BY id")
    fun getCourses(): Single<List<CourseInfo>>

    /** Сортировка по дате публикации */
    @Query("SELECT * FROM courses ORDER BY publishDate DESC")
    fun getCoursesSortedByPublishDate(): Single<List<CourseInfo>>

    /** Вставка списка (заменяем старые) */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insertList(courses: List<CourseInfo>)

    /** Обновление одного курса */
    @Update
    fun updateCourse(course: CourseInfo): Completable

    /** Добавить курс в избранное */
    @Query("UPDATE courses SET hasLike = 1 WHERE id = :courseId")
    fun addToFavorites(courseId: Int): Completable

    /** Удалить курс из избранного */
    @Query("UPDATE courses SET hasLike = 0 WHERE id = :courseId")
    fun removeFromFavorites(courseId: Int): Completable

    /** Все избранные */
    @Query("SELECT * FROM courses WHERE hasLike = 1")
    fun getFavorites(): Single<List<CourseInfo>>

    /** Проверка избранного */
    @Query("SELECT EXISTS(SELECT 1 FROM courses WHERE id = :courseId AND hasLike = 1)")
    fun isFavorite(courseId: Int): Boolean
}
