package com.mardamshin.itcourses.data.repository

import com.mardamshin.itcourses.data.api.ApiFactory
import com.mardamshin.itcourses.data.api.ApiService
import com.mardamshin.itcourses.data.database.AppDatabase
import com.mardamshin.itcourses.domain.pojo.CourseInfo
import com.mardamshin.itcourses.domain.repository.CoursesRepository
import io.reactivex.rxjava3.core.Completable
import io.reactivex.rxjava3.core.Single
import io.reactivex.rxjava3.schedulers.Schedulers

class CoursesRepositoryImpl(
    private val db: AppDatabase
) : CoursesRepository {

    private val api = ApiFactory.apiService
    private val dao = db.courseDao()

    /** Курсы из БД */
    override fun getCourses(): Single<List<CourseInfo>> {
        return dao.getCourses()
            .subscribeOn(Schedulers.io())
    }

    /** Сортировка по дате */
    override fun getCoursesSortedByPublishDate(): Single<List<CourseInfo>> {
        return dao.getCoursesSortedByPublishDate()
            .subscribeOn(Schedulers.io())
    }

    /** Обновляем с API и сохраняем в БД */
    override fun fetchCourses(): Single<List<CourseInfo>> {
        return ApiService.getCourses(api)
            .map { response ->
                val remote = response.course ?: emptyList()
                // сохраняем в БД
                dao.insertList(remote)
                remote
            }
            .subscribeOn(Schedulers.io())
    }

    /** Избранное */
    override fun getFavorites(): Single<List<CourseInfo>> {
        return dao.getFavorites()
            .subscribeOn(Schedulers.io())
    }

    override fun addFavorite(courseId: Int): Completable {
        return dao.addToFavorites(courseId)
            .subscribeOn(Schedulers.io())
    }

    override fun removeFavorite(courseId: Int): Completable {
        return dao.removeFromFavorites(courseId)
            .subscribeOn(Schedulers.io())
    }

    override fun isFavorite(courseId: Int): Single<Boolean> {
        return Single.fromCallable { dao.isFavorite(courseId) }
            .subscribeOn(Schedulers.io())
    }
}
