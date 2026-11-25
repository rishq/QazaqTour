package defpackage;

import android.net.Uri;
import android.webkit.WebView;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class h130 {
    public static final boolean a;
    public static final WeakHashMap b;

    static {
        Uri.parse("*");
        Uri.parse("");
        a = true;
        b = new WeakHashMap();
    }

    public static n130 a(WebView webView) {
        if (!k130.h.b() || !a) {
            return new n130(m130.a.createWebView(webView));
        }
        WeakHashMap weakHashMap = b;
        n130 n130Var = (n130) weakHashMap.get(webView);
        if (n130Var != null) {
            return n130Var;
        }
        n130 n130Var2 = new n130(m130.a.createWebView(webView));
        weakHashMap.put(webView, n130Var2);
        return n130Var2;
    }
}
