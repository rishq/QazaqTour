package defpackage;

import android.app.UiModeManager;
import android.os.Build;
import android.webkit.WebView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class vu50 {
    public final String a;
    public long c = System.nanoTime();
    public byte d = 1;
    public xv20 b = new xv20((Object) null);

    public vu50(String str) {
        this.a = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final WebView a() {
        return (WebView) this.b.get();
    }

    public void b() {
        this.b.clear();
    }

    public final void c(Date date) {
        if (date == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        yu50.c(jSONObject, "timestamp", Long.valueOf(date.getTime()));
        ou50.b(a(), "setLastActivity", jSONObject);
    }

    public void d(xt50 xt50Var, eg50 eg50Var) {
        e(xt50Var, eg50Var, null);
    }

    public final void e(xt50 xt50Var, eg50 eg50Var, JSONObject jSONObject) {
        bu50 bu50Var;
        String str = xt50Var.g;
        JSONObject jSONObject2 = new JSONObject();
        yu50.c(jSONObject2, "environment", "app");
        yu50.c(jSONObject2, "adSessionType", (wt50) eg50Var.g);
        JSONObject jSONObject3 = new JSONObject();
        yu50.c(jSONObject3, "deviceType", Build.MANUFACTURER + "; " + Build.MODEL);
        yu50.c(jSONObject3, "osVersion", Integer.toString(Build.VERSION.SDK_INT));
        yu50.c(jSONObject3, "os", "Android");
        yu50.c(jSONObject2, "deviceInfo", jSONObject3);
        UiModeManager uiModeManager = ml60.c;
        if (uiModeManager != null) {
            int currentModeType = uiModeManager.getCurrentModeType();
            if (currentModeType != 1) {
                bu50Var = currentModeType != 4 ? bu50.OTHER : bu50.CTV;
            } else {
                bu50Var = bu50.MOBILE;
            }
        } else {
            bu50Var = bu50.OTHER;
        }
        yu50.c(jSONObject2, "deviceCategory", bu50Var.toString());
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("clid");
        jSONArray.put("vlid");
        yu50.c(jSONObject2, "supports", jSONArray);
        JSONObject jSONObject4 = new JSONObject();
        wuc wucVar = (wuc) eg50Var.d;
        yu50.c(jSONObject4, "partnerName", wucVar.a);
        yu50.c(jSONObject4, "partnerVersion", wucVar.b);
        yu50.c(jSONObject2, "omidNativeInfo", jSONObject4);
        JSONObject jSONObject5 = new JSONObject();
        yu50.c(jSONObject5, "libraryVersion", "1.5.2-google_20241009");
        yu50.c(jSONObject5, "appId", nu50.c.b.getApplicationContext().getPackageName());
        yu50.c(jSONObject2, "app", jSONObject5);
        String str2 = eg50Var.c;
        if (str2 != null) {
            yu50.c(jSONObject2, "contentUrl", str2);
        }
        String str3 = eg50Var.b;
        if (str3 != null) {
            yu50.c(jSONObject2, "customReferenceData", str3);
        }
        JSONObject jSONObject6 = new JSONObject();
        Iterator it = Collections.unmodifiableList((ArrayList) eg50Var.e).iterator();
        if (it.hasNext()) {
            throw u.e(it);
        }
        ou50.b(a(), "startSession", str, jSONObject2, jSONObject6, jSONObject);
    }

    public void f() {
    }
}
