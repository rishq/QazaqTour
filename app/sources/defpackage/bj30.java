package defpackage;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import com.alltrails.alltrails.R;
import io.embrace.android.embracesdk.internal.instrumentation.bytecode.WebViewClientBytecodeEntrypoint;
import kotlin.Unit;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class bj30 extends WebViewClient {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gj30 b;

    public /* synthetic */ bj30(gj30 gj30Var, byte b) {
        this.a = b;
        this.b = gj30Var;
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        switch (this.a) {
            case 1:
                super.onPageFinished(webView, str);
                gj30 gj30Var = this.b;
                gj30Var.r = false;
                gj30Var.f(100);
                gj30Var.i();
                break;
            default:
                super.onPageFinished(webView, str);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        switch (this.a) {
            case 0:
                super.onPageStarted(webView, str, bitmap);
                WebViewClientBytecodeEntrypoint.onPageStarted(str);
                break;
            default:
                WebViewClientBytecodeEntrypoint.onPageStarted(str);
                super.onPageStarted(webView, str, bitmap);
                gj30 gj30Var = this.b;
                gj30Var.r = true;
                View view = gj30Var.n;
                if (view != null) {
                    view.setVisibility(8);
                }
                WebView webView2 = gj30Var.d;
                gj30Var.y = webView2 != null ? webView2.getScrollY() : 0;
                gj30Var.z = 0;
                gj30Var.e(false);
                gj30Var.f(0);
                gj30Var.i();
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        CharSequence description;
        switch (this.a) {
            case 1:
                super.onReceivedError(webView, webResourceRequest, webResourceError);
                if (webResourceRequest != null && webResourceRequest.isForMainFrame()) {
                    Uri url = webResourceRequest.getUrl();
                    String string = null;
                    String string2 = url != null ? url.toString() : null;
                    if (webResourceError != null && (description = webResourceError.getDescription()) != null) {
                        string = description.toString();
                    }
                    this.b.g(string2, string);
                    break;
                }
                break;
            default:
                super.onReceivedError(webView, webResourceRequest, webResourceError);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        Object fctVar;
        switch (this.a) {
            case 1:
                gj30 gj30Var = this.b;
                String strH = gj30Var.h();
                try {
                    ect ectVar = gct.c;
                    fctVar = renderProcessGoneDetail != null ? Boolean.valueOf(renderProcessGoneDetail.didCrash()) : null;
                    break;
                } catch (Throwable th) {
                    ect ectVar2 = gct.c;
                    fctVar = new fct(th);
                }
                if (fctVar instanceof fct) {
                    fctVar = null;
                }
                si30 si30Var = si30.a;
                si30.c("Internal browser renderer gone for " + strH + " (crashed=" + ((Boolean) fctVar) + ")", ezw.WARNING, 0, 4);
                View view = gj30Var.p;
                FrameLayout frameLayout = view != null ? (FrameLayout) view.findViewById(R.id.browser_content) : null;
                if (frameLayout == null) {
                    return true;
                }
                WebView webView2 = gj30Var.d;
                if (webView2 != null) {
                    gj30Var.d = null;
                    ViewParent parent = webView2.getParent();
                    ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                    if (viewGroup != null) {
                        viewGroup.removeView(webView2);
                    }
                    webView2.destroy();
                }
                gj30Var.b(frameLayout);
                gj30Var.r = false;
                gj30Var.f(100);
                gj30Var.g(strH, "the page stopped running");
                return true;
            default:
                return super.onRenderProcessGone(webView, renderProcessGoneDetail);
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        WebView webView2;
        Object fctVar;
        Intent intent;
        byte b = this.a;
        gj30 gj30Var = this.b;
        webView.getClass();
        switch (b) {
            case 0:
                if (str != null && (webView2 = gj30Var.d) != null) {
                    webView2.loadUrl(str);
                }
                webView.post(new ovx(webView, (byte) 9));
                return true;
            default:
                if (str != null) {
                    if (!c.t(str, "http://", false) && !c.t(str, "https://", false)) {
                        try {
                            ect ectVar = gct.c;
                            if (c.t(str, "intent:", false)) {
                                intent = Intent.parseUri(str, 1);
                                intent.setComponent(null);
                                intent.setSelector(null);
                                intent.setFlags(0);
                            } else {
                                Uri uri = Uri.parse(str);
                                uri.getClass();
                                intent = new Intent("android.intent.action.VIEW", uri);
                            }
                            intent.addCategory("android.intent.category.BROWSABLE");
                            gj30Var.a.startActivity(intent.addFlags(268435456));
                            fctVar = Unit.a;
                            break;
                        } catch (Throwable th) {
                            ect ectVar2 = gct.c;
                            fctVar = new fct(th);
                        }
                        Throwable thB = gct.b(fctVar);
                        if (thB == null) {
                            return true;
                        }
                        gj30Var.d("open " + str + " with", thB);
                        return true;
                    }
                    if (!hj30.N(str)) {
                        gj30Var.c(str);
                        return true;
                    }
                }
                return false;
        }
    }
}
