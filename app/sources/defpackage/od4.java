package defpackage;

import android.app.ProgressDialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Bundle;
import android.os.Message;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.webkit.ClientCertRequest;
import android.webkit.HttpAuthHandler;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SafeBrowsingResponse;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import co.datadome.sdk.ChallengeActivity;
import co.datadome.sdk.DataDomeUtils;
import co.datadome.sdk.DataDomeWebView;
import com.facebook.FacebookDialogException;
import com.facebook.FacebookRequestError;
import com.facebook.FacebookServiceException;
import com.google.android.gms.internal.ads.zzaud;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import io.embrace.android.embracesdk.internal.instrumentation.bytecode.WebViewClientBytecodeEntrypoint;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class od4 extends WebViewClient {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ od4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.webkit.WebViewClient
    public void doUpdateVisitedHistory(WebView webView, String str, boolean z) {
        switch (this.a) {
            case 1:
                super.doUpdateVisitedHistory(webView, str, z);
                WebViewClient webViewClient = ((DataDomeWebView) this.b).c;
                if (webViewClient != null) {
                    webViewClient.doUpdateVisitedHistory(webView, str, z);
                }
                break;
            default:
                super.doUpdateVisitedHistory(webView, str, z);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onFormResubmission(WebView webView, Message message, Message message2) {
        Unit unit;
        switch (this.a) {
            case 1:
                WebViewClient webViewClient = ((DataDomeWebView) this.b).c;
                if (webViewClient != null) {
                    webViewClient.onFormResubmission(webView, message, message2);
                    unit = Unit.a;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    super.onFormResubmission(webView, message, message2);
                }
                break;
            default:
                super.onFormResubmission(webView, message, message2);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView webView, String str) {
        switch (this.a) {
            case 1:
                super.onLoadResource(webView, str);
                WebViewClient webViewClient = ((DataDomeWebView) this.b).c;
                if (webViewClient != null) {
                    webViewClient.onLoadResource(webView, str);
                }
                break;
            default:
                super.onLoadResource(webView, str);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageCommitVisible(WebView webView, String str) {
        switch (this.a) {
            case 1:
                super.onPageCommitVisible(webView, str);
                WebViewClient webViewClient = ((DataDomeWebView) this.b).c;
                if (webViewClient != null) {
                    webViewClient.onPageCommitVisible(webView, str);
                }
                break;
            default:
                super.onPageCommitVisible(webView, str);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        ProgressDialog progressDialog;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                super.onPageFinished(webView, str);
                ChallengeActivity challengeActivity = (ChallengeActivity) obj;
                dgh[] dghVarArr = ChallengeActivity.n;
                challengeActivity.l.setValue(challengeActivity, ChallengeActivity.n[0], Boolean.FALSE);
                Intent intent = new Intent();
                intent.setAction("co.datadome.sdk.CAPTCHA_RESULT");
                if (!challengeActivity.f) {
                    intent.putExtra("captcha_result", 1);
                    g7.j(challengeActivity).s(intent);
                }
                break;
            case 1:
                str.getClass();
                super.onPageFinished(webView, str);
                DataDomeWebView dataDomeWebView = (DataDomeWebView) obj;
                WebViewClient webViewClient = dataDomeWebView.c;
                if (webViewClient != null) {
                    webViewClient.onPageFinished(webView, str);
                }
                dataDomeWebView.e(str);
                dataDomeWebView.d = false;
                break;
            case 2:
                webView.getClass();
                str.getClass();
                super.onPageFinished(webView, str);
                m030 m030Var = (m030) obj;
                if (!m030Var.k && (progressDialog = m030Var.f) != null) {
                    progressDialog.dismiss();
                }
                FrameLayout frameLayout = m030Var.h;
                if (frameLayout != null) {
                    frameLayout.setBackgroundColor(0);
                }
                l030 l030Var = m030Var.e;
                if (l030Var != null) {
                    l030Var.setVisibility(0);
                }
                ImageView imageView = m030Var.g;
                if (imageView != null) {
                    imageView.setVisibility(0);
                }
                m030Var.l = true;
                break;
            default:
                super.onPageFinished(webView, str);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        ProgressDialog progressDialog;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                WebViewClientBytecodeEntrypoint.onPageStarted(str);
                super.onPageStarted(webView, str, bitmap);
                ChallengeActivity challengeActivity = (ChallengeActivity) obj;
                dgh[] dghVarArr = ChallengeActivity.n;
                challengeActivity.l.setValue(challengeActivity, ChallengeActivity.n[0], Boolean.TRUE);
                break;
            case 1:
                WebViewClientBytecodeEntrypoint.onPageStarted(str);
                str.getClass();
                super.onPageStarted(webView, str, bitmap);
                WebViewClient webViewClient = ((DataDomeWebView) obj).c;
                if (webViewClient != null) {
                    webViewClient.onPageStarted(webView, str, bitmap);
                }
                break;
            case 2:
                WebViewClientBytecodeEntrypoint.onPageStarted(str);
                webView.getClass();
                str.getClass();
                Intrinsics.j(str, "Webview loading URL: ");
                y8c y8cVar = y8c.a;
                super.onPageStarted(webView, str, bitmap);
                m030 m030Var = (m030) obj;
                if (!m030Var.k && (progressDialog = m030Var.f) != null) {
                    progressDialog.show();
                    break;
                }
                break;
            case 3:
                super.onPageStarted(webView, str, bitmap);
                WebViewClientBytecodeEntrypoint.onPageStarted(str);
                break;
            default:
                super.onPageStarted(webView, str, bitmap);
                WebViewClientBytecodeEntrypoint.onPageStarted(str);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedClientCertRequest(WebView webView, ClientCertRequest clientCertRequest) {
        Unit unit;
        switch (this.a) {
            case 1:
                WebViewClient webViewClient = ((DataDomeWebView) this.b).c;
                if (webViewClient != null) {
                    webViewClient.onReceivedClientCertRequest(webView, clientCertRequest);
                    unit = Unit.a;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    super.onReceivedClientCertRequest(webView, clientCertRequest);
                }
                break;
            default:
                super.onReceivedClientCertRequest(webView, clientCertRequest);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                super.onReceivedError(webView, webResourceRequest, webResourceError);
                if (webResourceError != null) {
                    int errorCode = webResourceError.getErrorCode();
                    String str = (String) ChallengeActivity.o.get(Integer.valueOf(errorCode));
                    if (str != null) {
                        Log.e("DataDome", "Get Webview error (" + errorCode + "): " + str + ". Dismiss challenge");
                    }
                }
                break;
            case 1:
                super.onReceivedError(webView, webResourceRequest, webResourceError);
                WebViewClient webViewClient = ((DataDomeWebView) obj).c;
                if (webViewClient != null) {
                    webViewClient.onReceivedError(webView, webResourceRequest, webResourceError);
                }
                break;
            case 2:
            case 3:
            default:
                super.onReceivedError(webView, webResourceRequest, webResourceError);
                break;
            case 4:
                k370 k370Var = (k370) obj;
                eg40 eg40Var = k370Var.h;
                if (eg40Var != null) {
                    try {
                        eg40Var.l(qq50.e(1, null, null));
                    } catch (RemoteException e) {
                        zvz.Y("#007 Could not call remote method.", e);
                    }
                }
                eg40 eg40Var2 = k370Var.h;
                if (eg40Var2 != null) {
                    try {
                        eg40Var2.v(0);
                    } catch (RemoteException e2) {
                        zvz.Y("#007 Could not call remote method.", e2);
                        return;
                    }
                }
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
        Unit unit;
        switch (this.a) {
            case 1:
                WebViewClient webViewClient = ((DataDomeWebView) this.b).c;
                if (webViewClient != null) {
                    webViewClient.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
                    unit = Unit.a;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    super.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
                }
                break;
            default:
                super.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        switch (this.a) {
            case 1:
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                WebViewClient webViewClient = ((DataDomeWebView) this.b).c;
                if (webViewClient != null) {
                    webViewClient.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                }
                break;
            default:
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedLoginRequest(WebView webView, String str, String str2, String str3) {
        switch (this.a) {
            case 1:
                super.onReceivedLoginRequest(webView, str, str2, str3);
                WebViewClient webViewClient = ((DataDomeWebView) this.b).c;
                if (webViewClient != null) {
                    webViewClient.onReceivedLoginRequest(webView, str, str2, str3);
                }
                break;
            default:
                super.onReceivedLoginRequest(webView, str, str2, str3);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        byte b = this.a;
        Unit unit = null;
        Object obj = this.b;
        switch (b) {
            case 1:
                WebViewClient webViewClient = ((DataDomeWebView) obj).c;
                if (webViewClient != null) {
                    webViewClient.onReceivedSslError(webView, sslErrorHandler, sslError);
                    unit = Unit.a;
                }
                if (unit == null) {
                    super.onReceivedSslError(webView, sslErrorHandler, sslError);
                }
                break;
            case 2:
                webView.getClass();
                sslErrorHandler.getClass();
                sslError.getClass();
                super.onReceivedSslError(webView, sslErrorHandler, sslError);
                sslErrorHandler.cancel();
                ((m030) obj).e(new FacebookDialogException(null, -11, null));
                break;
            default:
                super.onReceivedSslError(webView, sslErrorHandler, sslError);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                WebViewClient webViewClient = ((DataDomeWebView) obj).c;
                return webViewClient != null ? webViewClient.onRenderProcessGone(webView, renderProcessGoneDetail) : super.onRenderProcessGone(webView, renderProcessGoneDetail);
            case 2:
            default:
                return super.onRenderProcessGone(webView, renderProcessGoneDetail);
            case 3:
                Log.w("NativeBridge", "WebView renderer gone: " + renderProcessGoneDetail.toString() + "for WebView: " + String.valueOf(webView));
                xu50 xu50Var = (xu50) obj;
                if (xu50Var.a() == webView) {
                    Log.w("NativeBridge", "Deallocating the Native bridge as it is unusable. No further events will be generated for this session.");
                    xu50Var.b = new xv20((Object) null);
                }
                webView.destroy();
                return true;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onSafeBrowsingHit(WebView webView, WebResourceRequest webResourceRequest, int i, SafeBrowsingResponse safeBrowsingResponse) {
        Unit unit;
        switch (this.a) {
            case 1:
                WebViewClient webViewClient = ((DataDomeWebView) this.b).c;
                if (webViewClient != null) {
                    webViewClient.onSafeBrowsingHit(webView, webResourceRequest, i, safeBrowsingResponse);
                    unit = Unit.a;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    super.onSafeBrowsingHit(webView, webResourceRequest, i, safeBrowsingResponse);
                }
                break;
            default:
                super.onSafeBrowsingHit(webView, webResourceRequest, i, safeBrowsingResponse);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onScaleChanged(WebView webView, float f, float f2) {
        switch (this.a) {
            case 1:
                super.onScaleChanged(webView, f, f2);
                WebViewClient webViewClient = ((DataDomeWebView) this.b).c;
                if (webViewClient != null) {
                    webViewClient.onScaleChanged(webView, f, f2);
                }
                break;
            default:
                super.onScaleChanged(webView, f, f2);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onTooManyRedirects(WebView webView, Message message, Message message2) {
        Unit unit;
        switch (this.a) {
            case 1:
                WebViewClient webViewClient = ((DataDomeWebView) this.b).c;
                if (webViewClient != null) {
                    webViewClient.onTooManyRedirects(webView, message, message2);
                    unit = Unit.a;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    super.onTooManyRedirects(webView, message, message2);
                }
                break;
            default:
                super.onTooManyRedirects(webView, message, message2);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onUnhandledKeyEvent(WebView webView, KeyEvent keyEvent) {
        switch (this.a) {
            case 1:
                super.onUnhandledKeyEvent(webView, keyEvent);
                WebViewClient webViewClient = ((DataDomeWebView) this.b).c;
                if (webViewClient != null) {
                    webViewClient.onUnhandledKeyEvent(webView, keyEvent);
                }
                break;
            default:
                super.onUnhandledKeyEvent(webView, keyEvent);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        WebResourceResponse webResourceResponseShouldInterceptRequest;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ChallengeActivity challengeActivity = (ChallengeActivity) obj;
                webView.getClass();
                webResourceRequest.getClass();
                Map<String, String> requestHeaders = webResourceRequest.getRequestHeaders();
                if (requestHeaders == null) {
                    requestHeaders = new LinkedHashMap<>();
                }
                String str = requestHeaders.get("Accept");
                String str2 = "";
                if (str == null) {
                    str = "";
                }
                if (StringsKt.L(str, "text/html", false)) {
                    String string = webResourceRequest.getUrl().toString();
                    string.getClass();
                    if (c.t(string, "http://", false) || c.t(string, "https://", false)) {
                        try {
                            m6t m6tVar = new m6t();
                            m6tVar.h(string);
                            for (Map.Entry<String, String> entry : requestHeaders.entrySet()) {
                                String key = entry.getKey();
                                String value = entry.getValue();
                                if (value != null) {
                                    m6tVar.a(key, value);
                                }
                            }
                            String str3 = challengeActivity.j;
                            if (str3 != null) {
                                str2 = str3;
                            }
                            m6tVar.e("Accept-Language", str2);
                            kbt kbtVarExecute = FirebasePerfOkHttpClient.execute(challengeActivity.k.newCall(m6tVar.b()));
                            pbt pbtVar = kbtVarExecute.h;
                            vkf vkfVar = kbtVarExecute.g;
                            if (pbtVar == null) {
                                return super.shouldInterceptRequest(webView, webResourceRequest);
                            }
                            String strF = vkfVar.f("Content-Type");
                            String str4 = null;
                            if (strF == null) {
                                strF = null;
                            }
                            String strN0 = strF != null ? StringsKt.n0(strF, ";") : "text/html";
                            String strF2 = vkfVar.f("Content-Encoding");
                            if (strF2 != null) {
                                str4 = strF2;
                            }
                            return new WebResourceResponse(strN0, str4, pbtVar.byteStream());
                        } catch (Exception e) {
                            Log.w("DataDome", "Failed to intercept WebView request", e);
                        }
                    }
                }
                return super.shouldInterceptRequest(webView, webResourceRequest);
            case 1:
                WebViewClient webViewClient = ((DataDomeWebView) obj).c;
                return (webViewClient == null || (webResourceResponseShouldInterceptRequest = webViewClient.shouldInterceptRequest(webView, webResourceRequest)) == null) ? super.shouldInterceptRequest(webView, webResourceRequest) : webResourceResponseShouldInterceptRequest;
            default:
                return super.shouldInterceptRequest(webView, webResourceRequest);
        }
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideKeyEvent(WebView webView, KeyEvent keyEvent) {
        switch (this.a) {
            case 1:
                WebViewClient webViewClient = ((DataDomeWebView) this.b).c;
                return webViewClient != null ? webViewClient.shouldOverrideKeyEvent(webView, keyEvent) : super.shouldOverrideKeyEvent(webView, keyEvent);
            default:
                return super.shouldOverrideKeyEvent(webView, keyEvent);
        }
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        int i;
        byte b = this.a;
        int iN = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                webView.getClass();
                str.getClass();
                ChallengeActivity challengeActivity = (ChallengeActivity) obj;
                if (DataDomeUtils.isNullOrEmpty(challengeActivity.j).booleanValue()) {
                    return super.shouldOverrideUrlLoading(webView, str);
                }
                HashMap map = new HashMap();
                map.put("Accept-Language", challengeActivity.j);
                webView.loadUrl(str, map);
                return true;
            case 1:
                DataDomeWebView dataDomeWebView = (DataDomeWebView) obj;
                dataDomeWebView.d = true;
                WebViewClient webViewClient = dataDomeWebView.c;
                return webViewClient != null ? webViewClient.shouldOverrideUrlLoading(webView, str) : super.shouldOverrideUrlLoading(webView, str);
            case 2:
                m030 m030Var = (m030) obj;
                webView.getClass();
                str.getClass();
                Intrinsics.j(str, "Redirect URL: ");
                y8c y8cVar = y8c.a;
                Uri uri = Uri.parse(str);
                boolean z = uri.getPath() != null && Pattern.matches("^/(v\\d+\\.\\d+/)??dialog/.*", uri.getPath());
                if (!c.t(str, m030Var.c, false)) {
                    if (c.t(str, "fbconnect://cancel", false)) {
                        m030Var.cancel();
                    } else {
                        if (z || StringsKt.L(str, "touch", false)) {
                            return false;
                        }
                        try {
                            m030Var.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                        } catch (ActivityNotFoundException unused) {
                            return false;
                        }
                    }
                    break;
                } else {
                    Bundle bundleC = m030Var.c(str);
                    String string = bundleC.getString("error");
                    if (string == null) {
                        string = bundleC.getString("error_type");
                    }
                    String string2 = bundleC.getString("error_msg");
                    if (string2 == null) {
                        string2 = bundleC.getString("error_message");
                    }
                    if (string2 == null) {
                        string2 = bundleC.getString("error_description");
                    }
                    String string3 = bundleC.getString("error_code");
                    if (string3 == null || bb20.c0(string3)) {
                        i = -1;
                    } else {
                        try {
                            i = Integer.parseInt(string3);
                        } catch (NumberFormatException unused2) {
                            i = -1;
                        }
                    }
                    if (bb20.c0(string) && bb20.c0(string2) && i == -1) {
                        h030 h030Var = m030Var.d;
                        if (h030Var != null && !m030Var.j) {
                            m030Var.j = true;
                            h030Var.h(bundleC, null);
                            m030Var.dismiss();
                        }
                    } else if ((string == null || !(string.equals("access_denied") || string.equals("OAuthAccessDeniedException"))) && i != 4201) {
                        m030Var.e(new FacebookServiceException(new FacebookRequestError(i, string, string2), string2));
                    } else {
                        m030Var.cancel();
                    }
                    break;
                }
                return true;
            case 3:
            default:
                return super.shouldOverrideUrlLoading(webView, str);
            case 4:
                k370 k370Var = (k370) obj;
                Context context = k370Var.e;
                if (str.startsWith(k370Var.q())) {
                    return false;
                }
                if (!str.startsWith("gmsg://noAdLoaded")) {
                    if (str.startsWith("gmsg://scriptLoadFailed")) {
                        eg40 eg40Var = k370Var.h;
                        if (eg40Var != null) {
                            try {
                                eg40Var.l(qq50.e(1, null, null));
                            } catch (RemoteException e) {
                                zvz.Y("#007 Could not call remote method.", e);
                            }
                        }
                        eg40 eg40Var2 = k370Var.h;
                        if (eg40Var2 != null) {
                            try {
                                eg40Var2.v(0);
                            } catch (RemoteException e2) {
                                zvz.Y("#007 Could not call remote method.", e2);
                            }
                        }
                        k370Var.b4(0);
                    } else if (str.startsWith("gmsg://adResized")) {
                        eg40 eg40Var3 = k370Var.h;
                        if (eg40Var3 != null) {
                            try {
                                eg40Var3.e();
                            } catch (RemoteException e3) {
                                zvz.Y("#007 Could not call remote method.", e3);
                            }
                        }
                        String queryParameter = Uri.parse(str).getQueryParameter("height");
                        if (!TextUtils.isEmpty(queryParameter)) {
                            try {
                                sp50 sp50Var = ua40.f.a;
                                iN = sp50.n(Integer.parseInt(queryParameter), context);
                                break;
                            } catch (NumberFormatException unused3) {
                            }
                        }
                        k370Var.b4(iN);
                    } else if (!str.startsWith("gmsg://")) {
                        eg40 eg40Var4 = k370Var.h;
                        if (eg40Var4 != null) {
                            try {
                                eg40Var4.p();
                                k370Var.h.h();
                            } catch (RemoteException e4) {
                                zvz.Y("#007 Could not call remote method.", e4);
                            }
                        }
                        if (k370Var.i != null) {
                            Uri uriA = Uri.parse(str);
                            try {
                                uriA = k370Var.i.a(uriA, context, null, null);
                            } catch (zzaud e5) {
                                zvz.X("Unable to process ad data", e5);
                            }
                            str = uriA.toString();
                        }
                        Intent intent = new Intent("android.intent.action.VIEW");
                        intent.setData(Uri.parse(str));
                        context.startActivity(intent);
                    }
                    break;
                } else {
                    eg40 eg40Var5 = k370Var.h;
                    if (eg40Var5 != null) {
                        try {
                            eg40Var5.l(qq50.e(3, null, null));
                        } catch (RemoteException e6) {
                            zvz.Y("#007 Could not call remote method.", e6);
                        }
                    }
                    eg40 eg40Var6 = k370Var.h;
                    if (eg40Var6 != null) {
                        try {
                            eg40Var6.v(3);
                        } catch (RemoteException e7) {
                            zvz.Y("#007 Could not call remote method.", e7);
                        }
                    }
                    k370Var.b4(0);
                    break;
                }
                return true;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                super.onReceivedError(webView, i, str, str2);
                WebViewClient webViewClient = ((DataDomeWebView) obj).c;
                if (webViewClient != null) {
                    webViewClient.onReceivedError(webView, i, str, str2);
                }
                break;
            case 2:
                webView.getClass();
                str.getClass();
                str2.getClass();
                super.onReceivedError(webView, i, str, str2);
                ((m030) obj).e(new FacebookDialogException(str, i, str2));
                break;
            default:
                super.onReceivedError(webView, i, str, str2);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        WebResourceResponse webResourceResponseShouldInterceptRequest;
        switch (this.a) {
            case 1:
                WebViewClient webViewClient = ((DataDomeWebView) this.b).c;
                return (webViewClient == null || (webResourceResponseShouldInterceptRequest = webViewClient.shouldInterceptRequest(webView, str)) == null) ? super.shouldInterceptRequest(webView, str) : webResourceResponseShouldInterceptRequest;
            default:
                return super.shouldInterceptRequest(webView, str);
        }
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                webView.getClass();
                webResourceRequest.getClass();
                ChallengeActivity challengeActivity = (ChallengeActivity) obj;
                if (DataDomeUtils.isNullOrEmpty(challengeActivity.j).booleanValue()) {
                    return super.shouldOverrideUrlLoading(webView, webResourceRequest);
                }
                Map<String, String> requestHeaders = webResourceRequest.getRequestHeaders();
                if (requestHeaders == null) {
                    requestHeaders = new LinkedHashMap<>();
                }
                requestHeaders.put("Accept-Language", challengeActivity.j);
                webView.loadUrl(webResourceRequest.getUrl().toString(), requestHeaders);
                return true;
            case 1:
                DataDomeWebView dataDomeWebView = (DataDomeWebView) obj;
                dataDomeWebView.d = true;
                WebViewClient webViewClient = dataDomeWebView.c;
                return webViewClient != null ? webViewClient.shouldOverrideUrlLoading(webView, webResourceRequest) : super.shouldOverrideUrlLoading(webView, webResourceRequest);
            default:
                return super.shouldOverrideUrlLoading(webView, webResourceRequest);
        }
    }
}
