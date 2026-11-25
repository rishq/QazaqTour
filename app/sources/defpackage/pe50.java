package defpackage;

import android.text.TextUtils;
import com.google.android.gms.internal.ads.zzduh;
import io.netty.handler.codec.http.HttpHeaders;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class pe50 implements or50 {
    public static final Pattern e = Pattern.compile("([^;]+=[^;]+)(;\\s|$)", 2);
    public final String b;
    public final ds50 c;
    public final hs50 d;

    public pe50(String str, hs50 hs50Var, ds50 ds50Var) {
        this.b = str;
        this.d = hs50Var;
        this.c = ds50Var;
    }

    @Override // defpackage.or50
    public final Object a(Object obj) throws zzduh {
        zzduh zzduhVar;
        JSONObject jSONObject;
        String strConcat;
        oe50 oe50Var = (oe50) obj;
        int iOptInt = oe50Var.a.optInt("http_timeout_millis", 60000);
        mm40 mm40Var = oe50Var.b;
        int i = mm40Var.g;
        String str = mm40Var.c;
        ds50 ds50Var = this.c;
        hs50 hs50Var = this.d;
        String strJoin = "";
        if (i != -2) {
            if (i == 1) {
                List list = mm40Var.a;
                if (list != null) {
                    strJoin = TextUtils.join(", ", list);
                    zvz.T(strJoin);
                }
                zzduhVar = new zzduh(2, "Error building request URL: ".concat(String.valueOf(strJoin)));
            } else {
                zzduhVar = new zzduh(1);
            }
            ds50Var.g(zzduhVar);
            ds50Var.d(false);
            hs50Var.a(ds50Var);
            throw zzduhVar;
        }
        HashMap map = new HashMap();
        if (mm40Var.e) {
            String str2 = this.b;
            if (!TextUtils.isEmpty(str2)) {
                if (((Boolean) qb40.d.c.a(xa40.Q0)).booleanValue()) {
                    if (TextUtils.isEmpty(str2)) {
                        strConcat = "";
                    } else {
                        Matcher matcher = e.matcher(str2);
                        strConcat = "";
                        while (matcher.find()) {
                            String strGroup = matcher.group(1);
                            if (strGroup != null) {
                                Locale locale = Locale.ROOT;
                                if (strGroup.toLowerCase(locale).startsWith("id=") || strGroup.toLowerCase(locale).startsWith("ide=")) {
                                    if (!TextUtils.isEmpty(strConcat)) {
                                        strConcat = strConcat.concat("; ");
                                    }
                                    strConcat = strConcat.concat(strGroup);
                                }
                            }
                        }
                    }
                    if (!TextUtils.isEmpty(strConcat)) {
                        map.put(HttpHeaders.Names.COOKIE, strConcat);
                    }
                } else {
                    map.put(HttpHeaders.Names.COOKIE, str2);
                }
            }
        }
        if (mm40Var.d && (jSONObject = oe50Var.a) != null) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("pii");
            if (jSONObjectOptJSONObject != null) {
                if (!TextUtils.isEmpty(jSONObjectOptJSONObject.optString("doritos", ""))) {
                    map.put("x-afma-drt-cookie", jSONObjectOptJSONObject.optString("doritos", ""));
                }
                if (!TextUtils.isEmpty(jSONObjectOptJSONObject.optString("doritos_v2", ""))) {
                    map.put("x-afma-drt-v2-cookie", jSONObjectOptJSONObject.optString("doritos_v2", ""));
                }
            } else {
                zvz.N("DSID signal does not exist.");
            }
        }
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        ds50Var.d(true);
        hs50Var.a(ds50Var);
        return new de50(mm40Var.f, iOptInt, map, str.getBytes(StandardCharsets.UTF_8), "");
    }
}
