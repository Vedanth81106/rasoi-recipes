package com.example.rasoi

import android.app.Application
import com.example.rasoi.di.AppContainer

class RasoiApplication : Application() {
    val container: AppContainer by lazy { AppContainer(this) }
}
