package com.qazaqtour.app.core.data.local;

import androidx.annotation.NonNull;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class QazaqTourDatabase_Impl extends QazaqTourDatabase {
  private volatile TrailDao _trailDao;

  private volatile TrackDao _trackDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(3) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `trails` (`id` TEXT NOT NULL, `name` TEXT NOT NULL, `region` TEXT NOT NULL, `difficulty` TEXT NOT NULL, `distanceKm` REAL NOT NULL, `elevationGainMeters` INTEGER NOT NULL, `durationMinutes` INTEGER NOT NULL, `description` TEXT NOT NULL, `imageResName` TEXT NOT NULL, `gpxAssetPath` TEXT NOT NULL, `startLat` REAL NOT NULL, `startLon` REAL NOT NULL, `imageUrlsJson` TEXT NOT NULL, `routePointsJson` TEXT NOT NULL, `hasCellSignal` INTEGER NOT NULL, `hasRestrooms` INTEGER NOT NULL, `hasWaterSource` INTEGER NOT NULL, `ecoFeeKzt` INTEGER NOT NULL, `offlineReady` INTEGER NOT NULL, `isSavedOffline` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `recorded_tracks` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `title` TEXT NOT NULL, `distanceKm` REAL NOT NULL, `elevationGainMeters` INTEGER NOT NULL, `durationSeconds` INTEGER NOT NULL, `startedAtMillis` INTEGER NOT NULL, `pointsJson` TEXT NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `eco_reports` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `latitude` REAL NOT NULL, `longitude` REAL NOT NULL, `category` TEXT NOT NULL, `note` TEXT NOT NULL, `timestampMillis` INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '571995b350005dfbed5c68060a3d6b1a')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `trails`");
        db.execSQL("DROP TABLE IF EXISTS `recorded_tracks`");
        db.execSQL("DROP TABLE IF EXISTS `eco_reports`");
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onDestructiveMigration(db);
          }
        }
      }

      @Override
      public void onCreate(@NonNull final SupportSQLiteDatabase db) {
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onCreate(db);
          }
        }
      }

      @Override
      public void onOpen(@NonNull final SupportSQLiteDatabase db) {
        mDatabase = db;
        internalInitInvalidationTracker(db);
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onOpen(db);
          }
        }
      }

      @Override
      public void onPreMigrate(@NonNull final SupportSQLiteDatabase db) {
        DBUtil.dropFtsSyncTriggers(db);
      }

      @Override
      public void onPostMigrate(@NonNull final SupportSQLiteDatabase db) {
      }

      @Override
      @NonNull
      public RoomOpenHelper.ValidationResult onValidateSchema(
          @NonNull final SupportSQLiteDatabase db) {
        final HashMap<String, TableInfo.Column> _columnsTrails = new HashMap<String, TableInfo.Column>(20);
        _columnsTrails.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTrails.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTrails.put("region", new TableInfo.Column("region", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTrails.put("difficulty", new TableInfo.Column("difficulty", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTrails.put("distanceKm", new TableInfo.Column("distanceKm", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTrails.put("elevationGainMeters", new TableInfo.Column("elevationGainMeters", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTrails.put("durationMinutes", new TableInfo.Column("durationMinutes", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTrails.put("description", new TableInfo.Column("description", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTrails.put("imageResName", new TableInfo.Column("imageResName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTrails.put("gpxAssetPath", new TableInfo.Column("gpxAssetPath", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTrails.put("startLat", new TableInfo.Column("startLat", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTrails.put("startLon", new TableInfo.Column("startLon", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTrails.put("imageUrlsJson", new TableInfo.Column("imageUrlsJson", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTrails.put("routePointsJson", new TableInfo.Column("routePointsJson", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTrails.put("hasCellSignal", new TableInfo.Column("hasCellSignal", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTrails.put("hasRestrooms", new TableInfo.Column("hasRestrooms", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTrails.put("hasWaterSource", new TableInfo.Column("hasWaterSource", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTrails.put("ecoFeeKzt", new TableInfo.Column("ecoFeeKzt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTrails.put("offlineReady", new TableInfo.Column("offlineReady", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTrails.put("isSavedOffline", new TableInfo.Column("isSavedOffline", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysTrails = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesTrails = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoTrails = new TableInfo("trails", _columnsTrails, _foreignKeysTrails, _indicesTrails);
        final TableInfo _existingTrails = TableInfo.read(db, "trails");
        if (!_infoTrails.equals(_existingTrails)) {
          return new RoomOpenHelper.ValidationResult(false, "trails(com.qazaqtour.app.core.data.local.TrailEntity).\n"
                  + " Expected:\n" + _infoTrails + "\n"
                  + " Found:\n" + _existingTrails);
        }
        final HashMap<String, TableInfo.Column> _columnsRecordedTracks = new HashMap<String, TableInfo.Column>(7);
        _columnsRecordedTracks.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsRecordedTracks.put("title", new TableInfo.Column("title", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsRecordedTracks.put("distanceKm", new TableInfo.Column("distanceKm", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsRecordedTracks.put("elevationGainMeters", new TableInfo.Column("elevationGainMeters", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsRecordedTracks.put("durationSeconds", new TableInfo.Column("durationSeconds", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsRecordedTracks.put("startedAtMillis", new TableInfo.Column("startedAtMillis", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsRecordedTracks.put("pointsJson", new TableInfo.Column("pointsJson", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysRecordedTracks = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesRecordedTracks = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoRecordedTracks = new TableInfo("recorded_tracks", _columnsRecordedTracks, _foreignKeysRecordedTracks, _indicesRecordedTracks);
        final TableInfo _existingRecordedTracks = TableInfo.read(db, "recorded_tracks");
        if (!_infoRecordedTracks.equals(_existingRecordedTracks)) {
          return new RoomOpenHelper.ValidationResult(false, "recorded_tracks(com.qazaqtour.app.core.data.local.RecordedTrackEntity).\n"
                  + " Expected:\n" + _infoRecordedTracks + "\n"
                  + " Found:\n" + _existingRecordedTracks);
        }
        final HashMap<String, TableInfo.Column> _columnsEcoReports = new HashMap<String, TableInfo.Column>(6);
        _columnsEcoReports.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEcoReports.put("latitude", new TableInfo.Column("latitude", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEcoReports.put("longitude", new TableInfo.Column("longitude", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEcoReports.put("category", new TableInfo.Column("category", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEcoReports.put("note", new TableInfo.Column("note", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEcoReports.put("timestampMillis", new TableInfo.Column("timestampMillis", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysEcoReports = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesEcoReports = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoEcoReports = new TableInfo("eco_reports", _columnsEcoReports, _foreignKeysEcoReports, _indicesEcoReports);
        final TableInfo _existingEcoReports = TableInfo.read(db, "eco_reports");
        if (!_infoEcoReports.equals(_existingEcoReports)) {
          return new RoomOpenHelper.ValidationResult(false, "eco_reports(com.qazaqtour.app.core.data.local.EcoReportEntity).\n"
                  + " Expected:\n" + _infoEcoReports + "\n"
                  + " Found:\n" + _existingEcoReports);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "571995b350005dfbed5c68060a3d6b1a", "7bb3641017cc4d51dc8ceb2e79e12d9f");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "trails","recorded_tracks","eco_reports");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    try {
      super.beginTransaction();
      _db.execSQL("DELETE FROM `trails`");
      _db.execSQL("DELETE FROM `recorded_tracks`");
      _db.execSQL("DELETE FROM `eco_reports`");
      super.setTransactionSuccessful();
    } finally {
      super.endTransaction();
      _db.query("PRAGMA wal_checkpoint(FULL)").close();
      if (!_db.inTransaction()) {
        _db.execSQL("VACUUM");
      }
    }
  }

  @Override
  @NonNull
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final HashMap<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(TrailDao.class, TrailDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(TrackDao.class, TrackDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  @NonNull
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final HashSet<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
    return _autoMigrationSpecsSet;
  }

  @Override
  @NonNull
  public List<Migration> getAutoMigrations(
      @NonNull final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
    final List<Migration> _autoMigrations = new ArrayList<Migration>();
    return _autoMigrations;
  }

  @Override
  public TrailDao trailDao() {
    if (_trailDao != null) {
      return _trailDao;
    } else {
      synchronized(this) {
        if(_trailDao == null) {
          _trailDao = new TrailDao_Impl(this);
        }
        return _trailDao;
      }
    }
  }

  @Override
  public TrackDao trackDao() {
    if (_trackDao != null) {
      return _trackDao;
    } else {
      synchronized(this) {
        if(_trackDao == null) {
          _trackDao = new TrackDao_Impl(this);
        }
        return _trackDao;
      }
    }
  }
}
