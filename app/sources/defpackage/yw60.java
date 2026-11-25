package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class yw60 extends sw60 {
    public static String Y1(m560 m560Var) {
        Uri.Builder builder = new Uri.Builder();
        String strJ = m560Var.j();
        if (TextUtils.isEmpty(strJ)) {
            strJ = m560Var.d();
        }
        builder.scheme((String) se40.f.a(null)).encodedAuthority((String) se40.g.a(null)).path("config/app/" + strJ).appendQueryParameter("platform", "android").appendQueryParameter("gmp_version", "106000").appendQueryParameter("runtime_version", "0");
        return builder.build().toString();
    }

    public final cx60 Z1(String str) {
        m560 m560VarR2;
        uz60.a();
        ln60 ln60Var = (ln60) this.c;
        cx60 cx60Var = null;
        if (ln60Var.h.e2(null, se40.w0)) {
            Q1();
            if (qy60.Z2(str)) {
                j().p.b("sgtm feature flag enabled.");
                m560 m560VarR3 = W1().R2(str);
                if (m560VarR3 == null) {
                    return new cx60(a2(str), vw60.GOOGLE_ANALYTICS);
                }
                String strG = m560VarR3.g();
                oy50 oy50VarK2 = X1().k2(str);
                if (oy50VarK2 == null || (m560VarR2 = W1().R2(str)) == null || ((!oy50VarK2.E() || oy50VarK2.v().m() != 100) && !Q1().X2(str, m560VarR2.l()) && (!ln60Var.h.e2(null, se40.y0) ? !(TextUtils.isEmpty(strG) || strG.hashCode() % 100 >= oy50VarK2.v().m()) : !(TextUtils.isEmpty(strG) || Math.abs(strG.hashCode() % 100) >= oy50VarK2.v().m())))) {
                    return new cx60(a2(str), vw60.GOOGLE_ANALYTICS);
                }
                if (m560VarR3.o()) {
                    j().p.b("sgtm upload enabled in manifest.");
                    oy50 oy50VarK3 = X1().k2(m560VarR3.f());
                    if (oy50VarK3 != null && oy50VarK3.E()) {
                        String strP = oy50VarK3.v().p();
                        if (!TextUtils.isEmpty(strP)) {
                            String strO = oy50VarK3.v().o();
                            j().p.c("sgtm configured with upload_url, server_info", strP, TextUtils.isEmpty(strO) ? "Y" : "N");
                            if (TextUtils.isEmpty(strO)) {
                                cx60Var = new cx60(strP, vw60.SGTM);
                            } else {
                                HashMap map = new HashMap();
                                map.put("x-sgtm-server-info", strO);
                                if (!TextUtils.isEmpty(m560VarR3.l())) {
                                    map.put("x-gtm-server-preview", m560VarR3.l());
                                }
                                cx60Var = new cx60(strP, map, vw60.SGTM);
                            }
                        }
                    }
                }
                if (cx60Var != null) {
                    return cx60Var;
                }
            }
        }
        return new cx60(a2(str), vw60.GOOGLE_ANALYTICS);
    }

    public final String a2(String str) {
        String strO2 = X1().o2(str);
        if (TextUtils.isEmpty(strO2)) {
            return (String) se40.r.a(null);
        }
        Uri uri = Uri.parse((String) se40.r.a(null));
        Uri.Builder builderBuildUpon = uri.buildUpon();
        builderBuildUpon.authority(strO2 + "." + uri.getAuthority());
        return builderBuildUpon.build().toString();
    }
}
