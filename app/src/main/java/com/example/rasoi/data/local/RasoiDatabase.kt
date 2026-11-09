package com.example.rasoi.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        SavedRecipeEntity::class,
        SavedIngredientEntity::class,
        SavedStepEntity::class,
    ],
    version = 1,
    exportSchema = true,
)
abstract class RasoiDatabase : RoomDatabase() {

    abstract fun savedRecipeDao(): SavedRecipeDao

    companion object {
        private const val DATABASE_NAME = "rasoi.db"

        @Volatile
        private var instance: RasoiDatabase? = null

        fun getInstance(context: Context): RasoiDatabase =
            instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(
                    context.applicationContext,
                    RasoiDatabase::class.java,
                    DATABASE_NAME,
                )
                    .build()
                    .also { instance = it }
            }
    }
}
