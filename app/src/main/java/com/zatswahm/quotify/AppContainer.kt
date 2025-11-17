package com.zatswahm.quotify

import android.content.Context
import com.zatswahm.quotify.data.local.AppPreferencesDataSource
import com.zatswahm.quotify.data.local.appPreferencesDataStore
import com.zatswahm.quotify.data.repository.AppRepository

class AppContainer(context: Context) {

    private val preferencesDataSource = AppPreferencesDataSource(
        context.appPreferencesDataStore
    )

    val repository: AppRepository by lazy {
        AppRepository(
            preferencesDataSource = preferencesDataSource
        )
    }
}

