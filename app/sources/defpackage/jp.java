package defpackage;

import android.util.Log;
import android.webkit.JavascriptInterface;
import kotlin.jvm.functions.Function0;
import support.ada.embed.widget.AdaEmbedView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class jp {
    public final /* synthetic */ AdaEmbedView a;

    public jp(AdaEmbedView adaEmbedView) {
        this.a = adaEmbedView;
    }

    @JavascriptInterface
    public final void chatFrameTimeoutCallback() {
        this.a.i.post(new ip(this, (byte) 0));
    }

    @JavascriptInterface
    public final void eventCallback(String str) {
        str.getClass();
        this.a.i.post(new b6e(this, str, (byte) 1));
    }

    @JavascriptInterface
    public final void onInitializeCallback() {
        this.a.i.post(new ip(this, (byte) 1));
    }

    @JavascriptInterface
    public final void onLoadCallback() {
        this.a.i.post(new ip(this, (byte) 2));
    }

    @JavascriptInterface
    public final String requestToken() {
        Function0<String> zdChatterAuthCallback = this.a.getZdChatterAuthCallback();
        if (zdChatterAuthCallback != null) {
            return (String) zdChatterAuthCallback.invoke();
        }
        Log.w(jp.class.getSimpleName(), new IllegalArgumentException("Auth token callback is not provided!"));
        return null;
    }
}
