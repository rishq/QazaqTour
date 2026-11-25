package defpackage;

import android.text.TextUtils;
import android.webkit.JavascriptInterface;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class vt40 {
    public final st40 a;
    public final vp40 b;

    public vt40(st40 st40Var, vp40 vp40Var) {
        this.b = vp40Var;
        this.a = st40Var;
    }

    @JavascriptInterface
    public String getClickSignals(String str) {
        if (TextUtils.isEmpty(str)) {
            zvz.N("Click string is empty, not proceeding.");
            return "";
        }
        st40 st40Var = this.a;
        x340 x340Var = st40Var.c;
        if (x340Var == null) {
            zvz.N("Signal utils is empty, ignoring.");
            return "";
        }
        q340 q340Var = x340Var.b;
        if (q340Var == null) {
            zvz.N("Signals object is empty, ignoring.");
            return "";
        }
        if (st40Var.getContext() != null) {
            return q340Var.h(st40Var.getContext(), str, st40Var, st40Var.b.a);
        }
        zvz.N("Context is null, ignoring.");
        return "";
    }

    @JavascriptInterface
    public String getViewSignals() {
        st40 st40Var = this.a;
        x340 x340Var = st40Var.c;
        if (x340Var == null) {
            zvz.N("Signal utils is empty, ignoring.");
            return "";
        }
        q340 q340Var = x340Var.b;
        if (q340Var == null) {
            zvz.N("Signals object is empty, ignoring.");
            return "";
        }
        if (st40Var.getContext() != null) {
            return q340Var.i(st40Var.getContext(), st40Var, st40Var.b.a);
        }
        zvz.N("Context is null, ignoring.");
        return "";
    }

    @JavascriptInterface
    public void notify(String str) {
        if (TextUtils.isEmpty(str)) {
            zvz.W("URL is empty, ignoring message");
        } else {
            m170.l.post(new b6e(this, str, (byte) 26));
        }
    }
}
