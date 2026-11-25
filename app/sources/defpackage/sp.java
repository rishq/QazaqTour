package defpackage;

import android.app.DownloadManager;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.net.URISyntaxException;
import java.util.Arrays;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class sp extends WebViewClient {
    public static final /* synthetic */ int e = 0;
    public boolean a;
    public boolean b;
    public final Function0 c;
    public final int d;

    public sp(Function0 function0, int i) {
        this.c = function0;
        this.d = i;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        this.a = true;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        this.a = false;
        new Handler(Looper.getMainLooper()).postDelayed(new d660(this, webView, (byte) 1), this.d);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        webResourceRequest.getClass();
        webResourceError.getClass();
        Log.e("AdaWebView Error", webResourceError.getDescription().toString() + " Request URL:" + webResourceRequest.getUrl().toString());
        this.b = true;
        this.c.invoke();
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        webView.getClass();
        webResourceRequest.getClass();
        Uri url = webResourceRequest.getUrl();
        url.getClass();
        if (Intrinsics.f(url.getScheme(), "http")) {
            webView.removeJavascriptInterface("AdaAndroid");
        }
        return super.shouldInterceptRequest(webView, webResourceRequest);
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        webView.getClass();
        str.getClass();
        if (StringsKt.L(str, ".pdf", true) || StringsKt.L(str, ".txt", true)) {
            DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str));
            request.setNotificationVisibility(1);
            try {
                Uri uri = Uri.parse(str);
                uri.getClass();
                request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, uri.getLastPathSegment());
                Object systemService = webView.getContext().getSystemService("download");
                if (systemService == null) {
                    throw new TypeCastException("null cannot be cast to non-null type android.app.DownloadManager");
                }
                ((DownloadManager) systemService).enqueue(request);
                return true;
            } catch (Exception unused) {
                Toast.makeText(webView.getContext(), "A problem occurred. The download could not be opened.", 1);
                return true;
            }
        }
        if (!StringsKt.L(str, "file://", false) || str == "file:///android_asset/embed.html") {
            try {
                Intent uri2 = Intent.parseUri(str, 1);
                uri2.getClass();
                Context context = webView.getContext();
                context.getClass();
                ResolveInfo resolveInfoResolveActivity = context.getPackageManager().resolveActivity(uri2, AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
                if (resolveInfoResolveActivity != null) {
                    try {
                        uri2.addCategory("android.intent.category.BROWSABLE");
                        uri2.setComponent(null);
                        uri2.setSelector(null);
                        webView.getContext().startActivity(uri2);
                    } catch (ActivityNotFoundException unused2) {
                        Toast.makeText(webView.getContext(), "A problem occurred and " + str + " could not be opened.", 1);
                    }
                } else if (c.t(str, "intent://", false)) {
                    String stringExtra = uri2.getStringExtra("browser_fallback_url");
                    if (stringExtra != null) {
                        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(stringExtra));
                        intent.addCategory("android.intent.category.BROWSABLE");
                        intent.setComponent(null);
                        intent.setSelector(null);
                        webView.getContext().startActivity(intent);
                    } else if (uri2.getPackage() != null) {
                        Intent data = new Intent("android.intent.action.VIEW").setData(Uri.parse(String.format("market://details?id=%s", Arrays.copyOf(new Object[]{uri2.getPackage()}, 1))));
                        data.getClass();
                        Context context2 = webView.getContext();
                        context2.getClass();
                        if (data.resolveActivity(context2.getPackageManager()) != null) {
                            data.addCategory("android.intent.category.BROWSABLE");
                            data.setComponent(null);
                            data.setSelector(null);
                            webView.getContext().startActivity(data);
                        }
                    }
                }
                if (resolveInfoResolveActivity == null) {
                    try {
                        webView.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                    } catch (ActivityNotFoundException unused3) {
                        Toast.makeText(webView.getContext(), "A problem occurred and " + str + " could not be opened.", 1);
                    }
                }
            } catch (URISyntaxException unused4) {
            }
        }
        return true;
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        webView.getClass();
        str.getClass();
        return null;
    }
}
