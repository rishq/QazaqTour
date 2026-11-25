package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.view.MotionEvent;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import io.ktor.http.LinkHeader;
import java.util.UUID;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class e9y {
    public final Context a;
    public final WebView b;
    public final x340 c;
    public final eq50 d;
    public final int e;
    public final sa50 f;
    public final boolean g;
    public final pp40 h = qp40.f;
    public final it50 i;
    public final rx60 j;
    public final tp50 k;
    public final np60 l;

    public e9y(WebView webView, x340 x340Var, sa50 sa50Var, it50 it50Var, eq50 eq50Var, rx60 rx60Var, tp50 tp50Var, np60 np60Var) {
        this.b = webView;
        Context context = webView.getContext();
        this.a = context;
        this.c = x340Var;
        this.f = sa50Var;
        xa40.a(context);
        qa40 qa40Var = xa40.k9;
        qb40 qb40Var = qb40.d;
        this.e = ((Integer) qb40Var.c.a(qa40Var)).intValue();
        this.g = ((Boolean) qb40Var.c.a(xa40.l9)).booleanValue();
        this.i = it50Var;
        this.d = eq50Var;
        this.j = rx60Var;
        this.k = tp50Var;
        this.l = np60Var;
    }

    @JavascriptInterface
    public String getClickSignals(String str) {
        try {
            g470.A.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strG = this.c.b.g(this.a, str, this.b);
            if (this.g) {
                p2j.R(this.f, "csg", new Pair("clat", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)));
            }
            return strG;
        } catch (RuntimeException e) {
            zvz.U("Exception getting click signals. ", e);
            g470.A.g.h("TaggingLibraryJsInterface.getClickSignals", e);
            return "";
        }
    }

    @JavascriptInterface
    public String getClickSignalsWithTimeout(String str, int i) {
        if (i <= 0) {
            zvz.T("Invalid timeout for getting click signals. Timeout=" + i);
            return "";
        }
        try {
            return (String) qp40.a.b(new y240(this, str, (byte) 2)).get(Math.min(i, this.e), TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            zvz.U("Exception getting click signals with timeout. ", e);
            g470.A.g.h("TaggingLibraryJsInterface.getClickSignalsWithTimeout", e);
            return e instanceof TimeoutException ? "17" : "";
        }
    }

    @JavascriptInterface
    public String getQueryInfo() {
        m170 m170Var = g470.A.c;
        String string = UUID.randomUUID().toString();
        Bundle bundle = new Bundle();
        bundle.putString("query_info_type", "requester_type_6");
        jb40 jb40Var = new jb40((byte) 1, this, string);
        if (((Boolean) hc40.c.e()).booleanValue()) {
            this.j.b(this.b, jb40Var);
            return string;
        }
        if (((Boolean) qb40.d.c.a(xa40.n9)).booleanValue()) {
            this.h.execute(new c86((Object) this, (Object) bundle, (Object) jb40Var, (byte) 12));
            return string;
        }
        kvf.q(this.a, jo.BANNER, new to((no) new no((byte) 0).g1(bundle)), jb40Var);
        return string;
    }

    @JavascriptInterface
    public String getViewSignals() {
        try {
            g470.A.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strI = this.c.b.i(this.a, this.b, null);
            if (this.g) {
                p2j.R(this.f, "vsg", new Pair("vlat", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)));
            }
            return strI;
        } catch (RuntimeException e) {
            zvz.U("Exception getting view signals. ", e);
            g470.A.g.h("TaggingLibraryJsInterface.getViewSignals", e);
            return "";
        }
    }

    @JavascriptInterface
    public String getViewSignalsWithTimeout(int i) {
        if (i <= 0) {
            zvz.T("Invalid timeout for getting view signals. Timeout=" + i);
            return "";
        }
        try {
            return (String) qp40.a.b(new mh9(this, (byte) 6)).get(Math.min(i, this.e), TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            zvz.U("Exception getting view signals with timeout. ", e);
            g470.A.g.h("TaggingLibraryJsInterface.getViewSignalsWithTimeout", e);
            return e instanceof TimeoutException ? "17" : "";
        }
    }

    @JavascriptInterface
    public void recordClick(String str) {
        if (!((Boolean) qb40.d.c.a(xa40.p9)).booleanValue() || TextUtils.isEmpty(str)) {
            return;
        }
        qp40.a.execute(new b6e(this, str, (byte) 21));
    }

    @JavascriptInterface
    public void reportTouchEvent(String str) {
        int i;
        try {
            JSONObject jSONObject = new JSONObject(str);
            int i2 = jSONObject.getInt("x");
            int i3 = jSONObject.getInt("y");
            int i4 = jSONObject.getInt("duration_ms");
            float f = (float) jSONObject.getDouble("force");
            int i5 = jSONObject.getInt(LinkHeader.Parameters.Type);
            if (i5 != 0) {
                i = 1;
                if (i5 != 1) {
                    i = 2;
                    if (i5 != 2) {
                        i = 3;
                        if (i5 != 3) {
                            i = -1;
                        }
                    }
                }
            } else {
                i = 0;
            }
            try {
                this.c.b.e(MotionEvent.obtain(0L, i4, i, i2, i3, f, 1.0f, 0, 1.0f, 1.0f, 0, 0));
            } catch (JSONException e) {
                e = e;
                zvz.U("Failed to parse the touch string. ", e);
                g470.A.g.h("TaggingLibraryJsInterface.reportTouchEvent", e);
            }
        } catch (RuntimeException | JSONException e2) {
            e = e2;
        }
    }
}
