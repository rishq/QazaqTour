package defpackage;

import android.os.Handler;
import android.webkit.WebView;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class xu50 extends vu50 {
    public WebView e;
    public Long f;
    public final Map g;

    public xu50(String str, Map map) {
        super(str);
        this.f = null;
        this.g = map;
    }

    @Override // defpackage.vu50
    public final void b() {
        super.b();
        new Handler().postDelayed(new kd50(this), Math.max(4000 - (this.f == null ? 4000L : (System.nanoTime() - this.f.longValue()) / 1000000), 2000L));
        this.e = null;
    }

    @Override // defpackage.vu50
    public final void d(xt50 xt50Var, eg50 eg50Var) {
        JSONObject jSONObject = new JSONObject();
        Map mapUnmodifiableMap = Collections.unmodifiableMap((HashMap) eg50Var.f);
        Iterator it = mapUnmodifiableMap.keySet().iterator();
        if (!it.hasNext()) {
            e(xt50Var, eg50Var, jSONObject);
        } else {
            mapUnmodifiableMap.get((String) it.next()).getClass();
            rbc.f();
        }
    }

    @Override // defpackage.vu50
    public final void f() {
        WebView webView = new WebView(nu50.c.b);
        this.e = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.e.getSettings().setAllowContentAccess(false);
        this.e.getSettings().setAllowFileAccess(false);
        this.e.setWebViewClient(new od4(this, (byte) 3));
        this.b = new xv20(this.e);
        ou50.c(this.e, null);
        Map map = this.g;
        Iterator it = map.keySet().iterator();
        if (!it.hasNext()) {
            this.f = Long.valueOf(System.nanoTime());
        } else {
            map.get((String) it.next()).getClass();
            rbc.f();
        }
    }
}
