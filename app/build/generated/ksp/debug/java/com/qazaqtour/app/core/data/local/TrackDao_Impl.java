package com.qazaqtour.app.core.data.local;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Integer;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class TrackDao_Impl implements TrackDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<RecordedTrackEntity> __insertionAdapterOfRecordedTrackEntity;

  private final EntityInsertionAdapter<EcoReportEntity> __insertionAdapterOfEcoReportEntity;

  public TrackDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfRecordedTrackEntity = new EntityInsertionAdapter<RecordedTrackEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `recorded_tracks` (`id`,`title`,`distanceKm`,`elevationGainMeters`,`durationSeconds`,`startedAtMillis`,`pointsJson`) VALUES (nullif(?, 0),?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final RecordedTrackEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getTitle());
        statement.bindDouble(3, entity.getDistanceKm());
        statement.bindLong(4, entity.getElevationGainMeters());
        statement.bindLong(5, entity.getDurationSeconds());
        statement.bindLong(6, entity.getStartedAtMillis());
        statement.bindString(7, entity.getPointsJson());
      }
    };
    this.__insertionAdapterOfEcoReportEntity = new EntityInsertionAdapter<EcoReportEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `eco_reports` (`id`,`latitude`,`longitude`,`category`,`note`,`timestampMillis`) VALUES (nullif(?, 0),?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final EcoReportEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindDouble(2, entity.getLatitude());
        statement.bindDouble(3, entity.getLongitude());
        statement.bindString(4, entity.getCategory());
        statement.bindString(5, entity.getNote());
        statement.bindLong(6, entity.getTimestampMillis());
      }
    };
  }

  @Override
  public Object insertTrack(final RecordedTrackEntity track,
      final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfRecordedTrackEntity.insertAndReturnId(track);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insertEcoReport(final EcoReportEntity report,
      final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfEcoReportEntity.insertAndReturnId(report);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<RecordedTrackEntity>> getAllRecordedTracks() {
    final String _sql = "SELECT * FROM recorded_tracks ORDER BY startedAtMillis DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"recorded_tracks"}, new Callable<List<RecordedTrackEntity>>() {
      @Override
      @NonNull
      public List<RecordedTrackEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfDistanceKm = CursorUtil.getColumnIndexOrThrow(_cursor, "distanceKm");
          final int _cursorIndexOfElevationGainMeters = CursorUtil.getColumnIndexOrThrow(_cursor, "elevationGainMeters");
          final int _cursorIndexOfDurationSeconds = CursorUtil.getColumnIndexOrThrow(_cursor, "durationSeconds");
          final int _cursorIndexOfStartedAtMillis = CursorUtil.getColumnIndexOrThrow(_cursor, "startedAtMillis");
          final int _cursorIndexOfPointsJson = CursorUtil.getColumnIndexOrThrow(_cursor, "pointsJson");
          final List<RecordedTrackEntity> _result = new ArrayList<RecordedTrackEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final RecordedTrackEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpTitle;
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            final double _tmpDistanceKm;
            _tmpDistanceKm = _cursor.getDouble(_cursorIndexOfDistanceKm);
            final int _tmpElevationGainMeters;
            _tmpElevationGainMeters = _cursor.getInt(_cursorIndexOfElevationGainMeters);
            final long _tmpDurationSeconds;
            _tmpDurationSeconds = _cursor.getLong(_cursorIndexOfDurationSeconds);
            final long _tmpStartedAtMillis;
            _tmpStartedAtMillis = _cursor.getLong(_cursorIndexOfStartedAtMillis);
            final String _tmpPointsJson;
            _tmpPointsJson = _cursor.getString(_cursorIndexOfPointsJson);
            _item = new RecordedTrackEntity(_tmpId,_tmpTitle,_tmpDistanceKm,_tmpElevationGainMeters,_tmpDurationSeconds,_tmpStartedAtMillis,_tmpPointsJson);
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
  public Flow<Integer> getEcoReportsCount() {
    final String _sql = "SELECT COUNT(*) FROM eco_reports";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"eco_reports"}, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Integer _result;
          if (_cursor.moveToFirst()) {
            final int _tmp;
            _tmp = _cursor.getInt(0);
            _result = _tmp;
          } else {
            _result = 0;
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
