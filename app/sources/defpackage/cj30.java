package defpackage;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.os.Message;
import android.view.View;
import android.view.WindowManager;
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebStorage;
import android.webkit.WebView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import ch.qos.logback.core.util.FileSize;
import io.ktor.sse.ServerSentEventKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class cj30 extends WebChromeClient {
    public final /* synthetic */ byte a = 0;
    public final Object b;

    public cj30(gj30 gj30Var) {
        this.b = gj30Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Context b(WebView webView) {
        if (!(webView instanceof gt40)) {
            return webView.getContext();
        }
        gt40 gt40Var = (gt40) webView;
        Activity activityE = gt40Var.e();
        return activityE != null ? activityE : gt40Var.getContext();
    }

    public boolean a(Context context, String str, String str2, String str3, String str4, JsResult jsResult, JsPromptResult jsPromptResult, boolean z) {
        v740 v740Var;
        byte b = 1;
        try {
            wt40 wt40Var = ((pt40) this.b).b.o;
            if (wt40Var != null && (v740Var = wt40Var.x) != null && v740Var != null && !v740Var.b()) {
                v740Var.a("window." + str + "('" + str3 + "')");
                return false;
            }
            m170 m170Var = g470.A.c;
            AlertDialog.Builder builderJ = m170.j(context);
            builderJ.setTitle(str2);
            if (!z) {
                builderJ.setMessage(str3).setPositiveButton(R.string.ok, new et40(jsResult, (byte) 1)).setNegativeButton(R.string.cancel, new et40(jsResult, (byte) 0)).setOnCancelListener(new z040(jsResult, b)).create().show();
                return true;
            }
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            TextView textView = new TextView(context);
            textView.setText(str3);
            EditText editText = new EditText(context);
            editText.setText(str4);
            linearLayout.addView(textView);
            linearLayout.addView(editText);
            builderJ.setView(linearLayout).setPositiveButton(R.string.ok, new wv30(jsPromptResult, editText, b)).setNegativeButton(R.string.cancel, new umi(jsPromptResult, (byte) 5)).setOnCancelListener(new z040(jsPromptResult, (byte) 2)).create().show();
            return true;
        } catch (WindowManager.BadTokenException e) {
            zvz.X("Fail to display Dialog.", e);
            return true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.webkit.WebChromeClient
    public void onCloseWindow(WebView webView) {
        switch (this.a) {
            case 1:
                if (!(webView instanceof gt40)) {
                    zvz.W("Tried to close a WebView that wasn't an AdWebView.");
                } else {
                    eu30 eu30VarA0 = ((gt40) webView).a0();
                    if (eu30VarA0 != null) {
                        eu30VarA0.n();
                    } else {
                        zvz.W("Tried to close an AdWebView not associated with an overlay.");
                    }
                }
                break;
            default:
                super.onCloseWindow(webView);
                break;
        }
    }

    @Override // android.webkit.WebChromeClient
    public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        switch (this.a) {
            case 1:
                String strMessage = consoleMessage.message();
                String strSourceId = consoleMessage.sourceId();
                String strQ = d6e.q(rr4.w("JS: ", strMessage, " (", strSourceId, ServerSentEventKt.COLON), ")", consoleMessage.lineNumber());
                if (!strQ.contains("Application Cache")) {
                    int i = ft40.a[consoleMessage.messageLevel().ordinal()];
                    if (i == 1) {
                        zvz.T(strQ);
                    } else if (i == 2) {
                        zvz.W(strQ);
                    } else if (i == 3 || i == 4 || i != 5) {
                        zvz.V(strQ);
                    } else {
                        zvz.R(strQ);
                    }
                }
                break;
        }
        return super.onConsoleMessage(consoleMessage);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                gj30 gj30Var = (gj30) obj;
                Object obj2 = message != null ? message.obj : null;
                WebView.WebViewTransport webViewTransport = obj2 instanceof WebView.WebViewTransport ? (WebView.WebViewTransport) obj2 : null;
                byte b2 = 0;
                if (webViewTransport == null) {
                    return false;
                }
                WebView webView2 = new WebView(gj30Var.a);
                webView2.setWebViewClient(new bj30(gj30Var, b2));
                webViewTransport.setWebView(webView2);
                message.sendToTarget();
                return true;
            default:
                WebView.WebViewTransport webViewTransport2 = (WebView.WebViewTransport) message.obj;
                WebView webView3 = new WebView(webView.getContext());
                wt40 wt40Var = ((pt40) obj).b.o;
                if (wt40Var != null) {
                    webView3.setWebViewClient(wt40Var);
                }
                webViewTransport2.setWebView(webView3);
                message.sendToTarget();
                return true;
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onExceededDatabaseQuota(String str, String str2, long j, long j2, long j3, WebStorage.QuotaUpdater quotaUpdater) {
        switch (this.a) {
            case 1:
                long j4 = 5242880 - j3;
                if (j4 > 0) {
                    if (j == 0) {
                        if (j2 > j4 || j2 > FileSize.MB_COEFFICIENT) {
                            j2 = 0;
                        }
                    } else if (j2 == 0) {
                        j2 = Math.min(Math.min(131072L, j4) + j, FileSize.MB_COEFFICIENT);
                    } else {
                        if (j2 <= Math.min(FileSize.MB_COEFFICIENT - j, j4)) {
                            j += j2;
                        }
                        j2 = j;
                    }
                    quotaUpdater.updateQuota(j2);
                } else {
                    quotaUpdater.updateQuota(j);
                }
                break;
            default:
                super.onExceededDatabaseQuota(str, str2, j, j2, j3, quotaUpdater);
                break;
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        switch (this.a) {
            case 1:
                pt40 pt40Var = (pt40) this.b;
                if (callback != null) {
                    m170 m170Var = g470.A.c;
                    boolean z = m170.b(pt40Var.getContext(), "android.permission.ACCESS_FINE_LOCATION") || m170.b(pt40Var.getContext(), "android.permission.ACCESS_COARSE_LOCATION");
                    qa40 qa40Var = xa40.Lc;
                    qb40 qb40Var = qb40.d;
                    if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
                        callback.invoke(str, false, true);
                    } else {
                        callback.invoke(str, z, true);
                    }
                    if (((Boolean) qb40Var.c.a(xa40.Mc)).booleanValue()) {
                        zvz.R("AdWebChromeClient.onGeolocationPermissionsShowPrompt()");
                    }
                }
                break;
            default:
                super.onGeolocationPermissionsShowPrompt(str, callback);
                break;
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onHideCustomView() {
        switch (this.a) {
            case 1:
                eu30 eu30VarA0 = ((pt40) this.b).b.a0();
                if (eu30VarA0 != null) {
                    eu30VarA0.f();
                } else {
                    zvz.W("Could not get ad overlay when hiding custom view.");
                }
                break;
            default:
                super.onHideCustomView();
                break;
        }
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        switch (this.a) {
            case 1:
                return a(b(webView), "alert", str, str2, null, jsResult, null, false);
            default:
                return super.onJsAlert(webView, str, str2, jsResult);
        }
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsBeforeUnload(WebView webView, String str, String str2, JsResult jsResult) {
        switch (this.a) {
            case 1:
                return a(b(webView), "onBeforeUnload", str, str2, null, jsResult, null, false);
            default:
                return super.onJsBeforeUnload(webView, str, str2, jsResult);
        }
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        switch (this.a) {
            case 1:
                return a(b(webView), "confirm", str, str2, null, jsResult, null, false);
            default:
                return super.onJsConfirm(webView, str, str2, jsResult);
        }
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        switch (this.a) {
            case 1:
                return a(b(webView), "prompt", str, str2, str3, null, jsPromptResult, true);
            default:
                return super.onJsPrompt(webView, str, str2, str3, jsPromptResult);
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(WebView webView, int i) {
        switch (this.a) {
            case 0:
                super.onProgressChanged(webView, i);
                ((gj30) this.b).f(i);
                break;
            default:
                super.onProgressChanged(webView, i);
                break;
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onShowCustomView(View view, int i, WebChromeClient.CustomViewCallback customViewCallback) {
        switch (this.a) {
            case 1:
                eu30 eu30VarA0 = ((pt40) this.b).b.a0();
                if (eu30VarA0 != null) {
                    Activity activity = eu30VarA0.c;
                    FrameLayout frameLayout = new FrameLayout(activity);
                    eu30VarA0.i = frameLayout;
                    frameLayout.setBackgroundColor(-16777216);
                    eu30VarA0.i.addView(view, -1, -1);
                    activity.setContentView(eu30VarA0.i);
                    eu30VarA0.s = true;
                    eu30VarA0.j = customViewCallback;
                    eu30VarA0.h = true;
                    eu30VarA0.b4(i);
                } else {
                    zvz.W("Could not get ad overlay when showing custom view.");
                    customViewCallback.onCustomViewHidden();
                }
                break;
            default:
                super.onShowCustomView(view, i, customViewCallback);
                break;
        }
    }

    public cj30(pt40 pt40Var) {
        this.b = pt40Var;
    }

    @Override // android.webkit.WebChromeClient
    public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        switch (this.a) {
            case 1:
                onShowCustomView(view, -1, customViewCallback);
                break;
            default:
                super.onShowCustomView(view, customViewCallback);
                break;
        }
    }
}
