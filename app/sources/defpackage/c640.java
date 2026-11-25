package defpackage;

import android.text.TextUtils;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import io.ktor.http.ContentType;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c640 implements ValueCallback {
    public final /* synthetic */ c86 a;
    public final /* synthetic */ z540 b;
    public final /* synthetic */ WebView c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ c640(c86 c86Var, z540 z540Var, WebView webView, boolean z) {
        this.a = c86Var;
        this.b = z540Var;
        this.c = webView;
        this.d = z;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        boolean z;
        d640 d640Var = (d640) this.a.e;
        z540 z540Var = this.b;
        WebView webView = this.c;
        String str = (String) obj;
        boolean z2 = this.d;
        synchronized (z540Var.g) {
            z540Var.m--;
        }
        try {
            if (!TextUtils.isEmpty(str)) {
                String strOptString = new JSONObject(str).optString(ContentType.Text.TYPE);
                if (d640Var.o || TextUtils.isEmpty(webView.getTitle())) {
                    z540Var.a(strOptString, z2, webView.getX(), webView.getY(), webView.getWidth(), webView.getHeight());
                } else {
                    z540Var.a(webView.getTitle() + "\n" + strOptString, z2, webView.getX(), webView.getY(), webView.getWidth(), webView.getHeight());
                }
            }
            synchronized (z540Var.g) {
                z = z540Var.m == 0;
            }
            if (z) {
                d640Var.e.D(z540Var);
            }
        } catch (JSONException unused) {
            zvz.R("Json string may be malformed.");
        } catch (Throwable th) {
            zvz.S("Failed to get webview content.", th);
            g470.A.g.h("ContentFetchTask.processWebViewContent", th);
        }
    }
}
