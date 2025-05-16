package com.example.recipeapp.repo

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.recipeapp.ui.favorite.FavoriteRecipe

@Database(entities = [FavoriteRecipe::class], version = 2, exportSchema = false)
@TypeConverters(RecipeConverter::class)
abstract class AppDatabase : RoomDatabase() {

    abstract fun favoriteDao(): FavoriteDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "favorite_database"
                )
                    .addMigrations(MIGRATION_1_2)  // Add migration if schema changes
                    .build()
                INSTANCE = instance
                instance
            }
        }

        // Example of a database migration if schema changes
        val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(database: SupportSQLiteDatabase) {
                // Migration logic (e.g., adding new columns)
                database.execSQL("ALTER TABLE favorite_recipes ADD COLUMN new_column INTEGER NOT NULL DEFAULT 0")
            }
        }
    }
}
