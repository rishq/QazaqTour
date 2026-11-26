package com.qazaqtour.app.core.data.local;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class TrailDao_Impl implements TrailDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<TrailEntity> __insertionAdapterOfTrailEntity;

  private final SharedSQLiteStatement __preparedStmtOfUpdateSavedStatus;

  public TrailDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfTrailEntity = new EntityInsertionAdapter<TrailEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `trails` (`id`,`name`,`region`,`difficulty`,`distanceKm`,`elevationGainMeters`,`durationMinutes`,`description`,`imageResName`,`gpxAssetPath`,`startLat`,`startLon`,`imageUrlsJson`,`routePointsJson`,`hasCellSignal`,`hasRestrooms`,`hasWaterSource`,`ecoFeeKzt`,`offlineReady`,`isSavedOffline`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final TrailEntity entity) {
        statement.bindString(1, entity.getId());
        statement.bindString(2, entity.getName());
        statement.bindString(3, entity.getRegion());
        statement.bindString(4, entity.getDifficulty());
        statement.bindDouble(5, entity.getDistanceKm());
        statement.bindLong(6, entity.getElevationGainMeters());
        statement.bindLong(7, entity.getDurationMinutes());
        statement.bindString(8, entity.getDescription());
        statement.bindString(9, entity.getImageResName());
        statement.bindString(10, entity.getGpxAssetPath());
        statement.bindDouble(11, entity.getStartLat());
        statement.bindDouble(12, entity.getStartLon());
        statement.bindString(13, entity.getImageUrlsJson());
        statement.bindString(14, entity.getRoutePointsJson());
        final int _tmp = entity.getHasCellSignal() ? 1 : 0;
        statement.bindLong(15, _tmp);
        final int _tmp_1 = entity.getHasRestrooms() ? 1 : 0;
        statement.bindLong(16, _tmp_1);
        final int _tmp_2 = entity.getHasWaterSource() ? 1 : 0;
        statement.bindLong(17, _tmp_2);
        statement.bindLong(18, entity.getEcoFeeKzt());
        final int _tmp_3 = entity.getOfflineReady() ? 1 : 0;
        statement.bindLong(19, _tmp_3);
        final int _tmp_4 = entity.isSavedOffline() ? 1 : 0;
        statement.bindLong(20, _tmp_4);
      }
    };
    this.__preparedStmtOfUpdateSavedStatus = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE trails SET isSavedOffline = ? WHERE id = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insertAll(final List<TrailEntity> trails,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfTrailEntity.insert(trails);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateSavedStatus(final String id, final boolean saved,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateSavedStatus.acquire();
        int _argIndex = 1;
        final int _tmp = saved ? 1 : 0;
        _stmt.bindLong(_argIndex, _tmp);
        _argIndex = 2;
        _stmt.bindString(_argIndex, id);
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfUpdateSavedStatus.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<TrailEntity>> getAllTrails() {
    final String _sql = "SELECT * FROM trails";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"trails"}, new Callable<List<TrailEntity>>() {
      @Override
      @NonNull
      public List<TrailEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfRegion = CursorUtil.getColumnIndexOrThrow(_cursor, "region");
          final int _cursorIndexOfDifficulty = CursorUtil.getColumnIndexOrThrow(_cursor, "difficulty");
          final int _cursorIndexOfDistanceKm = CursorUtil.getColumnIndexOrThrow(_cursor, "distanceKm");
          final int _cursorIndexOfElevationGainMeters = CursorUtil.getColumnIndexOrThrow(_cursor, "elevationGainMeters");
          final int _cursorIndexOfDurationMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "durationMinutes");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfImageResName = CursorUtil.getColumnIndexOrThrow(_cursor, "imageResName");
          final int _cursorIndexOfGpxAssetPath = CursorUtil.getColumnIndexOrThrow(_cursor, "gpxAssetPath");
          final int _cursorIndexOfStartLat = CursorUtil.getColumnIndexOrThrow(_cursor, "startLat");
          final int _cursorIndexOfStartLon = CursorUtil.getColumnIndexOrThrow(_cursor, "startLon");
          final int _cursorIndexOfImageUrlsJson = CursorUtil.getColumnIndexOrThrow(_cursor, "imageUrlsJson");
          final int _cursorIndexOfRoutePointsJson = CursorUtil.getColumnIndexOrThrow(_cursor, "routePointsJson");
          final int _cursorIndexOfHasCellSignal = CursorUtil.getColumnIndexOrThrow(_cursor, "hasCellSignal");
          final int _cursorIndexOfHasRestrooms = CursorUtil.getColumnIndexOrThrow(_cursor, "hasRestrooms");
          final int _cursorIndexOfHasWaterSource = CursorUtil.getColumnIndexOrThrow(_cursor, "hasWaterSource");
          final int _cursorIndexOfEcoFeeKzt = CursorUtil.getColumnIndexOrThrow(_cursor, "ecoFeeKzt");
          final int _cursorIndexOfOfflineReady = CursorUtil.getColumnIndexOrThrow(_cursor, "offlineReady");
          final int _cursorIndexOfIsSavedOffline = CursorUtil.getColumnIndexOrThrow(_cursor, "isSavedOffline");
          final List<TrailEntity> _result = new ArrayList<TrailEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final TrailEntity _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpName;
            _tmpName = _cursor.getString(_cursorIndexOfName);
            final String _tmpRegion;
            _tmpRegion = _cursor.getString(_cursorIndexOfRegion);
            final String _tmpDifficulty;
            _tmpDifficulty = _cursor.getString(_cursorIndexOfDifficulty);
            final double _tmpDistanceKm;
            _tmpDistanceKm = _cursor.getDouble(_cursorIndexOfDistanceKm);
            final int _tmpElevationGainMeters;
            _tmpElevationGainMeters = _cursor.getInt(_cursorIndexOfElevationGainMeters);
            final int _tmpDurationMinutes;
            _tmpDurationMinutes = _cursor.getInt(_cursorIndexOfDurationMinutes);
            final String _tmpDescription;
            _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            final String _tmpImageResName;
            _tmpImageResName = _cursor.getString(_cursorIndexOfImageResName);
            final String _tmpGpxAssetPath;
            _tmpGpxAssetPath = _cursor.getString(_cursorIndexOfGpxAssetPath);
            final double _tmpStartLat;
            _tmpStartLat = _cursor.getDouble(_cursorIndexOfStartLat);
            final double _tmpStartLon;
            _tmpStartLon = _cursor.getDouble(_cursorIndexOfStartLon);
            final String _tmpImageUrlsJson;
            _tmpImageUrlsJson = _cursor.getString(_cursorIndexOfImageUrlsJson);
            final String _tmpRoutePointsJson;
            _tmpRoutePointsJson = _cursor.getString(_cursorIndexOfRoutePointsJson);
            final boolean _tmpHasCellSignal;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfHasCellSignal);
            _tmpHasCellSignal = _tmp != 0;
            final boolean _tmpHasRestrooms;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfHasRestrooms);
            _tmpHasRestrooms = _tmp_1 != 0;
            final boolean _tmpHasWaterSource;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfHasWaterSource);
            _tmpHasWaterSource = _tmp_2 != 0;
            final int _tmpEcoFeeKzt;
            _tmpEcoFeeKzt = _cursor.getInt(_cursorIndexOfEcoFeeKzt);
            final boolean _tmpOfflineReady;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfOfflineReady);
            _tmpOfflineReady = _tmp_3 != 0;
            final boolean _tmpIsSavedOffline;
            final int _tmp_4;
            _tmp_4 = _cursor.getInt(_cursorIndexOfIsSavedOffline);
            _tmpIsSavedOffline = _tmp_4 != 0;
            _item = new TrailEntity(_tmpId,_tmpName,_tmpRegion,_tmpDifficulty,_tmpDistanceKm,_tmpElevationGainMeters,_tmpDurationMinutes,_tmpDescription,_tmpImageResName,_tmpGpxAssetPath,_tmpStartLat,_tmpStartLon,_tmpImageUrlsJson,_tmpRoutePointsJson,_tmpHasCellSignal,_tmpHasRestrooms,_tmpHasWaterSource,_tmpEcoFeeKzt,_tmpOfflineReady,_tmpIsSavedOffline);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Object getTrailById(final String id, final Continuation<? super TrailEntity> $completion) {
    final String _sql = "SELECT * FROM trails WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, id);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<TrailEntity>() {
      @Override
      @Nullable
      public TrailEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfRegion = CursorUtil.getColumnIndexOrThrow(_cursor, "region");
          final int _cursorIndexOfDifficulty = CursorUtil.getColumnIndexOrThrow(_cursor, "difficulty");
          final int _cursorIndexOfDistanceKm = CursorUtil.getColumnIndexOrThrow(_cursor, "distanceKm");
          final int _cursorIndexOfElevationGainMeters = CursorUtil.getColumnIndexOrThrow(_cursor, "elevationGainMeters");
          final int _cursorIndexOfDurationMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "durationMinutes");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfImageResName = CursorUtil.getColumnIndexOrThrow(_cursor, "imageResName");
          final int _cursorIndexOfGpxAssetPath = CursorUtil.getColumnIndexOrThrow(_cursor, "gpxAssetPath");
          final int _cursorIndexOfStartLat = CursorUtil.getColumnIndexOrThrow(_cursor, "startLat");
          final int _cursorIndexOfStartLon = CursorUtil.getColumnIndexOrThrow(_cursor, "startLon");
          final int _cursorIndexOfImageUrlsJson = CursorUtil.getColumnIndexOrThrow(_cursor, "imageUrlsJson");
          final int _cursorIndexOfRoutePointsJson = CursorUtil.getColumnIndexOrThrow(_cursor, "routePointsJson");
          final int _cursorIndexOfHasCellSignal = CursorUtil.getColumnIndexOrThrow(_cursor, "hasCellSignal");
          final int _cursorIndexOfHasRestrooms = CursorUtil.getColumnIndexOrThrow(_cursor, "hasRestrooms");
          final int _cursorIndexOfHasWaterSource = CursorUtil.getColumnIndexOrThrow(_cursor, "hasWaterSource");
          final int _cursorIndexOfEcoFeeKzt = CursorUtil.getColumnIndexOrThrow(_cursor, "ecoFeeKzt");
          final int _cursorIndexOfOfflineReady = CursorUtil.getColumnIndexOrThrow(_cursor, "offlineReady");
          final int _cursorIndexOfIsSavedOffline = CursorUtil.getColumnIndexOrThrow(_cursor, "isSavedOffline");
          final TrailEntity _result;
          if (_cursor.moveToFirst()) {
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpName;
            _tmpName = _cursor.getString(_cursorIndexOfName);
            final String _tmpRegion;
            _tmpRegion = _cursor.getString(_cursorIndexOfRegion);
            final String _tmpDifficulty;
            _tmpDifficulty = _cursor.getString(_cursorIndexOfDifficulty);
            final double _tmpDistanceKm;
            _tmpDistanceKm = _cursor.getDouble(_cursorIndexOfDistanceKm);
            final int _tmpElevationGainMeters;
            _tmpElevationGainMeters = _cursor.getInt(_cursorIndexOfElevationGainMeters);
            final int _tmpDurationMinutes;
            _tmpDurationMinutes = _cursor.getInt(_cursorIndexOfDurationMinutes);
            final String _tmpDescription;
            _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            final String _tmpImageResName;
            _tmpImageResName = _cursor.getString(_cursorIndexOfImageResName);
            final String _tmpGpxAssetPath;
            _tmpGpxAssetPath = _cursor.getString(_cursorIndexOfGpxAssetPath);
            final double _tmpStartLat;
            _tmpStartLat = _cursor.getDouble(_cursorIndexOfStartLat);
            final double _tmpStartLon;
            _tmpStartLon = _cursor.getDouble(_cursorIndexOfStartLon);
            final String _tmpImageUrlsJson;
            _tmpImageUrlsJson = _cursor.getString(_cursorIndexOfImageUrlsJson);
            final String _tmpRoutePointsJson;
            _tmpRoutePointsJson = _cursor.getString(_cursorIndexOfRoutePointsJson);
            final boolean _tmpHasCellSignal;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfHasCellSignal);
            _tmpHasCellSignal = _tmp != 0;
            final boolean _tmpHasRestrooms;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfHasRestrooms);
            _tmpHasRestrooms = _tmp_1 != 0;
            final boolean _tmpHasWaterSource;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfHasWaterSource);
            _tmpHasWaterSource = _tmp_2 != 0;
            final int _tmpEcoFeeKzt;
            _tmpEcoFeeKzt = _cursor.getInt(_cursorIndexOfEcoFeeKzt);
            final boolean _tmpOfflineReady;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfOfflineReady);
            _tmpOfflineReady = _tmp_3 != 0;
            final boolean _tmpIsSavedOffline;
            final int _tmp_4;
            _tmp_4 = _cursor.getInt(_cursorIndexOfIsSavedOffline);
            _tmpIsSavedOffline = _tmp_4 != 0;
            _result = new TrailEntity(_tmpId,_tmpName,_tmpRegion,_tmpDifficulty,_tmpDistanceKm,_tmpElevationGainMeters,_tmpDurationMinutes,_tmpDescription,_tmpImageResName,_tmpGpxAssetPath,_tmpStartLat,_tmpStartLon,_tmpImageUrlsJson,_tmpRoutePointsJson,_tmpHasCellSignal,_tmpHasRestrooms,_tmpHasWaterSource,_tmpEcoFeeKzt,_tmpOfflineReady,_tmpIsSavedOffline);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<TrailEntity>> getSavedTrails() {
    final String _sql = "SELECT * FROM trails WHERE isSavedOffline = 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"trails"}, new Callable<List<TrailEntity>>() {
      @Override
      @NonNull
      public List<TrailEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfRegion = CursorUtil.getColumnIndexOrThrow(_cursor, "region");
          final int _cursorIndexOfDifficulty = CursorUtil.getColumnIndexOrThrow(_cursor, "difficulty");
          final int _cursorIndexOfDistanceKm = CursorUtil.getColumnIndexOrThrow(_cursor, "distanceKm");
          final int _cursorIndexOfElevationGainMeters = CursorUtil.getColumnIndexOrThrow(_cursor, "elevationGainMeters");
          final int _cursorIndexOfDurationMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "durationMinutes");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfImageResName = CursorUtil.getColumnIndexOrThrow(_cursor, "imageResName");
          final int _cursorIndexOfGpxAssetPath = CursorUtil.getColumnIndexOrThrow(_cursor, "gpxAssetPath");
          final int _cursorIndexOfStartLat = CursorUtil.getColumnIndexOrThrow(_cursor, "startLat");
          final int _cursorIndexOfStartLon = CursorUtil.getColumnIndexOrThrow(_cursor, "startLon");
          final int _cursorIndexOfImageUrlsJson = CursorUtil.getColumnIndexOrThrow(_cursor, "imageUrlsJson");
          final int _cursorIndexOfRoutePointsJson = CursorUtil.getColumnIndexOrThrow(_cursor, "routePointsJson");
          final int _cursorIndexOfHasCellSignal = CursorUtil.getColumnIndexOrThrow(_cursor, "hasCellSignal");
          final int _cursorIndexOfHasRestrooms = CursorUtil.getColumnIndexOrThrow(_cursor, "hasRestrooms");
          final int _cursorIndexOfHasWaterSource = CursorUtil.getColumnIndexOrThrow(_cursor, "hasWaterSource");
          final int _cursorIndexOfEcoFeeKzt = CursorUtil.getColumnIndexOrThrow(_cursor, "ecoFeeKzt");
          final int _cursorIndexOfOfflineReady = CursorUtil.getColumnIndexOrThrow(_cursor, "offlineReady");
          final int _cursorIndexOfIsSavedOffline = CursorUtil.getColumnIndexOrThrow(_cursor, "isSavedOffline");
          final List<TrailEntity> _result = new ArrayList<TrailEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final TrailEntity _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpName;
            _tmpName = _cursor.getString(_cursorIndexOfName);
            final String _tmpRegion;
            _tmpRegion = _cursor.getString(_cursorIndexOfRegion);
            final String _tmpDifficulty;
            _tmpDifficulty = _cursor.getString(_cursorIndexOfDifficulty);
            final double _tmpDistanceKm;
            _tmpDistanceKm = _cursor.getDouble(_cursorIndexOfDistanceKm);
            final int _tmpElevationGainMeters;
            _tmpElevationGainMeters = _cursor.getInt(_cursorIndexOfElevationGainMeters);
            final int _tmpDurationMinutes;
            _tmpDurationMinutes = _cursor.getInt(_cursorIndexOfDurationMinutes);
            final String _tmpDescription;
            _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            final String _tmpImageResName;
            _tmpImageResName = _cursor.getString(_cursorIndexOfImageResName);
            final String _tmpGpxAssetPath;
            _tmpGpxAssetPath = _cursor.getString(_cursorIndexOfGpxAssetPath);
            final double _tmpStartLat;
            _tmpStartLat = _cursor.getDouble(_cursorIndexOfStartLat);
            final double _tmpStartLon;
            _tmpStartLon = _cursor.getDouble(_cursorIndexOfStartLon);
            final String _tmpImageUrlsJson;
            _tmpImageUrlsJson = _cursor.getString(_cursorIndexOfImageUrlsJson);
            final String _tmpRoutePointsJson;
            _tmpRoutePointsJson = _cursor.getString(_cursorIndexOfRoutePointsJson);
            final boolean _tmpHasCellSignal;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfHasCellSignal);
            _tmpHasCellSignal = _tmp != 0;
            final boolean _tmpHasRestrooms;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfHasRestrooms);
            _tmpHasRestrooms = _tmp_1 != 0;
            final boolean _tmpHasWaterSource;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfHasWaterSource);
            _tmpHasWaterSource = _tmp_2 != 0;
            final int _tmpEcoFeeKzt;
            _tmpEcoFeeKzt = _cursor.getInt(_cursorIndexOfEcoFeeKzt);
            final boolean _tmpOfflineReady;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfOfflineReady);
            _tmpOfflineReady = _tmp_3 != 0;
            final boolean _tmpIsSavedOffline;
            final int _tmp_4;
            _tmp_4 = _cursor.getInt(_cursorIndexOfIsSavedOffline);
            _tmpIsSavedOffline = _tmp_4 != 0;
            _item = new TrailEntity(_tmpId,_tmpName,_tmpRegion,_tmpDifficulty,_tmpDistanceKm,_tmpElevationGainMeters,_tmpDurationMinutes,_tmpDescription,_tmpImageResName,_tmpGpxAssetPath,_tmpStartLat,_tmpStartLon,_tmpImageUrlsJson,_tmpRoutePointsJson,_tmpHasCellSignal,_tmpHasRestrooms,_tmpHasWaterSource,_tmpEcoFeeKzt,_tmpOfflineReady,_tmpIsSavedOffline);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
