package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.LocaleList;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import io.embrace.android.embracesdk.internal.instrumentation.bytecode.WebViewClientBytecodeEntrypoint;
import io.ktor.sse.ServerSentEventKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.text.c;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class pk30 extends WebViewClient {
    public static final pk30 a = new pk30();
    public static volatile gj30 b;
    public static String c;

    public static void a(Context context, String str) {
        Object fctVar;
        Intent intentAddFlags = new Intent("android.intent.action.VIEW", Uri.parse(str)).addFlags(268435456);
        intentAddFlags.getClass();
        try {
            ect ectVar = gct.c;
            context.startActivity(intentAddFlags);
            fctVar = Unit.a;
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        Throwable thB = gct.b(fctVar);
        if (thB != null) {
            si30 si30Var = si30.a;
            si30.c(u.k("[SprigWebView] <---- No browser available for: ", str, " (", thB.getMessage(), ")"), ezw.WARNING, 0, 4);
        }
    }

    public static void b(String str, Activity activity, Function0 function0) {
        Object fctVar;
        if (!c.t(str, "https://", true) && !c.t(str, "http://", true)) {
            si30 si30Var = si30.a;
            si30.c("[SprigWebView] <---- Refusing to open a non-web URL: ".concat(str), ezw.WARNING, 0, 4);
            function0.invoke();
            return;
        }
        if (activity == null) {
            pi30 pi30Var = pi30.b;
            activity = pi30.m();
        }
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            activity = null;
        }
        if (activity == null) {
            si30 si30Var2 = si30.a;
            si30.c("[SprigWebView] <---- No usable activity for the in-app browser: ".concat(str), ezw.WARNING, 0, 4);
            function0.invoke();
            return;
        }
        if (!hj30.N(str)) {
            si30 si30Var3 = si30.a;
            si30.c(d6e.B("[SprigWebView] <---- Cleartext is not permitted for ", str, "; opening it externally."), null, 0, 6);
            a(activity, str);
            function0.invoke();
            return;
        }
        c(null, false);
        si30 si30Var4 = si30.a;
        si30.c("[SprigWebView] <---- Opening link in in-app browser: ".concat(str), null, 0, 6);
        gj30 gj30Var = new gj30(activity, str);
        gj30Var.E = new ge(gj30Var, function0, (byte) 23);
        b = gj30Var;
        try {
            ect ectVar = gct.c;
            gj30Var.j();
            fctVar = Unit.a;
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        Throwable thB = gct.b(fctVar);
        if (thB != null) {
            si30 si30Var5 = si30.a;
            si30.c(rr4.l("[SprigWebView] <---- The in-app browser could not be shown: ", thB.getMessage()), ezw.WARNING, 0, 4);
            if (b == gj30Var) {
                b = null;
            }
            gj30Var.E = null;
            ai3 ai3Var = gj30Var.c;
            if (ai3Var != null) {
                ai3Var.dismiss();
            }
            function0.invoke();
        }
    }

    public static void c(Activity activity, boolean z) {
        gj30 gj30Var = b;
        if (gj30Var == null) {
            return;
        }
        if (activity == null || gj30Var.a == activity) {
            b = null;
            c = z ? gj30Var.h() : null;
            gj30Var.E = null;
            ai3 ai3Var = gj30Var.c;
            if (ai3Var != null) {
                ai3Var.dismiss();
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        Object obj;
        Object obj2;
        super.onPageFinished(webView, str);
        nl30 nl30Var = webView instanceof nl30 ? (nl30) webView : null;
        if (nl30Var != null) {
            si30 si30Var = si30.a;
            si30.c("[SprigWebView][onPageFinished] ----> Ready. Making JS call configure() in WebSDK.", null, 0, 6);
            String strX = zti.X(nl30Var.getEnvironment());
            Map map = nl30Var.d;
            String str2 = nl30Var.getContext().getPackageManager().getPackageInfo(nl30Var.getContext().getPackageName(), 0).versionName;
            if (str2 == null) {
                str2 = "Unknown";
            }
            String str3 = Build.VERSION.RELEASE;
            String str4 = str3 != null ? str3 : "Unknown";
            String strValueOf = String.valueOf(Build.VERSION.SDK_INT);
            Pair pair = new Pair("userleap-platform", "android");
            Pair pair2 = new Pair("x-ul-mobile-user-agent", u.p(rr4.w("UserLeap/android;Version=2.30.2;OSVersion=", str4, ";OSAPILevel=", strValueOf, "AppVersion="), str2, ";"));
            Pair pair3 = new Pair("x-ul-mobile-sdk-version", "2.30.2");
            Pair pair4 = new Pair("x-ul-app-version", str2);
            Pair pair5 = new Pair("x-ul-os-version", str4);
            Pair pair6 = new Pair("x-ul-os-api-level", strValueOf);
            Pair pair7 = new Pair("x-ul-environment", nl30Var.c);
            x7j x7jVar = x7j.b;
            LinkedHashMap linkedHashMapF = sjk.f(pair, pair2, pair3, pair4, pair5, pair6, pair7, new Pair("accept-language", LocaleList.getDefault().toLanguageTags()));
            if (map != null && (obj2 = map.get("x-ul-installation-method")) != null) {
            }
            if (map != null && (obj = map.get("x-ul-package-version")) != null) {
            }
            si30.c("Gathered mobile headers for server: " + linkedHashMapF, null, 0, 6);
            String string = new JSONObject(linkedHashMapF).toString();
            string.getClass();
            nl30Var.a(u.k("configure(", strX, ", ", zti.X(string), ");"), null);
            Unit unit = Unit.a;
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        WebViewClientBytecodeEntrypoint.onPageStarted(str);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        si30 si30Var = si30.a;
        si30.c("[SprigWebView][onReceivedError] ----> " + (webResourceRequest != null ? webResourceRequest.getUrl() : null) + ServerSentEventKt.SPACE + (webResourceError != null ? Integer.valueOf(webResourceError.getErrorCode()) : null) + ": " + ((Object) (webResourceError != null ? webResourceError.getDescription() : null)), ezw.ERROR, 0, 4);
        super.onReceivedError(webView, webResourceRequest, webResourceError);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        si30 si30Var = si30.a;
        si30.c("[SprigWebView][onReceivedHttpError] ----> " + (webResourceRequest != null ? webResourceRequest.getUrl() : null) + ServerSentEventKt.SPACE + (webResourceResponse != null ? Integer.valueOf(webResourceResponse.getStatusCode()) : null) + ": " + (webResourceResponse != null ? webResourceResponse.getReasonPhrase() : null), ezw.ERROR, 0, 4);
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        si30 si30Var = si30.a;
        si30.c("[SprigWebView][onRenderProcessGone] ----> detail: " + renderProcessGoneDetail, ezw.WARNING, 0, 4);
        zk30.b.y();
        return true;
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        String method = webResourceRequest != null ? webResourceRequest.getMethod() : null;
        if (method == null) {
            return super.shouldInterceptRequest(webView, webResourceRequest);
        }
        String string = webResourceRequest.getUrl().toString();
        string.getClass();
        if (!method.equalsIgnoreCase("OPTIONS")) {
            si30 si30Var = si30.a;
            si30.c(u.j("[SprigWebView] <---- ", string, ", method=", method), null, 0, 6);
        }
        return super.shouldInterceptRequest(webView, webResourceRequest);
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        webView.getClass();
        if (str == null || !(c.t(str, "https://", true) || c.t(str, "http://", true))) {
            return false;
        }
        si30 si30Var = si30.a;
        si30.c("[SprigWebView] <---- Opening external link: ".concat(str), null, 0, 6);
        Context context = webView.getContext();
        context.getClass();
        a(context, str);
        return true;
    }
}
