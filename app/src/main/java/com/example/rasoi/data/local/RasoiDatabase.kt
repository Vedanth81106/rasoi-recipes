package com.example.rasoi.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(
    entities = [
        SavedRecipeEntity::class,
        SavedIngredientEntity::class,
        SavedStepEntity::class,
    ],
    version = 2,
    exportSchema = true,
)
abstract class RasoiDatabase : RoomDatabase() {

    abstract fun savedRecipeDao(): SavedRecipeDao

    companion object {
        private const val DATABASE_NAME = "rasoi.db"

        /** Version 1 → 2: adds mealTime (TEXT NOT NULL) and imageUrl (TEXT) to saved_recipes. */
        val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    "ALTER TABLE saved_recipes ADD COLUMN mealTime TEXT NOT NULL DEFAULT 'BREAKFAST'",
                )
                db.execSQL(
                    "ALTER TABLE saved_recipes ADD COLUMN imageUrl TEXT",
                )
            }
        }

        @Volatile
        private var instance: RasoiDatabase? = null

        fun getInstance(context: Context): RasoiDatabase =
            instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(
                    context.applicationContext,
                    RasoiDatabase::class.java,
                    DATABASE_NAME,
                )
                    .addMigrations(MIGRATION_1_2)
                    .build()
                    .also { instance = it }
            }
    }
}
