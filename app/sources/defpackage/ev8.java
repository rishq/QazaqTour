package defpackage;

import android.webkit.WebView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ev8 implements vb {
    public final WebView a;

    public ev8(WebView webView) {
        webView.getClass();
        this.a = webView;
    }

    @Override // defpackage.vb
    public final void a() {
        this.a.evaluateJavascript("deleteHistory()", null);
    }

    @Override // defpackage.vb
    public final String key() {
        return ev8.class.getSimpleName();
    }
}
