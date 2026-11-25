package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.internal.ads.zzeez;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class cd50 {
    public static final Pattern k = Pattern.compile("\\?");
    public final av40 a;
    public final Context b;
    public final VersionInfoParcel c;
    public final dq50 d;
    public final pp40 e;
    public final ScheduledExecutorService f;
    public final String g;
    public final hs50 h;
    public final ia50 i;
    public final Object j = new Object();

    public cd50(av40 av40Var, Context context, VersionInfoParcel versionInfoParcel, dq50 dq50Var, pp40 pp40Var, String str, hs50 hs50Var, ia50 ia50Var, u4u u4uVar, ScheduledExecutorService scheduledExecutorService) {
        this.a = av40Var;
        this.b = context;
        this.c = versionInfoParcel;
        this.d = dq50Var;
        this.e = pp40Var;
        this.g = str;
        this.h = hs50Var;
        this.i = ia50Var;
        this.f = scheduledExecutorService;
    }

    public final x460 a(String str, String str2) {
        String str3;
        String string;
        lpi lpiVarE;
        String str4 = "";
        if (TextUtils.isEmpty(str)) {
            return ha50.d(new zzeez(15, "Invalid ad string."));
        }
        byte b = 11;
        Context context = this.b;
        ds50 ds50VarA = cs50.a(11, context);
        ds50VarA.e();
        fi40 fi40VarC = g470.A.p.C(context, this.c, this.a.c());
        xpu xpuVar = ei40.b;
        ii40 ii40VarA = fi40VarC.a("google.afma.response.normalize", xpuVar, xpuVar);
        boolean zBooleanValue = ((Boolean) qb40.d.c.a(xa40.J6)).booleanValue();
        byte b2 = 9;
        byte b3 = 10;
        ia50 ia50Var = this.i;
        pp40 pp40Var = this.e;
        if (zBooleanValue) {
            try {
                str3 = str;
                try {
                    string = new JSONObject(str3).optString("fetch_url", "");
                } catch (JSONException unused) {
                    string = "";
                }
            } catch (JSONException unused2) {
                str3 = str;
            }
            if (TextUtils.isEmpty(string)) {
                lpiVarE = ha50.e(str3);
                ia50Var.a("sst", "1");
            } else {
                ia50Var.a("sst", "2");
                qa40 qa40Var = xa40.L6;
                qb40 qb40Var = qb40.d;
                wa40 wa40Var = qb40Var.c;
                wa40 wa40Var2 = qb40Var.c;
                String str5 = (String) wa40Var.a(qa40Var);
                if (((Boolean) wa40Var2.a(xa40.K6)).booleanValue()) {
                    kz50 kz50Var = new kz50(k);
                    oz50.m("The pattern may not match the empty string: %s", kz50Var, !kz50Var.e("").a.matches());
                    List listF = new fe20(new sk40(kz50Var), (byte) 10).f(string);
                    if (listF.size() < 2) {
                        lpiVarE = ha50.d(new zzeez(1, "Invalid fetch URL."));
                    } else {
                        str4 = (String) listF.get(1);
                        m170 m170Var = g470.A.c;
                        string = Uri.parse(string).buildUpon().query(null).build().toString();
                        lpiVarE = ha50.c((a660) ha50.i(a660.r(qp40.a.b(new y240(this, new de50(string, 60000, new HashMap(), str4.getBytes(StandardCharsets.UTF_8), str5), b2))), ((Integer) wa40Var2.a(xa40.M6)).intValue(), TimeUnit.MILLISECONDS, this.f), Exception.class, new ry30((byte) 5), pp40Var);
                    }
                } else {
                    lpiVarE = ha50.c((a660) ha50.i(a660.r(qp40.a.b(new y240(this, new de50(string, 60000, new HashMap(), str4.getBytes(StandardCharsets.UTF_8), str5), b2))), ((Integer) wa40Var2.a(xa40.M6)).intValue(), TimeUnit.MILLISECONDS, this.f), Exception.class, new ry30((byte) 5), pp40Var);
                }
            }
        } else {
            lpiVarE = ha50.e(str);
            ia50Var.a("sst", "1");
        }
        y460 y460VarH = ha50.h(ha50.h(ha50.h(lpiVarE, new jg40(str2, b2), pp40Var), new jg40(ii40VarA, b3), pp40Var), new jg40(this, b), pp40Var);
        gs50.d(y460VarH, this.h, ds50VarA, false);
        return y460VarH;
    }

    public final String b(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONArray jSONArray = jSONObject.getJSONArray("ad_types");
            if (jSONArray != null && "unknown".equals(jSONArray.getString(0))) {
                jSONObject.put("ad_types", new JSONArray().put(this.g));
            }
            return jSONObject.toString();
        } catch (JSONException e) {
            zvz.W("Failed to update the ad types for rendering. ".concat(e.toString()));
            return str;
        }
    }

    public final void c(fa50 fa50Var) {
        Bundle bundle = this.i.c;
        if (((Boolean) qb40.d.c.a(xa40.O6)).booleanValue()) {
            n830.k(g470.A, bundle, fa50Var.zza());
        }
    }
}
