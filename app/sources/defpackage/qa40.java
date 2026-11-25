package defpackage;

import android.content.SharedPreferences;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class qa40 {
    public final byte a;
    public final String b;
    public final Object c;
    public final Object d;
    public final /* synthetic */ byte e;

    /* JADX WARN: Multi-variable type inference failed */
    public qa40(int i, String str, Object obj, Object obj2) {
        this.a = i;
        this.b = str;
        this.c = obj;
        this.d = obj2;
        qb40.d.a.a.add(this);
    }

    public static qa40 c(int i, int i2, String str) {
        return new qa40(1, str, Integer.valueOf(i), Integer.valueOf(i2), (byte) 1);
    }

    public static qa40 d(long j, long j2, String str) {
        return new qa40(1, str, Long.valueOf(j), Long.valueOf(j2), (byte) 2);
    }

    public static void e() {
        Object obj = null;
        qb40.d.a.b.add(new qa40(1, "gads:sdk_core_constants:experiment_id", obj, obj, (byte) 4));
    }

    public final Object a(JSONObject jSONObject) {
        byte b = this.e;
        String str = this.b;
        switch (b) {
            case 0:
                return Boolean.valueOf(jSONObject.optBoolean(str, ((Boolean) f()).booleanValue()));
            case 1:
                return Integer.valueOf(jSONObject.optInt(str, ((Integer) f()).intValue()));
            case 2:
                return Long.valueOf(jSONObject.optLong(str, ((Long) f()).longValue()));
            case 3:
                return Float.valueOf((float) jSONObject.optDouble(str, ((Float) f()).floatValue()));
            default:
                return jSONObject.optString(str, (String) f());
        }
    }

    public final Object b(SharedPreferences sharedPreferences) {
        byte b = this.e;
        String str = this.b;
        switch (b) {
            case 0:
                return Boolean.valueOf(sharedPreferences.getBoolean(str, ((Boolean) f()).booleanValue()));
            case 1:
                return Integer.valueOf(sharedPreferences.getInt(str, ((Integer) f()).intValue()));
            case 2:
                return Long.valueOf(sharedPreferences.getLong(str, ((Long) f()).longValue()));
            case 3:
                return Float.valueOf(sharedPreferences.getFloat(str, ((Float) f()).floatValue()));
            default:
                return sharedPreferences.getString(str, (String) f());
        }
    }

    public final Object f() {
        return qb40.d.c.i ? this.d : this.c;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qa40(int i, String str, Object obj, Object obj2, byte b) {
        this(i, str, obj, obj2);
        this.e = b;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public qa40(String str, String str2, String str3) {
        this(1, str, str2, str3);
        this.e = (byte) 4;
    }
}
