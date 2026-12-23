package com.kiroku.app.`data`

import androidx.room.EntityDeleteOrUpdateAdapter
import androidx.room.EntityInsertAdapter
import androidx.room.RoomDatabase
import androidx.room.coroutines.createFlow
import androidx.room.util.getColumnIndexOrThrow
import androidx.room.util.performSuspending
import androidx.sqlite.SQLiteStatement
import javax.`annotation`.processing.Generated
import kotlin.Boolean
import kotlin.Int
import kotlin.Long
import kotlin.String
import kotlin.Suppress
import kotlin.Unit
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlin.collections.mutableListOf
import kotlin.reflect.KClass
import kotlinx.coroutines.flow.Flow

@Generated(value = ["androidx.room.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL"])
public class MediaDao_Impl(
  __db: RoomDatabase,
) : MediaDao {
  private val __db: RoomDatabase

  private val __insertAdapterOfMediaEntryEntity: EntityInsertAdapter<MediaEntryEntity>

  private val __updateAdapterOfMediaEntryEntity: EntityDeleteOrUpdateAdapter<MediaEntryEntity>
  init {
    this.__db = __db
    this.__insertAdapterOfMediaEntryEntity = object : EntityInsertAdapter<MediaEntryEntity>() {
      protected override fun createQuery(): String = "INSERT OR REPLACE INTO `media_entries` (`id`,`title`,`japaneseTitle`,`season`,`category`,`isDone`,`createdAt`) VALUES (nullif(?, 0),?,?,?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: MediaEntryEntity) {
        statement.bindLong(1, entity.id)
        statement.bindText(2, entity.title)
        statement.bindText(3, entity.japaneseTitle)
        val _tmpSeason: Int? = entity.season
        if (_tmpSeason == null) {
          statement.bindNull(4)
        } else {
          statement.bindLong(4, _tmpSeason.toLong())
        }
        statement.bindText(5, entity.category)
        val _tmp: Int = if (entity.isDone) 1 else 0
        statement.bindLong(6, _tmp.toLong())
        statement.bindLong(7, entity.createdAt)
      }
    }
    this.__updateAdapterOfMediaEntryEntity = object : EntityDeleteOrUpdateAdapter<MediaEntryEntity>() {
      protected override fun createQuery(): String = "UPDATE OR ABORT `media_entries` SET `id` = ?,`title` = ?,`japaneseTitle` = ?,`season` = ?,`category` = ?,`isDone` = ?,`createdAt` = ? WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: MediaEntryEntity) {
        statement.bindLong(1, entity.id)
        statement.bindText(2, entity.title)
        statement.bindText(3, entity.japaneseTitle)
        val _tmpSeason: Int? = entity.season
        if (_tmpSeason == null) {
          statement.bindNull(4)
        } else {
          statement.bindLong(4, _tmpSeason.toLong())
        }
        statement.bindText(5, entity.category)
        val _tmp: Int = if (entity.isDone) 1 else 0
        statement.bindLong(6, _tmp.toLong())
        statement.bindLong(7, entity.createdAt)
        statement.bindLong(8, entity.id)
      }
    }
  }

  public override suspend fun insert(entry: MediaEntryEntity): Long = performSuspending(__db, false, true) { _connection ->
    val _result: Long = __insertAdapterOfMediaEntryEntity.insertAndReturnId(_connection, entry)
    _result
  }

  public override suspend fun insertAll(entries: List<MediaEntryEntity>): Unit = performSuspending(__db, false, true) { _connection ->
    __insertAdapterOfMediaEntryEntity.insert(_connection, entries)
  }

  public override suspend fun update(entry: MediaEntryEntity): Unit = performSuspending(__db, false, true) { _connection ->
    __updateAdapterOfMediaEntryEntity.handle(_connection, entry)
  }

  public override fun observeAll(): Flow<List<MediaEntryEntity>> {
    val _sql: String = "SELECT * FROM media_entries ORDER BY isDone ASC, createdAt DESC"
    return createFlow(__db, false, arrayOf("media_entries")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfJapaneseTitle: Int = getColumnIndexOrThrow(_stmt, "japaneseTitle")
        val _columnIndexOfSeason: Int = getColumnIndexOrThrow(_stmt, "season")
        val _columnIndexOfCategory: Int = getColumnIndexOrThrow(_stmt, "category")
        val _columnIndexOfIsDone: Int = getColumnIndexOrThrow(_stmt, "isDone")
        val _columnIndexOfCreatedAt: Int = getColumnIndexOrThrow(_stmt, "createdAt")
        val _result: MutableList<MediaEntryEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item: MediaEntryEntity
          val _tmpId: Long
          _tmpId = _stmt.getLong(_columnIndexOfId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpJapaneseTitle: String
          _tmpJapaneseTitle = _stmt.getText(_columnIndexOfJapaneseTitle)
          val _tmpSeason: Int?
          if (_stmt.isNull(_columnIndexOfSeason)) {
            _tmpSeason = null
          } else {
            _tmpSeason = _stmt.getLong(_columnIndexOfSeason).toInt()
          }
          val _tmpCategory: String
          _tmpCategory = _stmt.getText(_columnIndexOfCategory)
          val _tmpIsDone: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfIsDone).toInt()
          _tmpIsDone = _tmp != 0
          val _tmpCreatedAt: Long
          _tmpCreatedAt = _stmt.getLong(_columnIndexOfCreatedAt)
          _item = MediaEntryEntity(_tmpId,_tmpTitle,_tmpJapaneseTitle,_tmpSeason,_tmpCategory,_tmpIsDone,_tmpCreatedAt)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun observeByCategory(category: String): Flow<List<MediaEntryEntity>> {
    val _sql: String = "SELECT * FROM media_entries WHERE category = ? ORDER BY isDone ASC, createdAt DESC"
    return createFlow(__db, false, arrayOf("media_entries")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, category)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfJapaneseTitle: Int = getColumnIndexOrThrow(_stmt, "japaneseTitle")
        val _columnIndexOfSeason: Int = getColumnIndexOrThrow(_stmt, "season")
        val _columnIndexOfCategory: Int = getColumnIndexOrThrow(_stmt, "category")
        val _columnIndexOfIsDone: Int = getColumnIndexOrThrow(_stmt, "isDone")
        val _columnIndexOfCreatedAt: Int = getColumnIndexOrThrow(_stmt, "createdAt")
        val _result: MutableList<MediaEntryEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item: MediaEntryEntity
          val _tmpId: Long
          _tmpId = _stmt.getLong(_columnIndexOfId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpJapaneseTitle: String
          _tmpJapaneseTitle = _stmt.getText(_columnIndexOfJapaneseTitle)
          val _tmpSeason: Int?
          if (_stmt.isNull(_columnIndexOfSeason)) {
            _tmpSeason = null
          } else {
            _tmpSeason = _stmt.getLong(_columnIndexOfSeason).toInt()
          }
          val _tmpCategory: String
          _tmpCategory = _stmt.getText(_columnIndexOfCategory)
          val _tmpIsDone: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfIsDone).toInt()
          _tmpIsDone = _tmp != 0
          val _tmpCreatedAt: Long
          _tmpCreatedAt = _stmt.getLong(_columnIndexOfCreatedAt)
          _item = MediaEntryEntity(_tmpId,_tmpTitle,_tmpJapaneseTitle,_tmpSeason,_tmpCategory,_tmpIsDone,_tmpCreatedAt)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun getAll(): List<MediaEntryEntity> {
    val _sql: String = "SELECT * FROM media_entries"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfJapaneseTitle: Int = getColumnIndexOrThrow(_stmt, "japaneseTitle")
        val _columnIndexOfSeason: Int = getColumnIndexOrThrow(_stmt, "season")
        val _columnIndexOfCategory: Int = getColumnIndexOrThrow(_stmt, "category")
        val _columnIndexOfIsDone: Int = getColumnIndexOrThrow(_stmt, "isDone")
        val _columnIndexOfCreatedAt: Int = getColumnIndexOrThrow(_stmt, "createdAt")
        val _result: MutableList<MediaEntryEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item: MediaEntryEntity
          val _tmpId: Long
          _tmpId = _stmt.getLong(_columnIndexOfId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpJapaneseTitle: String
          _tmpJapaneseTitle = _stmt.getText(_columnIndexOfJapaneseTitle)
          val _tmpSeason: Int?
          if (_stmt.isNull(_columnIndexOfSeason)) {
            _tmpSeason = null
          } else {
            _tmpSeason = _stmt.getLong(_columnIndexOfSeason).toInt()
          }
          val _tmpCategory: String
          _tmpCategory = _stmt.getText(_columnIndexOfCategory)
          val _tmpIsDone: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfIsDone).toInt()
          _tmpIsDone = _tmp != 0
          val _tmpCreatedAt: Long
          _tmpCreatedAt = _stmt.getLong(_columnIndexOfCreatedAt)
          _item = MediaEntryEntity(_tmpId,_tmpTitle,_tmpJapaneseTitle,_tmpSeason,_tmpCategory,_tmpIsDone,_tmpCreatedAt)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun getByCategory(category: String): List<MediaEntryEntity> {
    val _sql: String = "SELECT * FROM media_entries WHERE category = ?"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, category)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfJapaneseTitle: Int = getColumnIndexOrThrow(_stmt, "japaneseTitle")
        val _columnIndexOfSeason: Int = getColumnIndexOrThrow(_stmt, "season")
        val _columnIndexOfCategory: Int = getColumnIndexOrThrow(_stmt, "category")
        val _columnIndexOfIsDone: Int = getColumnIndexOrThrow(_stmt, "isDone")
        val _columnIndexOfCreatedAt: Int = getColumnIndexOrThrow(_stmt, "createdAt")
        val _result: MutableList<MediaEntryEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item: MediaEntryEntity
          val _tmpId: Long
          _tmpId = _stmt.getLong(_columnIndexOfId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpJapaneseTitle: String
          _tmpJapaneseTitle = _stmt.getText(_columnIndexOfJapaneseTitle)
          val _tmpSeason: Int?
          if (_stmt.isNull(_columnIndexOfSeason)) {
            _tmpSeason = null
          } else {
            _tmpSeason = _stmt.getLong(_columnIndexOfSeason).toInt()
          }
          val _tmpCategory: String
          _tmpCategory = _stmt.getText(_columnIndexOfCategory)
          val _tmpIsDone: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfIsDone).toInt()
          _tmpIsDone = _tmp != 0
          val _tmpCreatedAt: Long
          _tmpCreatedAt = _stmt.getLong(_columnIndexOfCreatedAt)
          _item = MediaEntryEntity(_tmpId,_tmpTitle,_tmpJapaneseTitle,_tmpSeason,_tmpCategory,_tmpIsDone,_tmpCreatedAt)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun deleteById(id: Long) {
    val _sql: String = "DELETE FROM media_entries WHERE id = ?"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindLong(_argIndex, id)
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public companion object {
    public fun getRequiredConverters(): List<KClass<*>> = emptyList()
  }
}
