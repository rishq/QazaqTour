package defpackage;

import android.os.Bundle;
import com.google.android.gms.measurement.internal.zzbe;
import com.google.android.gms.measurement.internal.zzbf;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class o960 {
    public static final AtomicReference b = new AtomicReference();
    public static final AtomicReference c = new AtomicReference();
    public static final AtomicReference d = new AtomicReference();
    public final yg20 a;

    public o960(yg20 yg20Var) {
        this.a = yg20Var;
    }

    public static String d(String str, String[] strArr, String[] strArr2, AtomicReference atomicReference) {
        String str2;
        cn1.x(atomicReference);
        cn1.p(strArr.length == strArr2.length);
        for (int i = 0; i < strArr.length; i++) {
            if (Objects.equals(str, strArr[i])) {
                synchronized (atomicReference) {
                    try {
                        String[] strArr3 = (String[]) atomicReference.get();
                        if (strArr3 == null) {
                            strArr3 = new String[strArr2.length];
                            atomicReference.set(strArr3);
                        }
                        if (strArr3[i] == null) {
                            strArr3[i] = strArr2[i] + "(" + strArr[i] + ")";
                        }
                        str2 = strArr3[i];
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return str2;
            }
        }
        return str;
    }

    public final String a(Bundle bundle) {
        String strE;
        if (bundle == null) {
            return null;
        }
        if (!this.a.k()) {
            return bundle.toString();
        }
        StringBuilder sbN = coi.n("Bundle[{");
        for (String str : bundle.keySet()) {
            if (sbN.length() != 8) {
                sbN.append(", ");
            }
            sbN.append(f(str));
            sbN.append("=");
            Object obj = bundle.get(str);
            if (obj instanceof Bundle) {
                strE = e(new Object[]{obj});
            } else if (obj instanceof Object[]) {
                strE = e((Object[]) obj);
            } else {
                strE = obj instanceof ArrayList ? e(((ArrayList) obj).toArray()) : String.valueOf(obj);
            }
            sbN.append(strE);
        }
        sbN.append("}]");
        return sbN.toString();
    }

    public final String b(zzbf zzbfVar) {
        String string;
        yg20 yg20Var = this.a;
        if (!yg20Var.k()) {
            return zzbfVar.toString();
        }
        StringBuilder sb = new StringBuilder("origin=");
        sb.append(zzbfVar.d);
        sb.append(",name=");
        sb.append(c(zzbfVar.b));
        sb.append(",params=");
        zzbe zzbeVar = zzbfVar.c;
        if (zzbeVar == null) {
            string = null;
        } else {
            string = !yg20Var.k() ? zzbeVar.b.toString() : a(zzbeVar.e0());
        }
        sb.append(string);
        return sb.toString();
    }

    public final String c(String str) {
        if (str == null) {
            return null;
        }
        return !this.a.k() ? str : d(str, si3.m, si3.k, b);
    }

    public final String e(Object[] objArr) {
        if (objArr == null) {
            return "[]";
        }
        StringBuilder sbN = coi.n("[");
        for (Object obj : objArr) {
            String strA = obj instanceof Bundle ? a((Bundle) obj) : String.valueOf(obj);
            if (strA != null) {
                if (sbN.length() != 1) {
                    sbN.append(", ");
                }
                sbN.append(strA);
            }
        }
        sbN.append("]");
        return sbN.toString();
    }

    public final String f(String str) {
        if (str == null) {
            return null;
        }
        return !this.a.k() ? str : d(str, nw4.q, nw4.p, c);
    }

    public final String g(String str) {
        if (str == null) {
            return null;
        }
        if (this.a.k()) {
            return str.startsWith("_exp_") ? d6e.B("experiment_id(", str, ")") : d(str, u84.s, u84.r, d);
        }
        return str;
    }
}
