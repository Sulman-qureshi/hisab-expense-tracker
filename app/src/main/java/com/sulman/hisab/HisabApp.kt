package com.sulman.hisab

import android.app.Application
import com.sulman.hisab.data.local.HisabDatabase
import com.sulman.hisab.data.repository.EntryRepository

class HisabApp : Application() {

    val entryRepository: EntryRepository by lazy {
        EntryRepository(HisabDatabase.get(this).entryDao())
    }
}
