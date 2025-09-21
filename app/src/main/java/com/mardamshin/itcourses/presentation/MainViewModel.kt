package com.mardamshin.itcourses.presentation

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MediatorLiveData
import androidx.lifecycle.MutableLiveData
import com.mardamshin.itcourses.domain.pojo.CourseInfo
import com.mardamshin.itcourses.domain.repository.CoursesRepository
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers
import io.reactivex.rxjava3.disposables.CompositeDisposable
import io.reactivex.rxjava3.schedulers.Schedulers

class MainViewModel(
    application: Application,
    private val repo: CoursesRepository // теперь получаем из Koin
    ) : AndroidViewModel(application) {

    private val disposables = CompositeDisposable()

    private val _courseList = MutableLiveData<List<CourseInfo>>()
    val courseList: LiveData<List<CourseInfo>>
        get() = _courseList

    private val _favoritesList = MediatorLiveData<List<CourseInfo>>()
    val favoritesList: LiveData<List<CourseInfo>> get() = _favoritesList

    init {
        fetchCoursesFromApi()
        observeFavorites()
    }

    private fun fetchCoursesFromApi() {
        disposables.add(
            repo.fetchCourses()
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe({ list ->
                    Log.d("TEST_OF_LOADING_DATA", "Success: $list")
                    _courseList.value = list
                }, { error ->
                    Log.d("TEST_OF_LOADING_DATA", "Failure: ${error.message}")
                    error.printStackTrace()
                })
        )
    }

    /** Загружаем список курсов */
    private fun loadCourses() {
        disposables.add(
            repo.getCourses()
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe({ list ->
                    _courseList.value = list
                }, { error ->
                    error.printStackTrace()
                })
        )
    }

    /** Следим за изменениями избранного */
    private fun observeFavorites() {
        _favoritesList.addSource(courseList) { list ->
            _favoritesList.value = list.filter { it.hasLike }
        }
    }

    /** Сортировка по дате публикации */
    fun sortByPublishDate() {
        disposables.add(
            repo.getCoursesSortedByPublishDate()
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe({ list ->
                    _courseList.value = list
                }, { error ->
                    error.printStackTrace()
                })
        )
    }

    /** Добавить/убрать курс в избранное */
    fun toggleFavorite(course: CourseInfo) {
        val action = if (course.hasLike) {
            repo.removeFavorite(course.id)
        } else {
            repo.addFavorite(course.id)
        }

        disposables.add(
            action.andThen(repo.getCourses())
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe({ list ->
                    _courseList.value = list
                }, { error ->
                    error.printStackTrace()
                })
        )
    }

    override fun onCleared() {
        super.onCleared()
        disposables.clear()
    }
}
