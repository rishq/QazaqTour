package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.measurement.internal.zzae;
import com.google.android.gms.measurement.internal.zzbf;
import com.google.android.gms.measurement.internal.zzno;
import com.google.android.gms.measurement.internal.zzon;
import io.ktor.sse.ServerSentEventKt;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class vy30 extends qw60 {
    public static final String[] h = {"last_bundled_timestamp", "ALTER TABLE events ADD COLUMN last_bundled_timestamp INTEGER;", "last_bundled_day", "ALTER TABLE events ADD COLUMN last_bundled_day INTEGER;", "last_sampled_complex_event_id", "ALTER TABLE events ADD COLUMN last_sampled_complex_event_id INTEGER;", "last_sampling_rate", "ALTER TABLE events ADD COLUMN last_sampling_rate INTEGER;", "last_exempt_from_sampling", "ALTER TABLE events ADD COLUMN last_exempt_from_sampling INTEGER;", "current_session_count", "ALTER TABLE events ADD COLUMN current_session_count INTEGER;"};
    public static final String[] i = {"origin", "ALTER TABLE user_attributes ADD COLUMN origin TEXT;"};
    public static final String[] j = {"app_version", "ALTER TABLE apps ADD COLUMN app_version TEXT;", "app_store", "ALTER TABLE apps ADD COLUMN app_store TEXT;", "gmp_version", "ALTER TABLE apps ADD COLUMN gmp_version INTEGER;", "dev_cert_hash", "ALTER TABLE apps ADD COLUMN dev_cert_hash INTEGER;", "measurement_enabled", "ALTER TABLE apps ADD COLUMN measurement_enabled INTEGER;", "last_bundle_start_timestamp", "ALTER TABLE apps ADD COLUMN last_bundle_start_timestamp INTEGER;", "day", "ALTER TABLE apps ADD COLUMN day INTEGER;", "daily_public_events_count", "ALTER TABLE apps ADD COLUMN daily_public_events_count INTEGER;", "daily_events_count", "ALTER TABLE apps ADD COLUMN daily_events_count INTEGER;", "daily_conversions_count", "ALTER TABLE apps ADD COLUMN daily_conversions_count INTEGER;", "remote_config", "ALTER TABLE apps ADD COLUMN remote_config BLOB;", "config_fetched_time", "ALTER TABLE apps ADD COLUMN config_fetched_time INTEGER;", "failed_config_fetch_time", "ALTER TABLE apps ADD COLUMN failed_config_fetch_time INTEGER;", "app_version_int", "ALTER TABLE apps ADD COLUMN app_version_int INTEGER;", "firebase_instance_id", "ALTER TABLE apps ADD COLUMN firebase_instance_id TEXT;", "daily_error_events_count", "ALTER TABLE apps ADD COLUMN daily_error_events_count INTEGER;", "daily_realtime_events_count", "ALTER TABLE apps ADD COLUMN daily_realtime_events_count INTEGER;", "health_monitor_sample", "ALTER TABLE apps ADD COLUMN health_monitor_sample TEXT;", "android_id", "ALTER TABLE apps ADD COLUMN android_id INTEGER;", "adid_reporting_enabled", "ALTER TABLE apps ADD COLUMN adid_reporting_enabled INTEGER;", "ssaid_reporting_enabled", "ALTER TABLE apps ADD COLUMN ssaid_reporting_enabled INTEGER;", "admob_app_id", "ALTER TABLE apps ADD COLUMN admob_app_id TEXT;", "linked_admob_app_id", "ALTER TABLE apps ADD COLUMN linked_admob_app_id TEXT;", "dynamite_version", "ALTER TABLE apps ADD COLUMN dynamite_version INTEGER;", "safelisted_events", "ALTER TABLE apps ADD COLUMN safelisted_events TEXT;", "ga_app_id", "ALTER TABLE apps ADD COLUMN ga_app_id TEXT;", "config_last_modified_time", "ALTER TABLE apps ADD COLUMN config_last_modified_time TEXT;", "e_tag", "ALTER TABLE apps ADD COLUMN e_tag TEXT;", "session_stitching_token", "ALTER TABLE apps ADD COLUMN session_stitching_token TEXT;", "sgtm_upload_enabled", "ALTER TABLE apps ADD COLUMN sgtm_upload_enabled INTEGER;", "target_os_version", "ALTER TABLE apps ADD COLUMN target_os_version INTEGER;", "session_stitching_token_hash", "ALTER TABLE apps ADD COLUMN session_stitching_token_hash INTEGER;", "ad_services_version", "ALTER TABLE apps ADD COLUMN ad_services_version INTEGER;", "unmatched_first_open_without_ad_id", "ALTER TABLE apps ADD COLUMN unmatched_first_open_without_ad_id INTEGER;", "npa_metadata_value", "ALTER TABLE apps ADD COLUMN npa_metadata_value INTEGER;", "attribution_eligibility_status", "ALTER TABLE apps ADD COLUMN attribution_eligibility_status INTEGER;", "sgtm_preview_key", "ALTER TABLE apps ADD COLUMN sgtm_preview_key TEXT;", "dma_consent_state", "ALTER TABLE apps ADD COLUMN dma_consent_state INTEGER;", "daily_realtime_dcu_count", "ALTER TABLE apps ADD COLUMN daily_realtime_dcu_count INTEGER;", "bundle_delivery_index", "ALTER TABLE apps ADD COLUMN bundle_delivery_index INTEGER;", "serialized_npa_metadata", "ALTER TABLE apps ADD COLUMN serialized_npa_metadata TEXT;", "unmatched_pfo", "ALTER TABLE apps ADD COLUMN unmatched_pfo INTEGER;", "unmatched_uwa", "ALTER TABLE apps ADD COLUMN unmatched_uwa INTEGER;", "ad_campaign_info", "ALTER TABLE apps ADD COLUMN ad_campaign_info BLOB;", "daily_registered_triggers_count", "ALTER TABLE apps ADD COLUMN daily_registered_triggers_count INTEGER;"};
    public static final String[] k = {"realtime", "ALTER TABLE raw_events ADD COLUMN realtime INTEGER;"};
    public static final String[] l = {"has_realtime", "ALTER TABLE queue ADD COLUMN has_realtime INTEGER;", "retry_count", "ALTER TABLE queue ADD COLUMN retry_count INTEGER;"};
    public static final String[] m = {"session_scoped", "ALTER TABLE event_filters ADD COLUMN session_scoped BOOLEAN;"};
    public static final String[] n = {"session_scoped", "ALTER TABLE property_filters ADD COLUMN session_scoped BOOLEAN;"};
    public static final String[] o = {"previous_install_count", "ALTER TABLE app2 ADD COLUMN previous_install_count INTEGER;"};
    public static final String[] p = {"consent_source", "ALTER TABLE consent_settings ADD COLUMN consent_source INTEGER;", "dma_consent_settings", "ALTER TABLE consent_settings ADD COLUMN dma_consent_settings TEXT;", "storage_consent_at_bundling", "ALTER TABLE consent_settings ADD COLUMN storage_consent_at_bundling TEXT;"};
    public static final String[] q = {"idempotent", "CREATE INDEX IF NOT EXISTS trigger_uris_index ON trigger_uris (app_id);"};
    public final f340 f;
    public final s5d g;

    public vy30(ax60 ax60Var) {
        super(ax60Var);
        this.g = new s5d(((ln60) this.c).o);
        this.f = new f340(this, ((ln60) this.c).b);
    }

    public static void o2(ContentValues contentValues, Object obj) {
        cn1.u("value");
        if (obj instanceof String) {
            contentValues.put("value", (String) obj);
            return;
        }
        if (obj instanceof Long) {
            contentValues.put("value", (Long) obj);
        } else if (obj instanceof Double) {
            contentValues.put("value", (Double) obj);
        } else {
            k530.l("Invalid value type");
        }
    }

    public final boolean A2(String str, int i2, uw50 uw50Var) {
        Y1();
        S1();
        cn1.u(str);
        cn1.x(uw50Var);
        if (uw50Var.t().isEmpty()) {
            j().k.d("Event filter had no event name. Audience definition ignored. appId, audienceId, filterId", qc60.a2(str), Integer.valueOf(i2), String.valueOf(uw50Var.z() ? Integer.valueOf(uw50Var.q()) : null));
            return false;
        }
        byte[] bArrB = uw50Var.b();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("audience_id", Integer.valueOf(i2));
        contentValues.put("filter_id", uw50Var.z() ? Integer.valueOf(uw50Var.q()) : null);
        contentValues.put("event_name", uw50Var.t());
        contentValues.put("session_scoped", uw50Var.A() ? Boolean.valueOf(uw50Var.x()) : null);
        contentValues.put("data", bArrB);
        try {
            if (a2().insertWithOnConflict("event_filters", null, contentValues, 5) != -1) {
                return true;
            }
            j().h.a(qc60.a2(str), "Failed to insert event filter (got -1). appId");
            return true;
        } catch (SQLiteException e) {
            j().h.c("Error storing event filter. appId", qc60.a2(str), e);
            return false;
        }
    }

    public final boolean B2(String str, int i2, bx50 bx50Var) {
        Y1();
        S1();
        cn1.u(str);
        cn1.x(bx50Var);
        if (bx50Var.q().isEmpty()) {
            j().k.d("Property filter had no property name. Audience definition ignored. appId, audienceId, filterId", qc60.a2(str), Integer.valueOf(i2), String.valueOf(bx50Var.u() ? Integer.valueOf(bx50Var.m()) : null));
            return false;
        }
        byte[] bArrB = bx50Var.b();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("audience_id", Integer.valueOf(i2));
        contentValues.put("filter_id", bx50Var.u() ? Integer.valueOf(bx50Var.m()) : null);
        contentValues.put("property_name", bx50Var.q());
        contentValues.put("session_scoped", bx50Var.v() ? Boolean.valueOf(bx50Var.t()) : null);
        contentValues.put("data", bArrB);
        try {
            if (a2().insertWithOnConflict("property_filters", null, contentValues, 5) != -1) {
                return true;
            }
            j().h.a(qc60.a2(str), "Failed to insert property filter (got -1). appId");
            return false;
        } catch (SQLiteException e) {
            j().h.c("Error storing property filter. appId", qc60.a2(str), e);
            return false;
        }
    }

    @Override // defpackage.x0
    public final void D() {
        Y1();
        a2().setTransactionSuccessful();
    }

    public final boolean D2(ab40 ab40Var, long j2, boolean z) {
        S1();
        Y1();
        String str = ab40Var.a;
        cn1.u(str);
        byte[] bArrB = V1().m2(ab40Var).b();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("name", ab40Var.b);
        contentValues.put("timestamp", Long.valueOf(ab40Var.d));
        contentValues.put("metadata_fingerprint", Long.valueOf(j2));
        contentValues.put("data", bArrB);
        contentValues.put("realtime", Integer.valueOf(z ? 1 : 0));
        try {
            if (a2().insert("raw_events", null, contentValues) != -1) {
                return true;
            }
            j().h.a(qc60.a2(str), "Failed to insert raw event (got -1). appId");
            return false;
        } catch (SQLiteException e) {
            j().h.c("Error storing raw event. appId", qc60.a2(str), e);
            return false;
        }
    }

    public final void E0(Bundle bundle, String str) {
        cn1.x(bundle);
        S1();
        Y1();
        el30 el30Var = new el30();
        el30Var.d = this;
        el30Var.b = -1L;
        cn1.u(str);
        String str2 = str;
        el30Var.c = str2;
        List<q040> listK = el30Var.k();
        while (!listK.isEmpty()) {
            for (q040 q040Var : listK) {
                pe60 pe60VarV1 = V1();
                c360 c360Var = q040Var.d;
                Bundle bundle2 = new Bundle();
                for (f360 f360Var : c360Var.B()) {
                    if (f360Var.E()) {
                        bundle2.putDouble(f360Var.B(), f360Var.m());
                    } else if (f360Var.F()) {
                        bundle2.putFloat(f360Var.B(), f360Var.t());
                    } else if (f360Var.G()) {
                        bundle2.putLong(f360Var.B(), f360Var.y());
                    } else if (f360Var.I()) {
                        bundle2.putString(f360Var.B(), f360Var.C());
                    } else if (f360Var.D().isEmpty()) {
                        pe60VarV1.j().h.a(f360Var, "Unexpected parameter type for parameter");
                    } else {
                        bundle2.putParcelableArray(f360Var.B(), pe60.I2((ks60) f360Var.D()));
                    }
                }
                String string = bundle2.getString("_o");
                bundle2.remove("_o");
                if (string == null) {
                    string = "";
                }
                Q1().n2(bundle2, bundle);
                ab40 ab40Var = new ab40((ln60) this.c, string, str2, c360Var.A(), c360Var.y(), c360Var.x(), bundle2);
                long j2 = q040Var.a;
                long j3 = q040Var.b;
                boolean z = q040Var.c;
                S1();
                Y1();
                String str3 = ab40Var.a;
                cn1.u(str3);
                byte[] bArrB = V1().m2(ab40Var).b();
                ContentValues contentValues = new ContentValues();
                contentValues.put("app_id", str3);
                contentValues.put("name", ab40Var.b);
                contentValues.put("timestamp", Long.valueOf(ab40Var.d));
                contentValues.put("metadata_fingerprint", Long.valueOf(j3));
                contentValues.put("data", bArrB);
                contentValues.put("realtime", Integer.valueOf(z ? 1 : 0));
                try {
                    long jUpdate = a2().update("raw_events", contentValues, "rowid = ?", new String[]{String.valueOf(j2)});
                    if (jUpdate != 1) {
                        j().h.c("Failed to update raw event. appId, updatedRows", qc60.a2(str3), Long.valueOf(jUpdate));
                    }
                } catch (SQLiteException e) {
                    j().h.c("Error updating raw event. appId", qc60.a2(str3), e);
                }
                str2 = str;
            }
            listK = el30Var.k();
            str2 = str;
        }
    }

    public final boolean E2(ky60 ky60Var) {
        String str = ky60Var.b;
        S1();
        Y1();
        String str2 = ky60Var.a;
        String str3 = ky60Var.c;
        if (S2(str2, str3) == null) {
            if (qy60.b3(str3)) {
                if (I2("select count(1) from user_attributes where app_id=? and name not like '!_%' escape '!'", new String[]{str2}) >= Math.max(Math.min(((ln60) this.c).h.Z1(str2, se40.I), 100), 25)) {
                    return false;
                }
            } else if (!"_npa".equals(str3) && I2("select count(1) from user_attributes where app_id=? and origin=? AND name like '!_%' escape '!'", new String[]{str2, str}) >= 25) {
                return false;
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str2);
        contentValues.put("origin", str);
        contentValues.put("name", str3);
        contentValues.put("set_timestamp", Long.valueOf(ky60Var.d));
        o2(contentValues, ky60Var.e);
        try {
            if (a2().insertWithOnConflict("user_attributes", null, contentValues, 5) != -1) {
                return true;
            }
            j().h.a(qc60.a2(str2), "Failed to insert/update user property (got -1). appId");
            return true;
        } catch (SQLiteException e) {
            j().h.c("Error storing user property. appId", qc60.a2(str2), e);
            return true;
        }
    }

    public final boolean F2() {
        return ((ln60) this.c).b.getDatabasePath("google_app_measurement.db").exists();
    }

    public final String G2() {
        ((ln60) this.c).o.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        vw60 vw60Var = vw60.GOOGLE_SIGNAL;
        int iZza = vw60Var.zza();
        long jLongValue = ((Long) se40.F.a(null)).longValue();
        StringBuilder sb = new StringBuilder("(upload_type = ");
        sb.append(iZza);
        sb.append(" AND (ABS(creation_timestamp - ");
        sb.append(jCurrentTimeMillis);
        String strC = hza.c(jLongValue, ") > CAST(", " AS INTEGER)))", sb);
        int iZza2 = vw60Var.zza();
        long jLongValue2 = ((Long) se40.E.a(null)).longValue();
        StringBuilder sb2 = new StringBuilder("(upload_type != ");
        sb2.append(iZza2);
        sb2.append(" AND (ABS(creation_timestamp - ");
        sb2.append(jCurrentTimeMillis);
        return u.k("(", strC, " OR ", hza.c(jLongValue2, ") > CAST(", " AS INTEGER)))", sb2), ")");
    }

    public final long H2(String str) {
        cn1.u(str);
        cn1.u("first_open_count");
        S1();
        Y1();
        SQLiteDatabase sQLiteDatabaseA2 = a2();
        sQLiteDatabaseA2.beginTransaction();
        long j2 = 0;
        try {
            try {
                long jD2 = d2("select first_open_count from app2 where app_id=?", new String[]{str}, -1L);
                if (jD2 == -1) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("app_id", str);
                    contentValues.put("first_open_count", (Integer) 0);
                    contentValues.put("previous_install_count", (Integer) 0);
                    if (sQLiteDatabaseA2.insertWithOnConflict("app2", null, contentValues, 5) == -1) {
                        j().h.c("Failed to insert column (got -1). appId", qc60.a2(str), "first_open_count");
                        return -1L;
                    }
                    jD2 = 0;
                    j().h.d("Error inserting column. appId", qc60.a2(str), "first_open_count", e);
                    return j2;
                }
                try {
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put("app_id", str);
                    contentValues2.put("first_open_count", Long.valueOf(1 + jD2));
                    if (sQLiteDatabaseA2.update("app2", contentValues2, "app_id = ?", new String[]{str}) == 0) {
                        j().h.c("Failed to update column (got 0). appId", qc60.a2(str), "first_open_count");
                        return -1L;
                    }
                    sQLiteDatabaseA2.setTransactionSuccessful();
                    return jD2;
                } catch (SQLiteException e) {
                    e = e;
                    j2 = jD2;
                }
            } catch (SQLiteException e2) {
                e = e2;
            }
        } finally {
            sQLiteDatabaseA2.endTransaction();
        }
    }

    public final long I2(String str, String[] strArr) {
        Cursor cursor = null;
        try {
            try {
                Cursor cursorRawQuery = a2().rawQuery(str, strArr);
                if (!cursorRawQuery.moveToFirst()) {
                    throw new SQLiteException("Database returned empty set");
                }
                long j2 = cursorRawQuery.getLong(0);
                cursorRawQuery.close();
                return j2;
            } catch (SQLiteException e) {
                j().h.c("Database error", str, e);
                throw e;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0102  */
    public final List J2(String str, String str2, String str3) {
        vy30 vy30Var;
        String string;
        cn1.u(str);
        S1();
        Y1();
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                ArrayList arrayList2 = new ArrayList(3);
                String str4 = str;
                arrayList2.add(str4);
                StringBuilder sb = new StringBuilder("app_id=?");
                if (TextUtils.isEmpty(str2)) {
                    string = str2;
                } else {
                    string = str2;
                    try {
                        arrayList2.add(string);
                        sb.append(" and origin=?");
                    } catch (SQLiteException e) {
                        e = e;
                        vy30Var = this;
                        vy30Var.j().h.d("(2)Error querying user properties", qc60.a2(str), string, e);
                        List list = Collections.EMPTY_LIST;
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return list;
                    }
                }
                if (!TextUtils.isEmpty(str3)) {
                    arrayList2.add(str3 + "*");
                    sb.append(" and name glob ?");
                }
                cursorQuery = a2().query("user_attributes", new String[]{"name", "set_timestamp", "value", "origin"}, sb.toString(), (String[]) arrayList2.toArray(new String[arrayList2.size()]), null, null, "rowid", "1001");
                if (!cursorQuery.moveToFirst()) {
                    cursorQuery.close();
                    return arrayList;
                }
                while (arrayList.size() < 1000) {
                    String string2 = cursorQuery.getString(0);
                    long j2 = cursorQuery.getLong(1);
                    vy30Var = this;
                    try {
                        Object objF2 = vy30Var.f2(cursorQuery, 2);
                        string = cursorQuery.getString(3);
                        if (objF2 == null) {
                            vy30Var.j().h.d("(2)Read invalid user property value, ignoring it", qc60.a2(str4), string, str3);
                        } else {
                            arrayList.add(new ky60(str4, string, string2, j2, objF2));
                        }
                        if (!cursorQuery.moveToNext()) {
                            cursorQuery.close();
                            return arrayList;
                        }
                        str4 = str;
                    } catch (SQLiteException e2) {
                        e = e2;
                        vy30Var.j().h.d("(2)Error querying user properties", qc60.a2(str), string, e);
                        List list2 = Collections.EMPTY_LIST;
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return list2;
                    }
                }
                j().h.a(1000, "Read more than the max allowed user properties, ignoring excess");
                cursorQuery.close();
                return arrayList;
            } catch (SQLiteException e3) {
                e = e3;
                vy30Var = this;
                string = str2;
            }
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
    }

    public final void K2(Bundle bundle, String str) {
        S1();
        Y1();
        byte[] bArrB = V1().m2(new ab40((ln60) this.c, "", str, "dep", 0L, 0L, bundle)).b();
        j().p.c("Saving default event parameters, appId, data size", ((ln60) this.c).n.c(str), Integer.valueOf(bArrB.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("parameters", bArrB);
        try {
            if (a2().insertWithOnConflict("default_event_params", null, contentValues, 5) == -1) {
                j().h.a(qc60.a2(str), "Failed to insert default event parameters (got -1). appId");
            }
        } catch (SQLiteException e) {
            j().h.c("Error storing default event parameters. appId", qc60.a2(str), e);
        }
    }

    public final void L2(String str, ArrayList arrayList) {
        cn1.u(str);
        Y1();
        S1();
        SQLiteDatabase sQLiteDatabaseA2 = a2();
        try {
            long jI2 = I2("select count(1) from audience_filter_values where app_id=?", new String[]{str});
            int iMax = Math.max(0, Math.min(2000, ((ln60) this.c).h.Z1(str, se40.H)));
            if (jI2 <= iMax) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                Integer num = (Integer) arrayList.get(i2);
                if (num == null) {
                    return;
                }
                arrayList2.add(Integer.toString(num.intValue()));
            }
            sQLiteDatabaseA2.delete("audience_filter_values", d6e.B("audience_id in (select audience_id from audience_filter_values where app_id=? and audience_id not in ", d6e.B("(", TextUtils.join(",", arrayList2), ")"), " order by rowid desc limit -1 offset ?)"), new String[]{str, Integer.toString(iMax)});
        } catch (SQLiteException e) {
            j().h.c("Database error querying filters. appId", qc60.a2(str), e);
        }
    }

    public final void M2(String str, zp60 zp60Var) {
        cn1.x(str);
        cn1.x(zp60Var);
        S1();
        Y1();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("consent_state", zp60Var.m());
        contentValues.put("consent_source", Integer.valueOf(zp60Var.b));
        n2(contentValues);
    }

    public final long N2(String str) {
        cn1.u(str);
        S1();
        Y1();
        return d2("select first_open_count from app2 where app_id=?", new String[]{str}, -1L);
    }

    public final long O2(String str) {
        cn1.u(str);
        return d2("select count(1) from events where app_id=? and name not like '!_%' escape '!'", new String[]{str}, 0L);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x011b  */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x0059: MOVE (r9 I:??[OBJECT, ARRAY]) = (r10 I:??[OBJECT, ARRAY]) (LINE:90), block:B:14:0x0059 */
    public final zzae P2(String str, String str2) throws Throwable {
        String str3;
        Cursor cursorQuery;
        Cursor cursor;
        ln60 ln60Var = (ln60) this.c;
        cn1.u(str);
        cn1.u(str2);
        S1();
        Y1();
        Cursor cursor2 = null;
        try {
            try {
                cursorQuery = a2().query("conditional_properties", new String[]{"origin", "value", "active", "trigger_event_name", "trigger_timeout", "timed_out_event", "creation_timestamp", "triggered_event", "triggered_timestamp", "time_to_live", "expired_event"}, "app_id=? and name=?", new String[]{str, str2}, null, null, null);
                try {
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        return null;
                    }
                    String string = cursorQuery.getString(0);
                    if (string == null) {
                        string = "";
                    }
                    String str4 = string;
                    Object objF2 = f2(cursorQuery, 1);
                    boolean z = cursorQuery.getInt(2) != 0;
                    String string2 = cursorQuery.getString(3);
                    long j2 = cursorQuery.getLong(4);
                    pe60 pe60VarV1 = V1();
                    byte[] blob = cursorQuery.getBlob(5);
                    Parcelable.Creator<zzbf> creator = zzbf.CREATOR;
                    str3 = str2;
                    try {
                        zzae zzaeVar = new zzae(str, str4, new zzon(cursorQuery.getLong(8), objF2, str3, str4), cursorQuery.getLong(6), z, string2, (zzbf) pe60VarV1.e2(blob, creator), j2, (zzbf) V1().e2(cursorQuery.getBlob(7), creator), cursorQuery.getLong(9), (zzbf) V1().e2(cursorQuery.getBlob(10), creator));
                        if (cursorQuery.moveToNext()) {
                            j().h.c("Got multiple records for conditional property, expected one", qc60.a2(str), ln60Var.n.g(str3));
                        }
                        cursorQuery.close();
                        return zzaeVar;
                    } catch (SQLiteException e) {
                        e = e;
                    }
                } catch (SQLiteException e2) {
                    e = e2;
                    str3 = str2;
                }
            } catch (Throwable th) {
                th = th;
                cursor2 = cursor;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (SQLiteException e3) {
            e = e3;
            str3 = str2;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor2 != null) {
                cursor2.close();
            }
            throw th;
        }
        j().h.d("Error querying conditional property", qc60.a2(str), ln60Var.n.g(str3), e);
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x012a  */
    /* JADX WARN: Multi-variable type inference failed */
    public final ta40 Q2(String str, String str2, String str3) throws Throwable {
        Cursor cursorQuery;
        Boolean boolValueOf;
        cn1.u(str2);
        cn1.u(str3);
        S1();
        Y1();
        SQLiteCursor sQLiteCursor = 0;
        try {
            try {
                cursorQuery = a2().query(str, (String[]) new ArrayList(Arrays.asList("lifetime_count", "current_bundle_count", "last_fire_timestamp", "last_bundled_timestamp", "last_bundled_day", "last_sampled_complex_event_id", "last_sampling_rate", "last_exempt_from_sampling", "current_session_count")).toArray(new String[0]), "app_id=? and name=?", new String[]{str2, str3}, null, null, null);
                try {
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        return null;
                    }
                    long j2 = cursorQuery.getLong(0);
                    long j3 = cursorQuery.getLong(1);
                    long j4 = cursorQuery.getLong(2);
                    long j5 = cursorQuery.isNull(3) ? 0L : cursorQuery.getLong(3);
                    Long lValueOf = cursorQuery.isNull(4) ? null : Long.valueOf(cursorQuery.getLong(4));
                    Long lValueOf2 = cursorQuery.isNull(5) ? null : Long.valueOf(cursorQuery.getLong(5));
                    Long lValueOf3 = cursorQuery.isNull(6) ? null : Long.valueOf(cursorQuery.getLong(6));
                    if (cursorQuery.isNull(7)) {
                        boolValueOf = null;
                    } else {
                        boolValueOf = Boolean.valueOf(cursorQuery.getLong(7) == 1);
                    }
                    ta40 ta40Var = new ta40(str2, str3, j2, j3, cursorQuery.isNull(8) ? 0L : cursorQuery.getLong(8), j4, j5, lValueOf, lValueOf2, lValueOf3, boolValueOf);
                    if (cursorQuery.moveToNext()) {
                        j().h.a(qc60.a2(str2), "Got multiple records for event aggregates, expected one. appId");
                    }
                    cursorQuery.close();
                    return ta40Var;
                } catch (SQLiteException e) {
                    e = e;
                    j().h.d("Error querying events. appId", qc60.a2(str2), ((ln60) this.c).n.c(str3), e);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                sQLiteCursor = "current_bundle_count";
                if (sQLiteCursor != 0) {
                    sQLiteCursor.close();
                }
                throw th;
            }
        } catch (SQLiteException e2) {
            e = e2;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (sQLiteCursor != 0) {
                sQLiteCursor.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:140:0x042d  */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x00b2: MOVE (r4 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]) (LINE:179), block:B:14:0x00b2 */
    public final m560 R2(String str) {
        Cursor cursorQuery;
        Cursor cursor;
        Boolean boolValueOf;
        String string;
        ln60 ln60Var = (ln60) this.c;
        ax60 ax60Var = this.d;
        cn1.u(str);
        S1();
        Y1();
        Cursor cursor2 = null;
        try {
            try {
                cursorQuery = a2().query("apps", new String[]{"app_instance_id", "gmp_app_id", "resettable_device_id_hash", "last_bundle_index", "last_bundle_start_timestamp", "last_bundle_end_timestamp", "app_version", "app_store", "gmp_version", "dev_cert_hash", "measurement_enabled", "day", "daily_public_events_count", "daily_events_count", "daily_conversions_count", "config_fetched_time", "failed_config_fetch_time", "app_version_int", "firebase_instance_id", "daily_error_events_count", "daily_realtime_events_count", "health_monitor_sample", "android_id", "adid_reporting_enabled", "admob_app_id", "dynamite_version", "safelisted_events", "ga_app_id", "session_stitching_token", "sgtm_upload_enabled", "target_os_version", "session_stitching_token_hash", "ad_services_version", "unmatched_first_open_without_ad_id", "npa_metadata_value", "attribution_eligibility_status", "sgtm_preview_key", "dma_consent_state", "daily_realtime_dcu_count", "bundle_delivery_index", "serialized_npa_metadata", "unmatched_pfo", "unmatched_uwa", "ad_campaign_info"}, "app_id=?", new String[]{str}, null, null, null);
                try {
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        return null;
                    }
                    m560 m560Var = new m560(ax60Var.m, str);
                    ln60 ln60Var2 = m560Var.a;
                    iw60.a();
                    wu30 wu30Var = ln60Var.h;
                    i460 i460Var = se40.X0;
                    if (!wu30Var.e2(null, i460Var) || ax60Var.J(str).i(xp60.ANALYTICS_STORAGE)) {
                        m560Var.r(cursorQuery.getString(0));
                    }
                    boolean z = true;
                    m560Var.C(cursorQuery.getString(1));
                    iw60.a();
                    if (!ln60Var.h.e2(null, i460Var) || ax60Var.J(str).i(xp60.AD_STORAGE)) {
                        m560Var.G(cursorQuery.getString(2));
                    }
                    m560Var.Q(cursorQuery.getLong(3));
                    m560Var.R(cursorQuery.getLong(4));
                    m560Var.P(cursorQuery.getLong(5));
                    m560Var.x(cursorQuery.getString(6));
                    m560Var.v(cursorQuery.getString(7));
                    m560Var.M(cursorQuery.getLong(8));
                    m560Var.J(cursorQuery.getLong(9));
                    m560Var.s(cursorQuery.isNull(10) || cursorQuery.getInt(10) != 0);
                    m560Var.I(cursorQuery.getLong(11));
                    m560Var.F(cursorQuery.getLong(12));
                    m560Var.D(cursorQuery.getLong(13));
                    m560Var.z(cursorQuery.getLong(14));
                    m560Var.w(cursorQuery.getLong(15));
                    m560Var.L(cursorQuery.getLong(16));
                    m560Var.q(cursorQuery.isNull(17) ? -2147483648L : cursorQuery.getInt(17));
                    m560Var.A(cursorQuery.getString(18));
                    m560Var.B(cursorQuery.getLong(19));
                    m560Var.H(cursorQuery.getLong(20));
                    m560Var.E(cursorQuery.getString(21));
                    boolean z2 = cursorQuery.isNull(23) || cursorQuery.getInt(23) != 0;
                    dn60 dn60Var = ln60Var2.k;
                    ln60.e(dn60Var);
                    dn60Var.S1();
                    m560Var.Q |= m560Var.p != z2;
                    m560Var.p = z2;
                    m560Var.b(cursorQuery.getString(24));
                    m560Var.K(cursorQuery.isNull(25) ? 0L : cursorQuery.getLong(25));
                    if (!cursorQuery.isNull(26)) {
                        m560Var.c(Arrays.asList(cursorQuery.getString(26).split(",", -1)));
                    }
                    iw60.a();
                    if (!ln60Var.h.e2(null, i460Var) || ax60Var.J(str).i(xp60.ANALYTICS_STORAGE)) {
                        String string2 = cursorQuery.getString(28);
                        dn60 dn60Var2 = ln60Var2.k;
                        ln60.e(dn60Var2);
                        dn60Var2.S1();
                        m560Var.Q |= !Objects.equals(m560Var.u, string2);
                        m560Var.u = string2;
                    }
                    uz60.a();
                    if (ln60Var.h.e2(null, se40.w0)) {
                        Q1();
                        if (qy60.Z2(str)) {
                            boolean z3 = (cursorQuery.isNull(29) || cursorQuery.getInt(29) == 0) ? false : true;
                            dn60 dn60Var3 = ln60Var2.k;
                            ln60.e(dn60Var3);
                            dn60Var3.S1();
                            m560Var.Q |= m560Var.v != z3;
                            m560Var.v = z3;
                            m560Var.O(cursorQuery.getLong(39));
                            if (ln60Var.h.e2(null, se40.x0)) {
                                String string3 = cursorQuery.getString(36);
                                dn60 dn60Var4 = ln60Var2.k;
                                ln60.e(dn60Var4);
                                dn60Var4.S1();
                                m560Var.Q |= m560Var.D != string3;
                                m560Var.D = string3;
                            }
                        }
                    }
                    m560Var.T(cursorQuery.getLong(30));
                    m560Var.S(cursorQuery.getLong(31));
                    pz60.a();
                    if (ln60Var.h.e2(str, se40.G0)) {
                        int i2 = cursorQuery.getInt(32);
                        dn60 dn60Var5 = ln60Var2.k;
                        ln60.e(dn60Var5);
                        dn60Var5.S1();
                        m560Var.Q |= m560Var.y != i2;
                        m560Var.y = i2;
                        m560Var.u(cursorQuery.getLong(35));
                    }
                    boolean z4 = (cursorQuery.isNull(33) || cursorQuery.getInt(33) == 0) ? false : true;
                    dn60 dn60Var6 = ln60Var2.k;
                    ln60.e(dn60Var6);
                    dn60Var6.S1();
                    m560Var.Q |= m560Var.z != z4;
                    m560Var.z = z4;
                    if (cursorQuery.isNull(34)) {
                        boolValueOf = null;
                    } else {
                        boolValueOf = Boolean.valueOf(cursorQuery.getInt(34) != 0);
                    }
                    dn60 dn60Var7 = ln60Var2.k;
                    ln60.e(dn60Var7);
                    dn60Var7.S1();
                    m560Var.Q |= !Objects.equals(m560Var.r, boolValueOf);
                    m560Var.r = boolValueOf;
                    m560Var.t(cursorQuery.getInt(37));
                    m560Var.p(cursorQuery.getInt(38));
                    if (cursorQuery.isNull(40)) {
                        string = "";
                    } else {
                        string = cursorQuery.getString(40);
                        cn1.x(string);
                    }
                    dn60 dn60Var8 = ln60Var2.k;
                    ln60.e(dn60Var8);
                    dn60Var8.S1();
                    m560Var.Q |= m560Var.H != string;
                    m560Var.H = string;
                    if (ln60Var.h.e2(null, se40.V0)) {
                        if (!cursorQuery.isNull(41)) {
                            Long lValueOf = Long.valueOf(cursorQuery.getLong(41));
                            dn60 dn60Var9 = ln60Var2.k;
                            ln60.e(dn60Var9);
                            dn60Var9.S1();
                            m560Var.Q |= !Objects.equals(m560Var.A, lValueOf);
                            m560Var.A = lValueOf;
                        }
                        if (!cursorQuery.isNull(42)) {
                            Long lValueOf2 = Long.valueOf(cursorQuery.getLong(42));
                            dn60 dn60Var10 = ln60Var2.k;
                            ln60.e(dn60Var10);
                            dn60Var10.S1();
                            m560Var.Q |= !Objects.equals(m560Var.B, lValueOf2);
                            m560Var.B = lValueOf2;
                        }
                    }
                    ry60.a();
                    if (ln60Var.h.e2(str, se40.T0)) {
                        byte[] blob = cursorQuery.getBlob(43);
                        dn60 dn60Var11 = ln60Var2.k;
                        ln60.e(dn60Var11);
                        dn60Var11.S1();
                        boolean z5 = m560Var.Q;
                        if (m560Var.I == blob) {
                            z = false;
                        }
                        m560Var.Q = z5 | z;
                        m560Var.I = blob;
                    }
                    dn60 dn60Var12 = ln60Var2.k;
                    ln60.e(dn60Var12);
                    dn60Var12.S1();
                    m560Var.Q = false;
                    if (cursorQuery.moveToNext()) {
                        j().h.a(qc60.a2(str), "Got multiple records for app, expected one. appId");
                    }
                    cursorQuery.close();
                    return m560Var;
                } catch (SQLiteException e) {
                    e = e;
                    j().h.c("Error querying app. appId", qc60.a2(str), e);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                cursor2 = cursor;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (SQLiteException e2) {
            e = e2;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor2 != null) {
                cursor2.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x009e  */
    /* JADX WARN: Code duplicated, block: B:46:? A[SYNTHETIC] */
    public final ky60 S2(String str, String str2) {
        Throwable th;
        String str3;
        String str4;
        SQLiteException sQLiteException;
        Cursor cursorQuery;
        cn1.u(str);
        cn1.u(str2);
        S1();
        Y1();
        Cursor cursor = null;
        try {
            cursorQuery = a2().query("user_attributes", new String[]{"set_timestamp", "value", "origin"}, "app_id=? and name=?", new String[]{str, str2}, null, null, null);
            try {
                try {
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        return null;
                    }
                    long j2 = cursorQuery.getLong(0);
                    Object objF2 = f2(cursorQuery, 1);
                    if (objF2 == null) {
                        cursorQuery.close();
                        return null;
                    }
                    str3 = str;
                    str4 = str2;
                    try {
                        ky60 ky60Var = new ky60(str3, cursorQuery.getString(2), str4, j2, objF2);
                        if (cursorQuery.moveToNext()) {
                            j().h.a(qc60.a2(str3), "Got multiple records for user property, expected one. appId");
                        }
                        cursorQuery.close();
                        return ky60Var;
                    } catch (SQLiteException e) {
                        e = e;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    cursor = cursorQuery;
                    if (cursor != null) {
                        throw th;
                    }
                    cursor.close();
                    throw th;
                }
            } catch (SQLiteException e2) {
                e = e2;
                str3 = str;
                str4 = str2;
            }
            sQLiteException = e;
        } catch (SQLiteException e3) {
            str3 = str;
            str4 = str2;
            sQLiteException = e3;
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
            if (cursor != null) {
                throw th;
            }
            cursor.close();
            throw th;
        }
        j().h.d("Error querying user property. appId", qc60.a2(str3), ((ln60) this.c).n.g(str4), sQLiteException);
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    public final zp60 T2(String str) {
        cn1.x(str);
        S1();
        Y1();
        return zp60.d(100, h2("select storage_consent_at_bundling from consent_settings where app_id=? limit 1;", new String[]{str}));
    }

    public final void V2(String str, String str2) {
        cn1.u(str);
        cn1.u(str2);
        S1();
        Y1();
        try {
            a2().delete("user_attributes", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e) {
            j().h.d("Error deleting user property. appId", qc60.a2(str), ((ln60) this.c).n.g(str2), e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0060  */
    public final zp60 W2(String str) {
        Cursor cursorRawQuery;
        cn1.x(str);
        S1();
        Y1();
        Cursor cursor = null;
        zp60VarD = null;
        zp60VarD = null;
        zp60 zp60VarD = null;
        try {
            cursorRawQuery = a2().rawQuery("select consent_state, consent_source from consent_settings where app_id=? limit 1;", new String[]{str});
            try {
                try {
                    if (cursorRawQuery.moveToFirst()) {
                        zp60VarD = zp60.d(cursorRawQuery.getInt(1), cursorRawQuery.getString(0));
                        cursorRawQuery.close();
                    } else {
                        j().p.b("No data found");
                        cursorRawQuery.close();
                    }
                } catch (SQLiteException e) {
                    e = e;
                    j().h.a(e, "Error querying database.");
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                }
            } catch (Throwable th) {
                th = th;
                cursor = cursorRawQuery;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        } catch (SQLiteException e2) {
            e = e2;
            cursorRawQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
        return zp60VarD == null ? zp60.c : zp60VarD;
    }

    public final void X2(String str, String str2) {
        cn1.u(str2);
        S1();
        Y1();
        try {
            a2().delete(str, "app_id=?", new String[]{str2});
        } catch (SQLiteException e) {
            j().h.c("Error deleting snapshot. appId", qc60.a2(str2), e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [android.database.Cursor] */
    public final n35 Y2(String str) throws Throwable {
        Throwable th;
        Cursor cursorQuery;
        cn1.u(str);
        S1();
        Y1();
        uz60.a();
        ?? r3 = 0;
        ?? E2 = ((ln60) this.c).h.e2(null, se40.A0);
        try {
            if (E2 != 0) {
                try {
                    cursorQuery = a2().query("upload_queue", new String[]{"rowId", "app_id", "measurement_batch", "upload_uri", "upload_headers", "upload_type", "retry_count"}, "app_id=? AND NOT ".concat(G2()), new String[]{str}, null, null, "creation_timestamp ASC", "1");
                    try {
                        if (!cursorQuery.moveToFirst()) {
                            cursorQuery.close();
                            return null;
                        }
                        String string = cursorQuery.getString(3);
                        if (TextUtils.isEmpty(string)) {
                            j().o.b("Upload uri is null or empty. Destination is unknown. Dropping batch. ");
                            cursorQuery.close();
                            return null;
                        }
                        try {
                            h360 h360Var = (h360) pe60.o2(i360.s(), cursorQuery.getBlob(2));
                            vw60 vw60Var = vw60.values()[cursorQuery.getInt(5)];
                            if (vw60Var == vw60.SGTM || vw60Var == vw60.GOOGLE_ANALYTICS) {
                                if (cursorQuery.getInt(6) > 0) {
                                    ArrayList arrayList = new ArrayList();
                                    Iterator it = Collections.unmodifiableList(((i360) h360Var.c).x()).iterator();
                                    while (it.hasNext()) {
                                        j360 j360Var = (j360) ((k360) it.next()).i();
                                        int i2 = cursorQuery.getInt(6);
                                        j360Var.e();
                                        k360.n1((k360) j360Var.c, i2);
                                        arrayList.add((k360) j360Var.d());
                                    }
                                    h360Var.e();
                                    i360.t((i360) h360Var.c);
                                    h360Var.e();
                                    i360.q((i360) h360Var.c, arrayList);
                                }
                            }
                            HashMap map = new HashMap();
                            String string2 = cursorQuery.getString(4);
                            if (string2 != null) {
                                for (String str2 : string2.split(ServerSentEventKt.END_OF_LINE)) {
                                    if (str2.isEmpty()) {
                                        break;
                                    }
                                    String[] strArrSplit = str2.split("=", 2);
                                    if (strArrSplit.length != 2) {
                                        j().h.a(str2, "Invalid upload header: ");
                                        break;
                                    }
                                    map.put(strArrSplit[0], strArrSplit[1]);
                                }
                            }
                            long j2 = cursorQuery.getLong(0);
                            i360 i360Var = (i360) h360Var.d();
                            n35 n35Var = new n35();
                            n35Var.c = j2;
                            n35Var.d = i360Var;
                            n35Var.e = string;
                            n35Var.b = map;
                            n35Var.f = vw60Var;
                            cursorQuery.close();
                            return n35Var;
                        } catch (IOException e) {
                            j().h.c("Failed to queued MeasurementBatch from upload_queue. appId", str, e);
                            cursorQuery.close();
                            return null;
                        }
                    } catch (SQLiteException e2) {
                        e = e2;
                        j().h.c("Error to querying MeasurementBatch from upload_queue. appId", str, e);
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return null;
                    }
                } catch (SQLiteException e3) {
                    e = e3;
                    cursorQuery = null;
                } catch (Throwable th2) {
                    th = th2;
                    if (r3 == 0) {
                        throw th;
                    }
                    r3.close();
                    throw th;
                }
            }
            return null;
        } catch (Throwable th3) {
            th = th3;
            r3 = E2;
        }
    }

    @Override // defpackage.qw60
    public final boolean Z1() {
        return false;
    }

    public final List Z2(String str) {
        String str2;
        cn1.u(str);
        S1();
        Y1();
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = a2().query("user_attributes", new String[]{"name", "origin", "set_timestamp", "value"}, "app_id=?", new String[]{str}, null, null, "rowid", "1000");
                if (!cursorQuery.moveToFirst()) {
                    cursorQuery.close();
                    return arrayList;
                }
                while (true) {
                    String string = cursorQuery.getString(0);
                    String string2 = cursorQuery.getString(1);
                    if (string2 == null) {
                        string2 = "";
                    }
                    String str3 = string2;
                    long j2 = cursorQuery.getLong(2);
                    Object objF2 = f2(cursorQuery, 3);
                    if (objF2 == null) {
                        j().h.a(qc60.a2(str), "Read invalid user property value, ignoring it. appId");
                        str2 = str;
                    } else {
                        str2 = str;
                        arrayList.add(new ky60(str2, str3, string, j2, objF2));
                    }
                    try {
                        if (!cursorQuery.moveToNext()) {
                            cursorQuery.close();
                            return arrayList;
                        }
                        str = str2;
                    } catch (SQLiteException e) {
                        e = e;
                    }
                }
            } catch (Throwable th) {
                if (cursorQuery == null) {
                    throw th;
                }
                cursorQuery.close();
                throw th;
            }
        } catch (SQLiteException e2) {
            e = e2;
            str2 = str;
        }
        j().h.c("Error querying user properties. appId", qc60.a2(str2), e);
        List list = Collections.EMPTY_LIST;
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return list;
    }

    public final SQLiteDatabase a2() {
        S1();
        try {
            return this.f.getWritableDatabase();
        } catch (SQLiteException e) {
            j().k.a(e, "Error opening database");
            throw e;
        }
    }

    public final void a3() {
        Y1();
        a2().beginTransaction();
    }

    /* JADX WARN: Code duplicated, block: B:24:0x003a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v2 */
    public final String b2() throws Throwable {
        Cursor cursorRawQuery;
        SQLiteDatabase sQLiteDatabaseA2 = a2();
        ?? r1 = 0;
        try {
            try {
                cursorRawQuery = sQLiteDatabaseA2.rawQuery("select app_id from queue order by has_realtime desc, rowid asc limit 1;", null);
                try {
                    if (!cursorRawQuery.moveToFirst()) {
                        cursorRawQuery.close();
                        return null;
                    }
                    String string = cursorRawQuery.getString(0);
                    cursorRawQuery.close();
                    return string;
                } catch (SQLiteException e) {
                    e = e;
                    j().h.a(e, "Database error getting next bundle app id");
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                r1 = sQLiteDatabaseA2;
                if (r1 != 0) {
                    r1.close();
                }
                throw th;
            }
        } catch (SQLiteException e2) {
            e = e2;
            cursorRawQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (r1 != 0) {
                r1.close();
            }
            throw th;
        }
    }

    public final void b3(String str) {
        S1();
        Y1();
        try {
            a2().execSQL("delete from default_event_params where app_id=?", new String[]{str});
        } catch (SQLiteException e) {
            j().h.a(e, "Error clearing default event params");
        }
    }

    public final long c2(String str) {
        cn1.u(str);
        S1();
        Y1();
        try {
            return a2().delete("raw_events", "rowid in (select rowid from raw_events where app_id=? order by rowid desc limit -1 offset ?)", new String[]{str, String.valueOf(Math.max(0, Math.min(1000000, ((ln60) this.c).h.Z1(str, se40.q))))});
        } catch (SQLiteException e) {
            j().h.c("Error deleting over the limit events. appId", qc60.a2(str), e);
            return 0L;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006b  */
    /* JADX WARN: Code duplicated, block: B:33:? A[SYNTHETIC] */
    public final void c3(String str) {
        ta40 ta40VarQ2;
        X2("events_snapshot", str);
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = a2().query("events", (String[]) Collections.singletonList("name").toArray(new String[0]), "app_id=?", new String[]{str}, null, null, null);
                if (!cursorQuery.moveToFirst()) {
                    cursorQuery.close();
                    return;
                }
                do {
                    String string = cursorQuery.getString(0);
                    if (string != null && (ta40VarQ2 = Q2("events", str, string)) != null) {
                        t2("events_snapshot", ta40VarQ2);
                    }
                } while (cursorQuery.moveToNext());
                cursorQuery.close();
                return;
            } catch (SQLiteException e) {
                j().h.c("Error creating snapshot. appId", qc60.a2(str), e);
                if (cursorQuery != null) {
                    cursorQuery.close();
                    return;
                }
                return;
            }
        } catch (Throwable th) {
            if (cursorQuery != null) {
                throw th;
            }
            cursorQuery.close();
            throw th;
        }
        if (cursorQuery != null) {
            throw th;
        }
        cursorQuery.close();
        throw th;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002e  */
    public final long d2(String str, String[] strArr, long j2) {
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = a2().rawQuery(str, strArr);
                if (!cursorRawQuery.moveToFirst()) {
                    cursorRawQuery.close();
                    return j2;
                }
                long j3 = cursorRawQuery.getLong(0);
                cursorRawQuery.close();
                return j3;
            } catch (SQLiteException e) {
                j().h.c("Database error", str, e);
                throw e;
            }
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
        if (cursorRawQuery != null) {
            cursorRawQuery.close();
        }
        throw th;
    }

    /* JADX WARN: Code duplicated, block: B:70:0x0104  */
    /* JADX WARN: Code duplicated, block: B:75:0x0110 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x0112 A[ADDED_TO_REGION] */
    public final void d3(String str) throws Throwable {
        boolean z;
        ta40 ta40VarQ2;
        ArrayList arrayList = new ArrayList(Arrays.asList("name", "lifetime_count"));
        ta40 ta40VarQ3 = Q2("events", str, "_f");
        ta40 ta40VarQ4 = Q2("events", str, "_v");
        X2("events", str);
        boolean z2 = false;
        Cursor cursor = null;
        try {
            Cursor cursorQuery = a2().query("events_snapshot", (String[]) arrayList.toArray(new String[0]), "app_id=?", new String[]{str}, null, null, null);
            try {
                if (!cursorQuery.moveToFirst()) {
                    cursorQuery.close();
                    if (ta40VarQ3 != null) {
                        t2("events", ta40VarQ3);
                    } else if (ta40VarQ4 != null) {
                        t2("events", ta40VarQ4);
                    }
                    X2("events_snapshot", str);
                    return;
                }
                boolean z3 = false;
                z = false;
                do {
                    try {
                        String string = cursorQuery.getString(0);
                        if (((ln60) this.c).h.e2(null, se40.Z0)) {
                            if (cursorQuery.getLong(1) >= 1) {
                                if ("_f".equals(string)) {
                                    z3 = true;
                                } else if ("_v".equals(string)) {
                                    z = true;
                                }
                            }
                        } else if ("_f".equals(string)) {
                            z3 = true;
                        } else if ("_v".equals(string)) {
                            z = true;
                        }
                        if (string != null && (ta40VarQ2 = Q2("events_snapshot", str, string)) != null) {
                            t2("events", ta40VarQ2);
                        }
                    } catch (SQLiteException e) {
                        e = e;
                        cursor = cursorQuery;
                        z2 = z3;
                        try {
                            j().h.c("Error querying snapshot. appId", qc60.a2(str), e);
                            if (cursor != null) {
                                cursor.close();
                            }
                            if (!z2 && ta40VarQ3 != null) {
                                t2("events", ta40VarQ3);
                            } else if (!z && ta40VarQ4 != null) {
                                t2("events", ta40VarQ4);
                            }
                            X2("events_snapshot", str);
                            return;
                        } catch (Throwable th) {
                            th = th;
                            if (cursor != null) {
                                cursor.close();
                            }
                            if (z2 && ta40VarQ3 != null) {
                                t2("events", ta40VarQ3);
                            } else if (!z && ta40VarQ4 != null) {
                                t2("events", ta40VarQ4);
                            }
                            X2("events_snapshot", str);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        cursor = cursorQuery;
                        z2 = z3;
                        if (cursor != null) {
                            cursor.close();
                        }
                        if (z2) {
                            if (!z) {
                                t2("events", ta40VarQ4);
                            }
                        } else if (!z) {
                            t2("events", ta40VarQ4);
                        }
                        X2("events_snapshot", str);
                        throw th;
                    }
                } while (cursorQuery.moveToNext());
                cursorQuery.close();
                if (!z3 && ta40VarQ3 != null) {
                    t2("events", ta40VarQ3);
                } else if (!z && ta40VarQ4 != null) {
                    t2("events", ta40VarQ4);
                }
                X2("events_snapshot", str);
            } catch (SQLiteException e2) {
                e = e2;
                z = false;
                cursor = cursorQuery;
            } catch (Throwable th3) {
                th = th3;
                z = false;
                cursor = cursorQuery;
            }
        } catch (SQLiteException e3) {
            e = e3;
            z = false;
        } catch (Throwable th4) {
            th = th4;
            z = false;
        }
    }

    public final long e2(k360 k360Var) {
        S1();
        Y1();
        cn1.u(k360Var.b2());
        byte[] bArrB = k360Var.b();
        long jB2 = V1().b2(bArrB);
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", k360Var.b2());
        contentValues.put("metadata_fingerprint", Long.valueOf(jB2));
        contentValues.put("metadata", bArrB);
        try {
            a2().insertWithOnConflict("raw_events_metadata", null, contentValues, 4);
            return jB2;
        } catch (SQLiteException e) {
            j().h.c("Error storing raw event metadata. appId", qc60.a2(k360Var.b2()), e);
            throw e;
        }
    }

    public final boolean e3(String str) {
        uz60.a();
        return ((ln60) this.c).h.e2(null, se40.A0) && I2("SELECT COUNT(1) > 0 FROM upload_queue WHERE app_id=? AND NOT ".concat(G2()), new String[]{str}) != 0;
    }

    public final Object f2(Cursor cursor, int i2) {
        int type = cursor.getType(i2);
        if (type == 0) {
            j().h.b("Loaded invalid null value from database");
            return null;
        }
        if (type == 1) {
            return Long.valueOf(cursor.getLong(i2));
        }
        if (type == 2) {
            return Double.valueOf(cursor.getDouble(i2));
        }
        if (type == 3) {
            return cursor.getString(i2);
        }
        if (type != 4) {
            j().h.a(Integer.valueOf(type), "Loaded invalid unknown value type, ignoring it");
            return null;
        }
        j().h.b("Loaded invalid blob type value, ignoring it");
        return null;
    }

    public final void f3() {
        Y1();
        a2().endTransaction();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0053  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r4v0, types: [long] */
    public final String g2(long j2) throws Throwable {
        Cursor cursorRawQuery;
        S1();
        Y1();
        ?? r0 = 0;
        try {
            try {
                cursorRawQuery = a2().rawQuery("select app_id from apps where app_id in (select distinct app_id from raw_events) and config_fetched_time < ? order by failed_config_fetch_time limit 1;", new String[]{String.valueOf((long) j2)});
                try {
                    if (cursorRawQuery.moveToFirst()) {
                        String string = cursorRawQuery.getString(0);
                        cursorRawQuery.close();
                        return string;
                    }
                    j().p.b("No expired configs for apps with pending events");
                    cursorRawQuery.close();
                    return null;
                } catch (SQLiteException e) {
                    e = e;
                    j().h.a(e, "Error selecting expired configs");
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                r0 = j2;
                if (r0 != 0) {
                    r0.close();
                }
                throw th;
            }
        } catch (SQLiteException e2) {
            e = e2;
            cursorRawQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (r0 != 0) {
                r0.close();
            }
            throw th;
        }
    }

    public final void g3() {
        ln60 ln60Var = (ln60) this.c;
        S1();
        Y1();
        if (F2()) {
            ax60 ax60Var = this.d;
            long jA = ax60Var.j.g.a();
            ln60Var.o.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (Math.abs(jElapsedRealtime - jA) > ((Long) se40.z.a(null)).longValue()) {
                ax60Var.j.g.b(jElapsedRealtime);
                S1();
                Y1();
                if (F2()) {
                    SQLiteDatabase sQLiteDatabaseA2 = a2();
                    ln60Var.o.getClass();
                    int iDelete = sQLiteDatabaseA2.delete("queue", "abs(bundle_end_timestamp - ?) > cast(? as integer)", new String[]{String.valueOf(System.currentTimeMillis()), String.valueOf(((Long) se40.E.a(null)).longValue())});
                    if (iDelete > 0) {
                        j().p.a(Integer.valueOf(iDelete), "Deleted stale rows. rowsDeleted");
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0030  */
    public final String h2(String str, String[] strArr) {
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = a2().rawQuery(str, strArr);
                if (!cursorRawQuery.moveToFirst()) {
                    cursorRawQuery.close();
                    return "";
                }
                String string = cursorRawQuery.getString(0);
                cursorRawQuery.close();
                return string;
            } catch (SQLiteException e) {
                j().h.c("Database error", str, e);
                throw e;
            }
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
        if (cursorRawQuery != null) {
            cursorRawQuery.close();
        }
        throw th;
    }

    public final List i2(int i2, int i3, String str) {
        long jV;
        long jV2;
        S1();
        Y1();
        int i4 = 1;
        cn1.p(i2 > 0);
        cn1.p(i3 > 0);
        cn1.u(str);
        Cursor cursor = null;
        try {
            try {
                Cursor cursorQuery = a2().query("queue", new String[]{"rowid", "data", "retry_count"}, "app_id=?", new String[]{str}, null, null, "rowid", String.valueOf(i2));
                if (!cursorQuery.moveToFirst()) {
                    List list = Collections.EMPTY_LIST;
                    cursorQuery.close();
                    return list;
                }
                ArrayList arrayList = new ArrayList();
                int length = 0;
                while (true) {
                    long j2 = cursorQuery.getLong(0);
                    try {
                        byte[] bArrJ2 = V1().J2(cursorQuery.getBlob(i4));
                        if (!arrayList.isEmpty() && bArrJ2.length + length > i3) {
                            break;
                        }
                        try {
                            j360 j360Var = (j360) pe60.o2(k360.Z1(), bArrJ2);
                            if (!arrayList.isEmpty()) {
                                k360 k360Var = (k360) ((Pair) arrayList.get(0)).first;
                                k360 k360Var2 = (k360) j360Var.d();
                                if (!k360Var.E().equals(k360Var2.E()) || !k360Var.D().equals(k360Var2.D()) || k360Var.U() != k360Var2.U() || !k360Var.F().equals(k360Var2.F())) {
                                    break;
                                }
                                Iterator it = k360Var.S().iterator();
                                while (true) {
                                    jV = -1;
                                    if (!it.hasNext()) {
                                        jV2 = -1;
                                        break;
                                    }
                                    r360 r360Var = (r360) it.next();
                                    if ("_npa".equals(r360Var.z())) {
                                        jV2 = r360Var.v();
                                        break;
                                    }
                                }
                                for (r360 r360Var2 : k360Var2.S()) {
                                    if ("_npa".equals(r360Var2.z())) {
                                        jV = r360Var2.v();
                                        break;
                                    }
                                }
                                if (jV2 != jV) {
                                    break;
                                }
                            }
                            if (!cursorQuery.isNull(2)) {
                                int i5 = cursorQuery.getInt(2);
                                j360Var.e();
                                k360.n1((k360) j360Var.c, i5);
                            }
                            length += bArrJ2.length;
                            arrayList.add(Pair.create((k360) j360Var.d(), Long.valueOf(j2)));
                        } catch (IOException e) {
                            j().h.c("Failed to merge queued bundle. appId", qc60.a2(str), e);
                        }
                        if (!cursorQuery.moveToNext() || length > i3) {
                            break;
                        }
                        i4 = 1;
                    } catch (IOException e2) {
                        j().h.c("Failed to unzip queued bundle. appId", qc60.a2(str), e2);
                    }
                }
                cursorQuery.close();
                return arrayList;
            } catch (SQLiteException e3) {
                j().h.c("Error querying bundles. appId", qc60.a2(str), e3);
                List list2 = Collections.EMPTY_LIST;
                if (0 != 0) {
                    cursor.close();
                }
                return list2;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    public final List j2(String str, String str2, String str3) {
        cn1.u(str);
        S1();
        Y1();
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(str);
        StringBuilder sb = new StringBuilder("app_id=?");
        if (!TextUtils.isEmpty(str2)) {
            arrayList.add(str2);
            sb.append(" and origin=?");
        }
        if (!TextUtils.isEmpty(str3)) {
            arrayList.add(str3 + "*");
            sb.append(" and name glob ?");
        }
        return k2(sb.toString(), (String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    public final List k2(String str, String[] strArr) {
        S1();
        Y1();
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = a2().query("conditional_properties", new String[]{"app_id", "origin", "name", "value", "active", "trigger_event_name", "trigger_timeout", "timed_out_event", "creation_timestamp", "triggered_event", "triggered_timestamp", "time_to_live", "expired_event"}, str, strArr, null, null, "rowid", "1001");
                if (!cursorQuery.moveToFirst()) {
                    cursorQuery.close();
                    return arrayList;
                }
                while (arrayList.size() < 1000) {
                    String string = cursorQuery.getString(0);
                    String string2 = cursorQuery.getString(1);
                    String string3 = cursorQuery.getString(2);
                    Object objF2 = f2(cursorQuery, 3);
                    boolean z = cursorQuery.getInt(4) != 0;
                    String string4 = cursorQuery.getString(5);
                    long j2 = cursorQuery.getLong(6);
                    pe60 pe60VarV1 = V1();
                    byte[] blob = cursorQuery.getBlob(7);
                    Parcelable.Creator<zzbf> creator = zzbf.CREATOR;
                    zzbf zzbfVar = (zzbf) pe60VarV1.e2(blob, creator);
                    arrayList.add(new zzae(string, string2, new zzon(cursorQuery.getLong(10), objF2, string3, string2), cursorQuery.getLong(8), z, string4, zzbfVar, j2, (zzbf) V1().e2(cursorQuery.getBlob(9), creator), cursorQuery.getLong(11), (zzbf) V1().e2(cursorQuery.getBlob(12), creator)));
                    if (!cursorQuery.moveToNext()) {
                        cursorQuery.close();
                        return arrayList;
                    }
                }
                j().h.a(1000, "Read more than the max allowed conditional properties, ignoring extra");
                cursorQuery.close();
                return arrayList;
            } catch (SQLiteException e) {
                j().h.a(e, "Error querying conditional user property value");
                List list = Collections.EMPTY_LIST;
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return list;
            }
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
    }

    public final d140 l2(long j2, String str, long j3, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        cn1.u(str);
        S1();
        Y1();
        String[] strArr = {str};
        d140 d140Var = new d140();
        Cursor cursor = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseA2 = a2();
                Cursor cursorQuery = sQLiteDatabaseA2.query("apps", new String[]{"day", "daily_events_count", "daily_public_events_count", "daily_conversions_count", "daily_error_events_count", "daily_realtime_events_count", "daily_realtime_dcu_count", "daily_registered_triggers_count"}, "app_id=?", new String[]{str}, null, null, null);
                if (!cursorQuery.moveToFirst()) {
                    j().k.a(qc60.a2(str), "Not updating daily counts, app is not known. appId");
                    cursorQuery.close();
                    return d140Var;
                }
                if (cursorQuery.getLong(0) == j2) {
                    d140Var.b = cursorQuery.getLong(1);
                    d140Var.a = cursorQuery.getLong(2);
                    d140Var.c = cursorQuery.getLong(3);
                    d140Var.d = cursorQuery.getLong(4);
                    d140Var.e = cursorQuery.getLong(5);
                    d140Var.f = cursorQuery.getLong(6);
                    d140Var.g = cursorQuery.getLong(7);
                }
                if (z) {
                    d140Var.b += j3;
                }
                if (z2) {
                    d140Var.a += j3;
                }
                if (z3) {
                    d140Var.c += j3;
                }
                if (z4) {
                    d140Var.d += j3;
                }
                if (z5) {
                    d140Var.e += j3;
                }
                if (z6) {
                    d140Var.f += j3;
                }
                if (z7) {
                    d140Var.g += j3;
                }
                ContentValues contentValues = new ContentValues();
                contentValues.put("day", Long.valueOf(j2));
                contentValues.put("daily_public_events_count", Long.valueOf(d140Var.a));
                contentValues.put("daily_events_count", Long.valueOf(d140Var.b));
                contentValues.put("daily_conversions_count", Long.valueOf(d140Var.c));
                contentValues.put("daily_error_events_count", Long.valueOf(d140Var.d));
                contentValues.put("daily_realtime_events_count", Long.valueOf(d140Var.e));
                contentValues.put("daily_realtime_dcu_count", Long.valueOf(d140Var.f));
                contentValues.put("daily_registered_triggers_count", Long.valueOf(d140Var.g));
                sQLiteDatabaseA2.update("apps", contentValues, "app_id=?", strArr);
                cursorQuery.close();
                return d140Var;
            } catch (SQLiteException e) {
                j().h.c("Error updating daily counts. appId", qc60.a2(str), e);
                if (0 != 0) {
                    cursor.close();
                }
                return d140Var;
            }
        } catch (Throwable th) {
            if (0 == 0) {
                throw th;
            }
            cursor.close();
            throw th;
        }
    }

    public final d140 m2(long j2, String str, boolean z, boolean z2, boolean z3, boolean z4) {
        return l2(j2, str, 1L, false, false, z, false, z2, z3, z4);
    }

    public final void n2(ContentValues contentValues) {
        try {
            SQLiteDatabase sQLiteDatabaseA2 = a2();
            String asString = contentValues.getAsString("app_id");
            if (asString == null) {
                j().j.a(qc60.a2("app_id"), "Value of the primary key is not set.");
            } else if (sQLiteDatabaseA2.update("consent_settings", contentValues, "app_id = ?", new String[]{asString}) == 0 && sQLiteDatabaseA2.insertWithOnConflict("consent_settings", null, contentValues, 5) == -1) {
                j().h.c("Failed to insert/update table (got -1). key", qc60.a2("consent_settings"), qc60.a2("app_id"));
            }
        } catch (SQLiteException e) {
            j().h.d("Error storing into table. key", qc60.a2("consent_settings"), qc60.a2("app_id"), e);
        }
    }

    public final void p2(Long l2) {
        S1();
        Y1();
        uz60.a();
        if (((ln60) this.c).h.e2(null, se40.A0) && F2()) {
            if (I2("SELECT COUNT(1) FROM upload_queue WHERE rowid = " + l2 + " AND retry_count =  2147483647 LIMIT 1", null) > 0) {
                j().k.b("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                a2().execSQL("UPDATE upload_queue SET retry_count = retry_count + 1 WHERE rowid = " + l2 + " AND retry_count < 2147483647");
            } catch (SQLiteException e) {
                j().h.a(e, "Error incrementing retry count. error");
            }
        }
    }

    public final void q2(String str, zzno zznoVar) {
        S1();
        Y1();
        cn1.u(str);
        ((ln60) this.c).o.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = zznoVar.c;
        i460 i460Var = se40.h0;
        if (j2 < jCurrentTimeMillis - ((Long) i460Var.a(null)).longValue() || j2 > ((Long) i460Var.a(null)).longValue() + jCurrentTimeMillis) {
            j().k.d("Storing trigger URI outside of the max retention time span. appId, now, timestamp", qc60.a2(str), Long.valueOf(jCurrentTimeMillis), Long.valueOf(j2));
        }
        j().p.b("Saving trigger URI");
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("trigger_uri", zznoVar.b);
        contentValues.put("source", Integer.valueOf(zznoVar.d));
        contentValues.put("timestamp_millis", Long.valueOf(j2));
        try {
            if (a2().insert("trigger_uris", null, contentValues) == -1) {
                j().h.a(qc60.a2(str), "Failed to insert trigger URI (got -1). appId");
            }
        } catch (SQLiteException e) {
            j().h.c("Error storing trigger URI. appId", qc60.a2(str), e);
        }
    }

    public final void r2(String str, Long l2, long j2, c360 c360Var) {
        S1();
        Y1();
        cn1.x(c360Var);
        cn1.u(str);
        byte[] bArrB = c360Var.b();
        j().p.c("Saving complex main event, appId, data size", ((ln60) this.c).n.c(str), Integer.valueOf(bArrB.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("event_id", l2);
        contentValues.put("children_to_process", Long.valueOf(j2));
        contentValues.put("main_event", bArrB);
        try {
            if (a2().insertWithOnConflict("main_event_params", null, contentValues, 5) == -1) {
                j().h.a(qc60.a2(str), "Failed to insert complex main event (got -1). appId");
            }
        } catch (SQLiteException e) {
            j().h.c("Error storing complex main event. appId", qc60.a2(str), e);
        }
    }

    public final void s2(String str, String str2) {
        cn1.u(str);
        cn1.u(str2);
        S1();
        Y1();
        try {
            a2().delete("conditional_properties", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e) {
            j().h.d("Error deleting conditional property", qc60.a2(str), ((ln60) this.c).n.g(str2), e);
        }
    }

    public final void t2(String str, ta40 ta40Var) {
        cn1.x(ta40Var);
        S1();
        Y1();
        ContentValues contentValues = new ContentValues();
        String str2 = ta40Var.a;
        contentValues.put("app_id", str2);
        contentValues.put("name", ta40Var.b);
        contentValues.put("lifetime_count", Long.valueOf(ta40Var.c));
        contentValues.put("current_bundle_count", Long.valueOf(ta40Var.d));
        contentValues.put("last_fire_timestamp", Long.valueOf(ta40Var.f));
        contentValues.put("last_bundled_timestamp", Long.valueOf(ta40Var.g));
        contentValues.put("last_bundled_day", ta40Var.h);
        contentValues.put("last_sampled_complex_event_id", ta40Var.i);
        contentValues.put("last_sampling_rate", ta40Var.j);
        contentValues.put("current_session_count", Long.valueOf(ta40Var.e));
        Boolean bool = ta40Var.k;
        contentValues.put("last_exempt_from_sampling", (bool == null || !bool.booleanValue()) ? null : 1L);
        try {
            if (a2().insertWithOnConflict(str, null, contentValues, 5) == -1) {
                j().h.a(qc60.a2(str2), "Failed to insert/update event aggregates (got -1). appId");
            }
        } catch (SQLiteException e) {
            j().h.c("Error storing event aggregates. appId", qc60.a2(str2), e);
        }
    }

    public final void u2(String str, i360 i360Var, String str2, Map map, vw60 vw60Var) {
        int iDelete;
        S1();
        Y1();
        cn1.x(i360Var);
        cn1.u(str);
        uz60.a();
        ln60 ln60Var = (ln60) this.c;
        wu30 wu30Var = ln60Var.h;
        vl8 vl8Var = ln60Var.o;
        if (wu30Var.e2(null, se40.A0)) {
            S1();
            Y1();
            if (F2()) {
                ax60 ax60Var = this.d;
                long jA = ax60Var.j.h.a();
                vl8Var.getClass();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (Math.abs(jElapsedRealtime - jA) > ((Long) se40.z.a(null)).longValue()) {
                    ax60Var.j.h.b(jElapsedRealtime);
                    S1();
                    Y1();
                    if (F2() && (iDelete = a2().delete("upload_queue", G2(), new String[0])) > 0) {
                        j().p.a(Integer.valueOf(iDelete), "Deleted stale MeasurementBatch rows from upload_queue. rowsDeleted");
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry : map.entrySet()) {
                arrayList.add(((String) entry.getKey()) + "=" + ((String) entry.getValue()));
            }
            byte[] bArrB = i360Var.b();
            ContentValues contentValues = new ContentValues();
            contentValues.put("app_id", str);
            contentValues.put("measurement_batch", bArrB);
            contentValues.put("upload_uri", str2);
            StringBuilder sb = new StringBuilder();
            int size = arrayList.size();
            if (size > 0) {
                sb.append((CharSequence) arrayList.get(0));
                int i2 = 1;
                while (i2 < size) {
                    sb.append((CharSequence) ServerSentEventKt.END_OF_LINE);
                    Object obj = arrayList.get(i2);
                    i2++;
                    sb.append((CharSequence) obj);
                }
            }
            contentValues.put("upload_headers", sb.toString());
            contentValues.put("upload_type", Integer.valueOf(vw60Var.zza()));
            vl8Var.getClass();
            contentValues.put("creation_timestamp", Long.valueOf(System.currentTimeMillis()));
            contentValues.put("retry_count", (Integer) 0);
            try {
                if (a2().insert("upload_queue", null, contentValues) == -1) {
                    j().h.a(str, "Failed to insert MeasurementBatch (got -1) to upload_queue. appId");
                }
            } catch (SQLiteException e) {
                j().h.c("Error storing MeasurementBatch to upload_queue. appId", str, e);
            }
        }
    }

    public final void v2(String str, zp60 zp60Var) {
        cn1.x(str);
        S1();
        Y1();
        M2(str, W2(str));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("storage_consent_at_bundling", zp60Var.m());
        n2(contentValues);
    }

    public final void w2(List list) {
        S1();
        Y1();
        cn1.x(list);
        if (((ArrayList) list).size() == 0) {
            k530.l("Given Integer is zero");
            return;
        }
        if (F2()) {
            String strB = d6e.B("(", TextUtils.join(",", list), ")");
            if (I2("SELECT COUNT(1) FROM queue WHERE rowid IN " + strB + " AND retry_count =  2147483647 LIMIT 1", null) > 0) {
                j().k.b("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                a2().execSQL("UPDATE queue SET retry_count = IFNULL(retry_count, 0) + 1 WHERE rowid IN " + strB + " AND (retry_count IS NULL OR retry_count < 2147483647)");
            } catch (SQLiteException e) {
                j().h.a(e, "Error incrementing retry count. error");
            }
        }
    }

    public final void x2(k360 k360Var, boolean z) {
        S1();
        Y1();
        cn1.u(k360Var.b2());
        cn1.A(k360Var.r0());
        g3();
        ((ln60) this.c).o.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jH1 = k360Var.H1();
        i460 i460Var = se40.E;
        if (jH1 < jCurrentTimeMillis - ((Long) i460Var.a(null)).longValue() || k360Var.H1() > ((Long) i460Var.a(null)).longValue() + jCurrentTimeMillis) {
            j().k.d("Storing bundle outside of the max uploading time span. appId, now, timestamp", qc60.a2(k360Var.b2()), Long.valueOf(jCurrentTimeMillis), Long.valueOf(k360Var.H1()));
        }
        try {
            byte[] bArrH2 = V1().H2(k360Var.b());
            j().p.a(Integer.valueOf(bArrH2.length), "Saving bundle, size");
            ContentValues contentValues = new ContentValues();
            contentValues.put("app_id", k360Var.b2());
            contentValues.put("bundle_end_timestamp", Long.valueOf(k360Var.H1()));
            contentValues.put("data", bArrH2);
            contentValues.put("has_realtime", Integer.valueOf(z ? 1 : 0));
            if (k360Var.y0()) {
                contentValues.put("retry_count", Integer.valueOf(k360Var.g1()));
            }
            try {
                if (a2().insert("queue", null, contentValues) == -1) {
                    j().h.a(qc60.a2(k360Var.b2()), "Failed to insert bundle (got -1). appId");
                }
            } catch (SQLiteException e) {
                j().h.c("Error storing bundle. appId", qc60.a2(k360Var.b2()), e);
            }
        } catch (IOException e2) {
            j().h.c("Data loss. Failed to serialize bundle. appId", qc60.a2(k360Var.b2()), e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0049  */
    public final void y2(m560 m560Var, boolean z) {
        ln60 ln60Var = m560Var.a;
        S1();
        Y1();
        String strF = m560Var.f();
        cn1.x(strF);
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", strF);
        iw60.a();
        ln60 ln60Var2 = (ln60) this.c;
        wu30 wu30Var = ln60Var2.h;
        wu30 wu30Var2 = ln60Var2.h;
        i460 i460Var = se40.X0;
        boolean zE2 = wu30Var.e2(null, i460Var);
        ax60 ax60Var = this.d;
        if (!zE2) {
            contentValues.put("app_instance_id", m560Var.g());
        } else if (z) {
            contentValues.put("app_instance_id", (String) null);
        } else if (ax60Var.J(strF).i(xp60.ANALYTICS_STORAGE)) {
            contentValues.put("app_instance_id", m560Var.g());
        }
        contentValues.put("gmp_app_id", m560Var.j());
        iw60.a();
        if (!wu30Var2.e2(null, i460Var) || ax60Var.J(strF).i(xp60.AD_STORAGE)) {
            dn60 dn60Var = ln60Var.k;
            ln60.e(dn60Var);
            dn60Var.S1();
            contentValues.put("resettable_device_id_hash", m560Var.e);
        }
        dn60 dn60Var2 = ln60Var.k;
        ln60.e(dn60Var2);
        dn60Var2.S1();
        contentValues.put("last_bundle_index", Long.valueOf(m560Var.g));
        dn60 dn60Var3 = ln60Var.k;
        ln60.e(dn60Var3);
        dn60Var3.S1();
        contentValues.put("last_bundle_start_timestamp", Long.valueOf(m560Var.h));
        dn60 dn60Var4 = ln60Var.k;
        ln60.e(dn60Var4);
        dn60Var4.S1();
        contentValues.put("last_bundle_end_timestamp", Long.valueOf(m560Var.i));
        contentValues.put("app_version", m560Var.h());
        dn60 dn60Var5 = ln60Var.k;
        ln60.e(dn60Var5);
        dn60Var5.S1();
        contentValues.put("app_store", m560Var.l);
        dn60 dn60Var6 = ln60Var.k;
        ln60.e(dn60Var6);
        dn60Var6.S1();
        contentValues.put("gmp_version", Long.valueOf(m560Var.m));
        dn60 dn60Var7 = ln60Var.k;
        ln60.e(dn60Var7);
        dn60Var7.S1();
        contentValues.put("dev_cert_hash", Long.valueOf(m560Var.n));
        dn60 dn60Var8 = ln60Var.k;
        ln60.e(dn60Var8);
        dn60Var8.S1();
        contentValues.put("measurement_enabled", Boolean.valueOf(m560Var.o));
        dn60 dn60Var9 = ln60Var.k;
        dn60 dn60Var10 = ln60Var.k;
        ln60.e(dn60Var9);
        dn60Var9.S1();
        contentValues.put("day", Long.valueOf(m560Var.J));
        ln60.e(dn60Var10);
        dn60Var10.S1();
        contentValues.put("daily_public_events_count", Long.valueOf(m560Var.K));
        ln60.e(dn60Var10);
        dn60Var10.S1();
        contentValues.put("daily_events_count", Long.valueOf(m560Var.L));
        ln60.e(dn60Var10);
        dn60Var10.S1();
        contentValues.put("daily_conversions_count", Long.valueOf(m560Var.M));
        dn60 dn60Var11 = ln60Var.k;
        ln60.e(dn60Var11);
        dn60Var11.S1();
        contentValues.put("config_fetched_time", Long.valueOf(m560Var.R));
        dn60 dn60Var12 = ln60Var.k;
        ln60.e(dn60Var12);
        dn60Var12.S1();
        contentValues.put("failed_config_fetch_time", Long.valueOf(m560Var.S));
        contentValues.put("app_version_int", Long.valueOf(m560Var.y()));
        contentValues.put("firebase_instance_id", m560Var.i());
        ln60.e(dn60Var10);
        dn60Var10.S1();
        contentValues.put("daily_error_events_count", Long.valueOf(m560Var.N));
        ln60.e(dn60Var10);
        dn60Var10.S1();
        contentValues.put("daily_realtime_events_count", Long.valueOf(m560Var.O));
        ln60.e(dn60Var10);
        dn60Var10.S1();
        contentValues.put("health_monitor_sample", m560Var.P);
        dn60 dn60Var13 = ln60Var.k;
        ln60.e(dn60Var13);
        dn60Var13.S1();
        contentValues.put("android_id", (Long) 0L);
        dn60 dn60Var14 = ln60Var.k;
        ln60.e(dn60Var14);
        dn60Var14.S1();
        contentValues.put("adid_reporting_enabled", Boolean.valueOf(m560Var.p));
        contentValues.put("admob_app_id", m560Var.d());
        contentValues.put("dynamite_version", Long.valueOf(m560Var.N()));
        iw60.a();
        if (!wu30Var2.e2(null, i460Var) || ax60Var.J(strF).i(xp60.ANALYTICS_STORAGE)) {
            dn60 dn60Var15 = ln60Var.k;
            ln60.e(dn60Var15);
            dn60Var15.S1();
            contentValues.put("session_stitching_token", m560Var.u);
        }
        contentValues.put("sgtm_upload_enabled", Boolean.valueOf(m560Var.o()));
        dn60 dn60Var16 = ln60Var.k;
        ln60.e(dn60Var16);
        dn60Var16.S1();
        contentValues.put("target_os_version", Long.valueOf(m560Var.w));
        dn60 dn60Var17 = ln60Var.k;
        ln60.e(dn60Var17);
        dn60Var17.S1();
        contentValues.put("session_stitching_token_hash", Long.valueOf(m560Var.x));
        pz60.a();
        if (wu30Var2.e2(strF, se40.G0)) {
            dn60 dn60Var18 = ln60Var.k;
            ln60.e(dn60Var18);
            dn60Var18.S1();
            contentValues.put("ad_services_version", Integer.valueOf(m560Var.y));
            dn60 dn60Var19 = ln60Var.k;
            ln60.e(dn60Var19);
            dn60Var19.S1();
            contentValues.put("attribution_eligibility_status", Long.valueOf(m560Var.C));
        }
        dn60 dn60Var20 = ln60Var.k;
        ln60.e(dn60Var20);
        dn60Var20.S1();
        contentValues.put("unmatched_first_open_without_ad_id", Boolean.valueOf(m560Var.z));
        contentValues.put("npa_metadata_value", m560Var.U());
        uz60.a();
        if (wu30Var2.e2(strF, se40.w0)) {
            Q1();
            if (qy60.Z2(strF)) {
                dn60 dn60Var21 = ln60Var.k;
                ln60.e(dn60Var21);
                dn60Var21.S1();
                contentValues.put("bundle_delivery_index", Long.valueOf(m560Var.G));
            }
        }
        uz60.a();
        if (wu30Var2.e2(strF, se40.x0)) {
            contentValues.put("sgtm_preview_key", m560Var.l());
        }
        ln60.e(dn60Var10);
        dn60Var10.S1();
        contentValues.put("dma_consent_state", Integer.valueOf(m560Var.E));
        ln60.e(dn60Var10);
        dn60Var10.S1();
        contentValues.put("daily_realtime_dcu_count", Integer.valueOf(m560Var.F));
        contentValues.put("serialized_npa_metadata", m560Var.k());
        dn60 dn60Var22 = ln60Var.k;
        ln60.e(dn60Var22);
        dn60Var22.S1();
        ArrayList arrayList = m560Var.t;
        if (arrayList != null) {
            if (arrayList.isEmpty()) {
                j().k.a(strF, "Safelisted events should not be an empty list. appId");
            } else {
                contentValues.put("safelisted_events", TextUtils.join(",", arrayList));
            }
        }
        ex60.c.get();
        if (wu30Var2.e2(null, se40.t0) && !contentValues.containsKey("safelisted_events")) {
            contentValues.put("safelisted_events", (String) null);
        }
        if (wu30Var2.e2(null, se40.V0)) {
            dn60 dn60Var23 = ln60Var.k;
            ln60.e(dn60Var23);
            dn60Var23.S1();
            contentValues.put("unmatched_pfo", m560Var.A);
            dn60 dn60Var24 = ln60Var.k;
            ln60.e(dn60Var24);
            dn60Var24.S1();
            contentValues.put("unmatched_uwa", m560Var.B);
        }
        ry60.a();
        if (wu30Var2.e2(strF, se40.T0)) {
            dn60 dn60Var25 = ln60Var.k;
            ln60.e(dn60Var25);
            dn60Var25.S1();
            contentValues.put("ad_campaign_info", m560Var.I);
        }
        try {
            SQLiteDatabase sQLiteDatabaseA2 = a2();
            if (sQLiteDatabaseA2.update("apps", contentValues, "app_id = ?", new String[]{strF}) == 0 && sQLiteDatabaseA2.insertWithOnConflict("apps", null, contentValues, 5) == -1) {
                j().h.a(qc60.a2(strF), "Failed to insert/update app (got -1). appId");
            }
        } catch (SQLiteException e) {
            j().h.c("Error storing app. appId", qc60.a2(strF), e);
        }
    }

    public final boolean z2(zzae zzaeVar) {
        S1();
        Y1();
        String str = zzaeVar.b;
        cn1.x(str);
        if (S2(str, zzaeVar.d.c) == null && I2("SELECT COUNT(1) FROM conditional_properties WHERE app_id=?", new String[]{str}) >= 1000) {
            return false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("origin", zzaeVar.c);
        contentValues.put("name", zzaeVar.d.c);
        Object objB = zzaeVar.d.b();
        cn1.x(objB);
        o2(contentValues, objB);
        contentValues.put("active", Boolean.valueOf(zzaeVar.f));
        contentValues.put("trigger_event_name", zzaeVar.g);
        contentValues.put("trigger_timeout", Long.valueOf(zzaeVar.i));
        Q1();
        contentValues.put("timed_out_event", qy60.L2(zzaeVar.h));
        contentValues.put("creation_timestamp", Long.valueOf(zzaeVar.e));
        Q1();
        contentValues.put("triggered_event", qy60.L2(zzaeVar.j));
        contentValues.put("triggered_timestamp", Long.valueOf(zzaeVar.d.d));
        contentValues.put("time_to_live", Long.valueOf(zzaeVar.k));
        Q1();
        contentValues.put("expired_event", qy60.L2(zzaeVar.l));
        try {
            if (a2().insertWithOnConflict("conditional_properties", null, contentValues, 5) != -1) {
                return true;
            }
            j().h.a(qc60.a2(str), "Failed to insert/update conditional user property (got -1)");
            return true;
        } catch (SQLiteException e) {
            j().h.c("Error storing conditional user property", qc60.a2(str), e);
            return true;
        }
    }
}
