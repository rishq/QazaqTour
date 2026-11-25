package defpackage;

import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class qc60 extends vp60 {
    public char e;
    public long f;
    public String g;
    public final vd60 h;
    public final vd60 i;
    public final vd60 j;
    public final vd60 k;
    public final vd60 l;
    public final vd60 m;
    public final vd60 n;
    public final vd60 o;
    public final vd60 p;

    public qc60(ln60 ln60Var) {
        super(ln60Var);
        this.e = (char) 0;
        this.f = -1L;
        this.h = new vd60(this, 6, false, false);
        this.i = new vd60(this, 6, true, false);
        this.j = new vd60(this, 6, false, true);
        this.k = new vd60(this, 5, false, false);
        this.l = new vd60(this, 5, true, false);
        this.m = new vd60(this, 5, false, true);
        this.n = new vd60(this, 4, false, false);
        this.o = new vd60(this, 3, false, false);
        this.p = new vd60(this, 2, false, false);
    }

    public static String Y1(Object obj, boolean z) {
        String className;
        if (obj == null) {
            return "";
        }
        if (obj instanceof Integer) {
            obj = Long.valueOf(((Integer) obj).intValue());
        }
        if (obj instanceof Long) {
            if (!z) {
                return String.valueOf(obj);
            }
            Long l = (Long) obj;
            if (Math.abs(l.longValue()) < 100) {
                return String.valueOf(obj);
            }
            String str = String.valueOf(obj).charAt(0) == '-' ? "-" : "";
            String strValueOf = String.valueOf(Math.abs(l.longValue()));
            long jRound = Math.round(Math.pow(10.0d, strValueOf.length() - 1));
            long jRound2 = Math.round(Math.pow(10.0d, strValueOf.length()) - 1.0d);
            StringBuilder sbS = rr4.s(jRound, str, "...", str);
            sbS.append(jRound2);
            return sbS.toString();
        }
        if (obj instanceof Boolean) {
            return String.valueOf(obj);
        }
        if (!(obj instanceof Throwable)) {
            if (obj instanceof cd60) {
                return ((cd60) obj).a;
            }
            return z ? "-" : String.valueOf(obj);
        }
        Throwable th = (Throwable) obj;
        StringBuilder sb = new StringBuilder(z ? th.getClass().getName() : th.toString());
        String strD2 = d2(ln60.class.getCanonicalName());
        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
            if (!stackTraceElement.isNativeMethod() && (className = stackTraceElement.getClassName()) != null && d2(className).equals(strD2)) {
                sb.append(": ");
                sb.append(stackTraceElement);
                break;
            }
        }
        return sb.toString();
    }

    public static String Z1(boolean z, String str, Object obj, Object obj2, Object obj3) {
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String strY1 = Y1(obj, z);
        String strY2 = Y1(obj2, z);
        String strY3 = Y1(obj3, z);
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
            str2 = ": ";
        }
        String str3 = ", ";
        if (!TextUtils.isEmpty(strY1)) {
            sb.append(str2);
            sb.append(strY1);
            str2 = ", ";
        }
        if (TextUtils.isEmpty(strY2)) {
            str3 = str2;
        } else {
            sb.append(str2);
            sb.append(strY2);
        }
        if (!TextUtils.isEmpty(strY3)) {
            sb.append(str3);
            sb.append(strY3);
        }
        return sb.toString();
    }

    public static cd60 a2(String str) {
        if (str == null) {
            return null;
        }
        return new cd60(str);
    }

    public static String d2(String str) {
        if (!TextUtils.isEmpty(str)) {
            int iLastIndexOf = str.lastIndexOf(46);
            if (iLastIndexOf != -1) {
                return str.substring(0, iLastIndexOf);
            }
            ey60.c.get();
            if (!((Boolean) se40.F0.a(null)).booleanValue()) {
                return str;
            }
        }
        return "";
    }

    public final void b2(int i, boolean z, boolean z2, String str, Object obj, Object obj2, Object obj3) {
        if (!z && c2(i)) {
            Log.println(i, e2(), Z1(false, str, obj, obj2, obj3));
        }
        if (z2 || i < 5) {
            return;
        }
        cn1.x(str);
        dn60 dn60Var = ((ln60) this.c).k;
        if (dn60Var == null) {
            Log.println(6, e2(), "Scheduler not set. Not logging error/warn");
            return;
        }
        if (!dn60Var.d) {
            Log.println(6, e2(), "Scheduler not initialized. Not logging error/warn");
            return;
        }
        if (i < 0) {
            i = 0;
        }
        if (i >= 9) {
            i = 8;
        }
        dn60Var.d2(new ec60(this, i, str, obj, obj2, obj3));
    }

    public final boolean c2(int i) {
        return Log.isLoggable(e2(), i);
    }

    public final String e2() {
        String str;
        synchronized (this) {
            try {
                str = this.g;
                if (str == null) {
                    str = ((ln60) this.c).e;
                    if (str == null) {
                        str = "FA";
                    }
                    this.g = str;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }
}
