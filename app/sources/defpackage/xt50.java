package defpackage;

import android.app.ActivityManager;
import android.os.Handler;
import android.provider.Settings;
import android.view.View;
import android.webkit.WebView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class xt50 {
    public final eg50 a;
    public vu50 d;
    public final String g;
    public final mu50 b = new mu50();
    public boolean e = false;
    public boolean f = false;
    public xv20 c = new xv20((Object) null);

    public xt50(lp3 lp3Var, eg50 eg50Var, String str) {
        vu50 wu50Var;
        this.a = eg50Var;
        this.g = str;
        wt50 wt50Var = (wt50) eg50Var.g;
        if (wt50Var == wt50.HTML || wt50Var == wt50.JAVASCRIPT) {
            WebView webView = eg50Var.a;
            wu50Var = new wu50(str);
            if (!webView.getSettings().getJavaScriptEnabled()) {
                webView.getSettings().setJavaScriptEnabled(true);
            }
            wu50Var.b = new xv20(webView);
            this.d = wu50Var;
        } else {
            wu50Var = new xu50(str, Collections.unmodifiableMap((HashMap) eg50Var.f));
            this.d = wu50Var;
        }
        wu50Var.f();
        iu50.c.a.add(this);
        vu50 vu50Var = this.d;
        WebView webViewA = vu50Var.a();
        String str2 = vu50Var.a;
        JSONObject jSONObject = new JSONObject();
        yu50.c(jSONObject, "impressionOwner", (eu50) lp3Var.c);
        yu50.c(jSONObject, "mediaEventsOwner", (eu50) lp3Var.d);
        yu50.c(jSONObject, "creativeType", (au50) lp3Var.e);
        yu50.c(jSONObject, "impressionType", (du50) lp3Var.f);
        yu50.c(jSONObject, "isolateVerificationScripts", Boolean.valueOf(lp3Var.b));
        ou50.b(webViewA, "init", jSONObject, str2);
    }

    public final void a() {
        if (this.f) {
            return;
        }
        this.c.clear();
        if (!this.f) {
            this.b.a.clear();
        }
        this.f = true;
        vu50 vu50Var = this.d;
        ou50.b(vu50Var.a(), "finishSession", vu50Var.a);
        iu50 iu50Var = iu50.c;
        ArrayList arrayList = iu50Var.a;
        ArrayList arrayList2 = iu50Var.b;
        boolean z = arrayList2.size() > 0;
        arrayList.remove(this);
        arrayList2.remove(this);
        if (z && arrayList2.size() <= 0) {
            s12 s12VarD = s12.d();
            s12VarD.getClass();
            ev50 ev50Var = ev50.f;
            ev50Var.getClass();
            Handler handler = ev50.h;
            if (handler != null) {
                handler.removeCallbacks(ev50.j);
                ev50.h = null;
            }
            ev50Var.a.clear();
            ev50.g.post(new kd50((Object) ev50Var, (byte) 14));
            hu50 hu50Var = hu50.e;
            hu50Var.b = false;
            hu50Var.d = null;
            fu50 fu50Var = (fu50) s12VarD.b;
            fu50Var.a.getContentResolver().unregisterContentObserver(fu50Var);
        }
        this.d.b();
        this.d = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(View view) {
        if (this.f || ((View) this.c.get()) == view) {
            return;
        }
        this.c = new xv20(view);
        vu50 vu50Var = this.d;
        vu50Var.getClass();
        vu50Var.c = System.nanoTime();
        vu50Var.d = (byte) 1;
        Collection<xt50> collectionUnmodifiableCollection = Collections.unmodifiableCollection(iu50.c.a);
        if (collectionUnmodifiableCollection == null || collectionUnmodifiableCollection.isEmpty()) {
            return;
        }
        for (xt50 xt50Var : collectionUnmodifiableCollection) {
            if (xt50Var != this && ((View) xt50Var.c.get()) == view) {
                xt50Var.c.clear();
            }
        }
    }

    public final void c() {
        if (this.e || this.d == null) {
            return;
        }
        this.e = true;
        ArrayList arrayList = iu50.c.b;
        boolean z = arrayList.size() > 0;
        arrayList.add(this);
        if (!z) {
            s12 s12VarD = s12.d();
            s12VarD.getClass();
            hu50 hu50Var = hu50.e;
            hu50Var.d = s12VarD;
            hu50Var.b = true;
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            boolean z2 = runningAppProcessInfo.importance == 100 || hu50Var.b();
            hu50Var.c = z2;
            hu50Var.a(z2);
            ev50.f.getClass();
            ev50.b();
            fu50 fu50Var = (fu50) s12VarD.b;
            fu50Var.c = fu50Var.a();
            fu50Var.b();
            fu50Var.a.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, fu50Var);
        }
        float f = s12.d().a;
        vu50 vu50Var = this.d;
        ou50.b(vu50Var.a(), "setDeviceVolume", Float.valueOf(f), vu50Var.a);
        vu50 vu50Var2 = this.d;
        Date date = (Date) gu50.e.c;
        vu50Var2.c(date != null ? (Date) date.clone() : null);
        this.d.d(this, this.a);
    }
}
