package defpackage;

import android.location.LocationRequest;
import android.os.Build;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class yaj {
    public final int a;
    public final long b;
    public final long c;
    public final float d;

    public yaj(long j, int i, long j2, float f) {
        this.b = j;
        this.a = i;
        this.c = j2;
        this.d = f;
    }

    public final long a() {
        return this.b;
    }

    public final float b() {
        return this.d;
    }

    public final LocationRequest c() {
        return t41.v(this);
    }

    public final LocationRequest d(String str) {
        long j = this.b;
        if (Build.VERSION.SDK_INT >= 31) {
            return t41.v(this);
        }
        Class cls = Integer.TYPE;
        Object obj = null;
        try {
            Class<?> cls2 = waj.a;
            if (cls2 == null) {
                cls2 = Class.forName("android.location.LocationRequest");
                waj.a = cls2;
            }
            Method method = waj.b;
            Class cls3 = Long.TYPE;
            if (method == null) {
                Method declaredMethod = cls2.getDeclaredMethod("createFromDeprecatedProvider", String.class, cls3, Float.TYPE, Boolean.TYPE);
                waj.b = declaredMethod;
                declaredMethod.setAccessible(true);
            }
            Object objInvoke = waj.b.invoke(null, str, Long.valueOf(j), Float.valueOf(this.d), Boolean.FALSE);
            if (objInvoke != null) {
                if (waj.c == null) {
                    Method declaredMethod2 = waj.a.getDeclaredMethod("setQuality", cls);
                    waj.c = declaredMethod2;
                    declaredMethod2.setAccessible(true);
                }
                waj.c.invoke(objInvoke, Integer.valueOf(this.a));
                if (waj.d == null) {
                    Method declaredMethod3 = waj.a.getDeclaredMethod("setFastestInterval", cls3);
                    waj.d = declaredMethod3;
                    declaredMethod3.setAccessible(true);
                }
                Method method2 = waj.d;
                long j2 = this.c;
                if (j2 != -1) {
                    j = j2;
                }
                method2.invoke(objInvoke, Long.valueOf(j));
                obj = objInvoke;
            }
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
        }
        return (LocationRequest) obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yaj)) {
            return false;
        }
        yaj yajVar = (yaj) obj;
        return this.a == yajVar.a && this.b == yajVar.b && this.c == yajVar.c && Float.compare(yajVar.d, this.d) == 0;
    }

    public final int hashCode() {
        int i = this.a * 31;
        long j = this.b;
        int i2 = (i + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.c;
        return i2 + ((int) (j2 ^ (j2 >>> 32)));
    }

    public final String toString() {
        StringBuilder sbN = coi.n("Request[");
        long j = this.b;
        if (j != Long.MAX_VALUE) {
            sbN.append("@");
            p9q.B(j, sbN);
            int i = this.a;
            if (i == 100) {
                sbN.append(" HIGH_ACCURACY");
            } else if (i == 102) {
                sbN.append(" BALANCED");
            } else if (i == 104) {
                sbN.append(" LOW_POWER");
            }
        } else {
            sbN.append("PASSIVE");
        }
        long j2 = this.c;
        if (j2 != -1 && j2 < j) {
            sbN.append(", minUpdateInterval=");
            p9q.B(j2, sbN);
        }
        float f = this.d;
        if (f > 0.0d) {
            sbN.append(", minUpdateDistance=");
            sbN.append(f);
        }
        if (0 > j) {
            sbN.append(", maxUpdateDelay=");
            p9q.B(0L, sbN);
        }
        sbN.append(']');
        return sbN.toString();
    }
}
