package defpackage;

import android.webkit.WebView;
import android.webkit.WebViewClient;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class rj60 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ np60 c;

    public /* synthetic */ rj60(np60 np60Var, byte b) {
        this.b = b;
        this.c = np60Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        np60 np60Var = this.c;
        switch (b) {
            case 0:
                WebView webView = np60Var.a;
                try {
                    m170 m170Var = g470.A.c;
                    WebViewClient webViewClient = webView.getWebViewClient();
                    if (webViewClient != np60Var) {
                        if (webViewClient != null) {
                            np60Var.d = webViewClient;
                        }
                        webView.setWebViewClient(np60Var);
                        np60Var.c();
                        break;
                    }
                } catch (IllegalStateException unused) {
                    return;
                }
                break;
            default:
                np60Var.c.execute(new rj60(np60Var, (byte) 0));
                break;
        }
    }
}
