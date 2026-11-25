package defpackage;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import ch.qos.logback.classic.Level;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ro40 {
    public static Uri a(String str, String str2, String str3) {
        int iIndexOf = str.indexOf("&adurl");
        if (iIndexOf == -1) {
            iIndexOf = str.indexOf("?adurl");
        }
        if (iIndexOf == -1) {
            return Uri.parse(str).buildUpon().appendQueryParameter(str2, str3).build();
        }
        int i = iIndexOf + 1;
        StringBuilder sb = new StringBuilder(str.substring(0, i));
        rr4.B(sb, str2, "=", str3, "&");
        sb.append(str.substring(i));
        return Uri.parse(sb.toString());
    }

    public static int b(int i) {
        if (i == 20) {
            return 63750;
        }
        if (i == 30) {
            return 2250000;
        }
        switch (i) {
            case 5:
                return 80000;
            case 6:
                return 768000;
            case 7:
                return 192000;
            case 8:
                return 2250000;
            case 9:
                return Level.ERROR_INT;
            case 10:
                return 100000;
            case 11:
                return 16000;
            case 12:
                return 7000;
            default:
                switch (i) {
                    case 14:
                        return 3062500;
                    case 15:
                        return 8000;
                    case 16:
                        return 256000;
                    case 17:
                        return 336000;
                    case 18:
                        return 768000;
                    default:
                        qfu.e();
                        return 0;
                }
        }
    }

    public static void c(int i, Object[] objArr) {
        for (int i2 = 0; i2 < i; i2++) {
            if (objArr[i2] == null) {
                k530.j(fbu.f(i2, "at index "));
                return;
            }
        }
    }

    public static String d(String str, Context context, boolean z, HashMap map) {
        String strA;
        qa40 qa40Var = xa40.q0;
        qb40 qb40Var = qb40.d;
        wa40 wa40Var = qb40Var.c;
        wa40 wa40Var2 = qb40Var.c;
        if (((Boolean) wa40Var.a(qa40Var)).booleanValue() && !z) {
            return str;
        }
        g470 g470Var = g470.A;
        qo40 qo40Var = g470Var.w;
        m170 m170Var = g470Var.c;
        qo40 qo40Var2 = g470Var.w;
        if (!qo40Var.h(context) || TextUtils.isEmpty(str) || (strA = qo40Var2.a(context)) == null) {
            return str;
        }
        String str2 = (String) wa40Var2.a(xa40.j0);
        if (((Boolean) wa40Var2.a(xa40.i0)).booleanValue() && str.contains(str2)) {
            if (m170.v(str, m170Var.a, (String) qb40Var.c.a(xa40.f0))) {
                qo40Var2.e(context, strA, (Map) map.get("_ac"));
                return e(context, str).replace(str2, strA);
            }
            if (!m170.v(str, m170Var.b, (String) qb40Var.c.a(xa40.g0))) {
                return str;
            }
            qo40Var2.f(context, strA, (Map) map.get("_ai"));
            return e(context, str).replace(str2, strA);
        }
        if (str.contains("fbs_aeid") || ((Boolean) wa40Var2.a(xa40.h0)).booleanValue()) {
            return str;
        }
        if (m170.v(str, m170Var.a, (String) qb40Var.c.a(xa40.f0))) {
            qo40Var2.e(context, strA, (Map) map.get("_ac"));
            return a(e(context, str), "fbs_aeid", strA).toString();
        }
        if (!m170.v(str, m170Var.b, (String) qb40Var.c.a(xa40.g0))) {
            return str;
        }
        qo40Var2.f(context, strA, (Map) map.get("_ai"));
        return a(e(context, str), "fbs_aeid", strA).toString();
    }

    public static String e(Context context, String str) {
        g470 g470Var = g470.A;
        String strC = g470Var.w.c(context);
        String strB = g470Var.w.b(context);
        if (!str.contains("gmp_app_id") && !TextUtils.isEmpty(strC)) {
            str = a(str, "gmp_app_id", strC).toString();
        }
        return (str.contains("fbs_aiid") || TextUtils.isEmpty(strB)) ? str : a(str, "fbs_aiid", strB).toString();
    }
}
