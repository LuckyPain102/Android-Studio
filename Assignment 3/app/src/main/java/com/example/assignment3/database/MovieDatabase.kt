package com.example.assignment3.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(
    entities = [Movie::class, Catalogue::class],
    version = 5,
    exportSchema = false
)
abstract class MovieDatabase : RoomDatabase() {

    abstract fun movieDao(): MovieDao
    abstract fun catalogueDao(): CatalogueDao

    companion object {

        @Volatile
        private var INSTANCE: MovieDatabase? = null

        private val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    "ALTER TABLE movies ADD COLUMN imageUri TEXT"
                )
            }
        }

        private val MIGRATION_2_3 = object : Migration(2, 3) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("""
                    CREATE TABLE IF NOT EXISTS catalogue (
                        id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                        title TEXT NOT NULL,
                        type TEXT NOT NULL,
                        genre TEXT NOT NULL,
                        releaseYear INTEGER NOT NULL,
                        description TEXT NOT NULL
                    )
                """.trimIndent())
            }
        }

        private val MIGRATION_3_4 = object : Migration(3, 4) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    "ALTER TABLE catalogue ADD COLUMN imageName TEXT NOT NULL DEFAULT ''"
                )
            }
        }

        private val MIGRATION_4_5 = object : Migration(4, 5) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("""
            UPDATE catalogue SET imageName = CASE title
                WHEN 'Interstellar' THEN 'interstellar'
                WHEN 'Inception' THEN 'inception'
                WHEN 'Your Name' THEN 'your_name'
                WHEN 'The Dark Knight' THEN 'the_dark_knight'
                WHEN 'Spider-Man: Into the Spider-Verse' THEN 'spiderverse'
                WHEN 'Attack on Titan' THEN 'attack_on_titan'
                WHEN 'Demon Slayer' THEN 'demon_slayer'
                WHEN 'Jujutsu Kaisen' THEN 'jujutsu_kaisen'
                WHEN 'A Silent Voice' THEN 'a_silent_voice'
                WHEN 'Spirited Away' THEN 'spirited_away'
                WHEN 'Breaking Bad' THEN 'breaking_bad'
                WHEN 'Stranger Things' THEN 'stranger_things'
                WHEN 'The Last of Us' THEN 'the_last_of_us'
                WHEN 'Wednesday' THEN 'wednesday'
                WHEN 'Sherlock' THEN 'sherlock'
                ELSE imageName
            END
        """.trimIndent())
            }
        }

        fun getDatabase(context: Context): MovieDatabase {
            return INSTANCE ?: synchronized(this) {

                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    MovieDatabase::class.java,
                    "movie_database"
                )
                    .addMigrations(
                        MIGRATION_1_2,
                        MIGRATION_2_3,
                        MIGRATION_3_4,
                        MIGRATION_4_5
                    )
                    .build()

                INSTANCE = instance
                instance
            }
        }
    }
}
