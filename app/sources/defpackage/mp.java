package defpackage;

import android.view.View;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.FrameLayout;
import kotlin.jvm.functions.Function1;
import support.ada.embed.widget.AdaEmbedView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class mp extends WebChromeClient {
    public View a;
    public int b;
    public final /* synthetic */ AdaEmbedView c;

    public mp(AdaEmbedView adaEmbedView) {
        this.c = adaEmbedView;
    }

    @Override // android.webkit.WebChromeClient
    public final void onHideCustomView() {
        View view = this.a;
        AdaEmbedView adaEmbedView = this.c;
        adaEmbedView.removeView(view);
        adaEmbedView.setSystemUiVisibility(this.b);
    }

    @Override // android.webkit.WebChromeClient
    public final void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        this.a = view;
        AdaEmbedView adaEmbedView = this.c;
        this.b = adaEmbedView.getSystemUiVisibility();
        adaEmbedView.addView(this.a, new FrameLayout.LayoutParams(-1, -1));
        View view2 = this.a;
        if (view2 != null) {
            view2.setSystemUiVisibility(256);
        }
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onShowFileChooser(WebView webView, ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        Boolean bool;
        valueCallback.getClass();
        fileChooserParams.getClass();
        Function1<kp, Boolean> filePickerCallback = this.c.getFilePickerCallback();
        if (filePickerCallback == null || (bool = (Boolean) filePickerCallback.invoke(new kp(valueCallback))) == null) {
            return false;
        }
        return bool.booleanValue();
    }
}
