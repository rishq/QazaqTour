package defpackage;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class lr40 {
    public final boolean a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final boolean i;
    public final boolean j;
    public final boolean k;
    public final boolean l;
    public final long m;
    public final long n;

    public lr40(String str) {
        long jLongValue;
        long jLongValue2;
        JSONObject jSONObject = null;
        if (str != null) {
            try {
                jSONObject = new JSONObject(str);
            } catch (JSONException unused) {
            }
        }
        this.a = a(jSONObject, "aggressive_media_codec_release", xa40.M);
        this.b = b(jSONObject, "byte_buffer_precache_limit", xa40.i);
        this.c = b(jSONObject, "exo_cache_buffer_size", xa40.s);
        this.d = b(jSONObject, "exo_connect_timeout_millis", xa40.e);
        qa40 qa40Var = xa40.d;
        if (jSONObject != null) {
            try {
                jSONObject.getString("exo_player_version");
            } catch (JSONException unused2) {
            }
        }
        this.e = b(jSONObject, "exo_read_timeout_millis", xa40.f);
        this.f = b(jSONObject, "load_check_interval_bytes", xa40.g);
        this.g = b(jSONObject, "player_precache_limit", xa40.h);
        this.h = b(jSONObject, "socket_receive_buffer_size", xa40.j);
        this.i = a(jSONObject, "use_cache_data_source", xa40.h4);
        b(jSONObject, "min_retry_count", xa40.k);
        this.j = a(jSONObject, "treat_load_exception_as_non_fatal", xa40.m);
        this.k = a(jSONObject, "enable_multiple_video_playback", xa40.Q1);
        this.l = a(jSONObject, "use_range_http_data_source", xa40.S1);
        qa40 qa40Var2 = xa40.T1;
        if (jSONObject != null) {
            try {
                jLongValue = jSONObject.getLong("range_http_data_source_high_water_mark");
            } catch (JSONException unused3) {
                jLongValue = ((Long) qb40.d.c.a(qa40Var2)).longValue();
            }
        } else {
            jLongValue = ((Long) qb40.d.c.a(qa40Var2)).longValue();
        }
        this.m = jLongValue;
        qa40 qa40Var3 = xa40.U1;
        if (jSONObject != null) {
            try {
                jLongValue2 = jSONObject.getLong("range_http_data_source_low_water_mark");
            } catch (JSONException unused4) {
                jLongValue2 = ((Long) qb40.d.c.a(qa40Var3)).longValue();
            }
        } else {
            jLongValue2 = ((Long) qb40.d.c.a(qa40Var3)).longValue();
        }
        this.n = jLongValue2;
    }

    public static final boolean a(JSONObject jSONObject, String str, qa40 qa40Var) {
        boolean zBooleanValue = ((Boolean) qb40.d.c.a(qa40Var)).booleanValue();
        if (jSONObject != null) {
            try {
                return jSONObject.getBoolean(str);
            } catch (JSONException unused) {
            }
        }
        return zBooleanValue;
    }

    public static final int b(JSONObject jSONObject, String str, qa40 qa40Var) {
        if (jSONObject != null) {
            try {
                return jSONObject.getInt(str);
            } catch (JSONException unused) {
            }
        }
        return ((Integer) qb40.d.c.a(qa40Var)).intValue();
    }
}
