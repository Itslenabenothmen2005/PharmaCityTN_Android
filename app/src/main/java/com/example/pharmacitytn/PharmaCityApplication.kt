package com.example.pharmacitytn

import android.app.Application
import android.content.pm.ApplicationInfo
import com.example.pharmacitytn.data.local.dao.MedicineDao
import com.example.pharmacitytn.data.local.provisionalSampleMedicines
import dagger.hilt.android.HiltAndroidApp
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltAndroidApp
class PharmaCityApplication : Application() {

    // PROVISOIRE : sert uniquement à remplir la base en debug.
    @Inject lateinit var medicineDao: MedicineDao

    override fun onCreate() {
        super.onCreate()
        val isDebuggable = applicationInfo.flags and ApplicationInfo.FLAG_DEBUGGABLE != 0
        if (isDebuggable) {
            CoroutineScope(Dispatchers.IO).launch {
                medicineDao.upsertAll(provisionalSampleMedicines)
            }
        }
    }
}