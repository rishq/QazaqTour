package defpackage;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.internal.ads.zzaud;
import io.netty.handler.codec.http.HttpConstants;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class if40 {
    public static final ze40 a = new ze40(1);
    public static final ze40 b = new ze40(2);
    public static final ze40 c = new ze40(4);
    public static final ze40 d = new ze40(18);
    public static final ze40 e = new ze40(19);
    public static final ze40 f = new ze40(5);
    public static final ze40 g = new ze40(20);
    public static final ze40 h = new ze40(21);
    public static final ze40 i = new ze40(3);
    public static final ze40 j = new ze40(22);
    public static final ze40 k = new ze40(23);
    public static final yr40 l = new yr40();
    public static final ze40 m = new ze40(26);
    public static final ze40 n = new ze40(0);
    public static final mf40 o = new mf40();
    public static final ze40 p = new ze40(24);
    public static final ze40 q = new ze40(25);
    public static final ze40 r = new ze40(6);
    public static final ze40 s = new ze40(7);
    public static final ze40 t = new ze40(8);
    public static final ze40 u = new ze40(9);
    public static final ze40 v = new ze40(10);
    public static final ze40 w = new ze40(11);
    public static final ze40 x = new ze40(12);
    public static final ze40 y = new ze40(HttpConstants.CR);
    public static final ze40 z = new ze40(14);
    public static final ze40 A = new ze40(15);
    public static final ze40 B = new ze40(16);
    public static final ze40 C = new ze40(17);

    public static lpi a(gt40 gt40Var, String str) {
        String strA;
        String strReplace;
        Uri uriA = Uri.parse(str);
        try {
            x340 x340VarU = gt40Var.U();
            eq50 eq50VarQ0 = gt40Var.Q0();
            if (!((Boolean) qb40.d.c.a(xa40.Eb)).booleanValue() || eq50VarQ0 == null) {
                if (x340VarU != null && x340VarU.c(uriA)) {
                    uriA = x340VarU.a(uriA, gt40Var.getContext(), gt40Var.K(), gt40Var.e());
                }
            } else if (x340VarU != null && x340VarU.c(uriA)) {
                uriA = eq50VarQ0.a(uriA, gt40Var.getContext(), gt40Var.K(), gt40Var.e());
            }
        } catch (zzaud unused) {
            zvz.W("Unable to append parameter to URL: ".concat(str));
        }
        HashMap map = new HashMap();
        if (gt40Var.V() != null) {
            map = gt40Var.V().w0;
        }
        Context context = gt40Var.getContext();
        qo40 qo40Var = g470.A.w;
        if (qo40Var.h(context) && (strA = qo40Var.a(context)) != null) {
            qa40 qa40Var = xa40.j0;
            wa40 wa40Var = qb40.d.c;
            String str2 = (String) wa40Var.a(qa40Var);
            String string = uriA.toString();
            if (((Boolean) wa40Var.a(xa40.i0)).booleanValue() && string.contains(str2)) {
                qo40Var.e(context, strA, (Map) map.get("_ac"));
                strReplace = ro40.e(context, string).replace(str2, strA);
            } else if (!TextUtils.isEmpty(uriA.getQueryParameter("fbs_aeid")) || ((Boolean) wa40Var.a(xa40.h0)).booleanValue()) {
                strReplace = string;
            } else {
                String string2 = ro40.a(ro40.e(context, string), "fbs_aeid", strA).toString();
                qo40Var.e(context, strA, (Map) map.get("_ac"));
                strReplace = string2;
            }
        } else {
            strReplace = uriA.toString();
        }
        long jLongValue = ((Long) bc40.e.e()).longValue();
        if (jLongValue <= 0 || jLongValue > 250505301) {
            return ha50.e(strReplace);
        }
        a660 a660VarR = a660.r(gt40Var.h0());
        ew30 ew30Var = new ew30((byte) 4);
        pp40 pp40Var = qp40.g;
        return ha50.b(ha50.g(ha50.b(a660VarR, Throwable.class, ew30Var, pp40Var), new af40(strReplace, (byte) 0), pp40Var), Throwable.class, new af40(strReplace, (byte) 1), pp40Var);
    }

    public static void b(Map map, o450 o450Var) {
        if (((Boolean) qb40.d.c.a(xa40.ra)).booleanValue() && map.containsKey("sc") && ((String) map.get("sc")).equals("1") && o450Var != null) {
            o450Var.p0();
        }
    }
}
