package com.codinghits.docscanner.room.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.codinghits.docscanner.room.dao.PdfDao
import com.codinghits.docscanner.room.entity.PdfEntity

@Database(entities = [PdfEntity::class] , version = 1 , exportSchema = true)
abstract class PdfDatabase : RoomDatabase() {

    abstract val dao : PdfDao
}