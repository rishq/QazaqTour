package defpackage;

import android.graphics.Bitmap;
import android.net.Uri;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import io.embrace.android.embracesdk.internal.instrumentation.bytecode.WebViewClientBytecodeEntrypoint;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class f030 extends WebViewClient {
    public final String a;
    public final /* synthetic */ d030 b;
    public final /* synthetic */ tfj c;
    public final /* synthetic */ ou d;
    public final /* synthetic */ rj6 e;

    public f030(d030 d030Var, tfj tfjVar, ou ouVar, rj6 rj6Var) {
        this.b = d030Var;
        this.c = tfjVar;
        this.d = ouVar;
        this.e = rj6Var;
        this.a = Uri.parse(d030Var.b).getHost();
    }

    @Override // android.webkit.WebViewClient
    public final void doUpdateVisitedHistory(WebView webView, String str, boolean z) {
        super.doUpdateVisitedHistory(webView, str, z);
        tfj.i(this.c, "WebCheckoutWebviewClient", "History updated " + str + " (isReload=" + z + ")", null, 12);
        this.e.invoke(str);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        this.e.invoke(str);
        tfj.i(this.c, "WebCheckoutWebviewClient", rr4.l("Page finished loading ", str), null, 12);
        if (a3j.G(this.b, str) != null) {
            this.d.invoke(uz20.a);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        WebViewClientBytecodeEntrypoint.onPageStarted(str);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        Uri url;
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        Integer numValueOf = webResourceError != null ? Integer.valueOf(webResourceError.getErrorCode()) : null;
        CharSequence description = webResourceError != null ? webResourceError.getDescription() : null;
        String str = "Internal WebView error on page: " + (webResourceRequest != null ? webResourceRequest.getUrl() : null) + ". Code: " + numValueOf + ", Message: " + ((Object) description);
        tfj tfjVar = this.c;
        tfj.i(tfjVar, "WebCheckoutWebviewClient", str, null, 12);
        if (numValueOf != null && numValueOf.intValue() == -1) {
            tfj.i(tfjVar, "WebCheckoutWebviewClient", "Ignoring noisy unknown error", null, 12);
        } else {
            this.d.invoke(new a030(numValueOf, String.valueOf(webResourceError != null ? webResourceError.getDescription() : null), a3j.C(this.b, (webResourceRequest == null || (url = webResourceRequest.getUrl()) == null) ? null : url.getPath())));
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        Uri url;
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        tfj.i(this.c, "WebCheckoutWebviewClient", "Http error on page: " + (webResourceRequest != null ? webResourceRequest.getUrl() : null) + ". Code: " + (webResourceResponse != null ? Integer.valueOf(webResourceResponse.getStatusCode()) : null) + ", Message: " + (webResourceResponse != null ? webResourceResponse.getReasonPhrase() : null), null, 12);
        this.d.invoke(new yz20(webResourceResponse != null ? Integer.valueOf(webResourceResponse.getStatusCode()) : null, webResourceResponse != null ? webResourceResponse.getReasonPhrase() : null, a3j.C(this.b, (webResourceRequest == null || (url = webResourceRequest.getUrl()) == null) ? null : url.getPath())));
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        String string;
        String str = "Intercepting page " + (webResourceRequest != null ? webResourceRequest.getUrl() : null) + " to apply headers";
        tfj tfjVar = this.c;
        tfj.i(tfjVar, "WebCheckoutWebviewClient", str, null, 12);
        Uri url = webResourceRequest != null ? webResourceRequest.getUrl() : null;
        if (!Intrinsics.f(url != null ? url.getHost() : null, this.a)) {
            tfj.i(tfjVar, "WebCheckoutWebviewClient", rr4.l("Skipping auth headers for external host ", url != null ? url.getHost() : null), null, 12);
            return false;
        }
        String path = url != null ? url.getPath() : null;
        d030 d030Var = this.b;
        d030Var.getClass();
        List<String> successPaths = d030Var.a.getSuccessPaths();
        if (!(successPaths instanceof Collection) || !successPaths.isEmpty()) {
            for (String str2 : successPaths) {
                if (path != null && c.m(path, str2, false)) {
                    boolean zM = c.m(path, "rei/peak", false);
                    ou ouVar = this.d;
                    if (zM) {
                        ouVar.invoke(new xz20(lnx.INSTANCE));
                        return true;
                    }
                    if (c.m(path, "rei/plus", false)) {
                        ouVar.invoke(new xz20(mnx.INSTANCE));
                        return true;
                    }
                    ouVar.invoke(wz20.a);
                    return true;
                }
            }
        }
        if (url != null && (string = url.toString()) != null && webView != null) {
            webView.loadUrl(string, d030Var.d);
        }
        return true;
    }
}
