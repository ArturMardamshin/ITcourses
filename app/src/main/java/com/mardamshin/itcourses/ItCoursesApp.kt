package com.mardamshin.itcourses

import android.app.Application
import com.mardamshin.itcourses.di.dataModule
import com.mardamshin.itcourses.di.viewModelModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class ItCoursesApp : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@ItCoursesApp)
            modules(listOf(dataModule, viewModelModule))
        }
    }
}