package com.mardamshin.itcourses.di

import com.mardamshin.itcourses.data.database.AppDatabase
import com.mardamshin.itcourses.data.repository.CoursesRepositoryImpl
import com.mardamshin.itcourses.domain.repository.CoursesRepository
import com.mardamshin.itcourses.presentation.MainViewModel
import org.koin.android.ext.koin.androidApplication
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val dataModule = module {
    single { AppDatabase.getInstance(androidApplication()) }
    single<CoursesRepository> { CoursesRepositoryImpl(get()) }
}

val viewModelModule = module {
    viewModel { MainViewModel(get(), get()) }
}