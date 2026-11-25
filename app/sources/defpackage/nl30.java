package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.util.DisplayMetrics;
import android.util.JsonReader;
import android.util.JsonToken;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import android.widget.LinearLayout;
import com.qazaqtour.qazaqtour.R;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.StringReader;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class nl30 extends WebView {
    public final dl30 b;
    public final String c;
    public final Map d;
    public jl30 e;
    public il30 f;

    public nl30(MutableContextWrapper mutableContextWrapper, String str, Map map, zk30 zk30Var) {
        dl30 dl30Var = new dl30();
        int color = mutableContextWrapper.getColor(R.color.userleap_transparent);
        str.getClass();
        zk30Var.getClass();
        super(mutableContextWrapper);
        this.b = dl30Var;
        this.d = map;
        kl30 kl30Var = new kl30(zk30Var, this, str);
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
        si30 si30Var = si30.a;
        si30.c("Initializing SprigWebView for environment ".concat(str), null, 0, 6);
        si30.c("Using mutable context " + mutableContextWrapper + " (" + mutableContextWrapper.getBaseContext() + ")", null, 1, 2);
        boolean z = mutableContextWrapper.getBaseContext() instanceof Activity;
        StringBuilder sb = new StringBuilder("Is activity: ");
        sb.append(z);
        si30.c(sb.toString(), null, 2, 2);
        setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        this.c = str;
        clearCache(true);
        WebView.setWebContentsDebuggingEnabled(false);
        getSettings().setSupportZoom(true);
        getSettings().setBuiltInZoomControls(false);
        getSettings().setDisplayZoomControls(false);
        setScrollbarFadingEnabled(true);
        getSettings().setJavaScriptEnabled(true);
        getSettings().setDomStorageEnabled(true);
        getSettings().setAllowFileAccess(false);
        getSettings().setAllowContentAccess(false);
        measure(100, 100);
        getSettings().setUseWideViewPort(true);
        getSettings().setLoadWithOverviewMode(true);
        addJavascriptInterface(kl30Var, "android_hook");
        setWebViewClient(pk30.a);
        try {
            InputStream inputStreamOpen = getContext().getAssets().open("snippet.html");
            inputStreamOpen.getClass();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, Charsets.UTF_8), 8192);
            try {
                String strA = doy.a(bufferedReader);
                bufferedReader.close();
                DisplayMetrics displayMetrics = getContext().getResources().getDisplayMetrics();
                int i = displayMetrics.heightPixels;
                float f = displayMetrics.density;
                zk30.b.getClass();
                int iT = i - zk30.t();
                Context context = getContext();
                context.getClass();
                int iH = iT - tsi.H(context);
                Context context2 = getContext();
                context2.getClass();
                int identifier = context2.getResources().getIdentifier("navigation_bar_height", "dimen", "android");
                String str2 = "<style>\n" + (".ul-conversational-ui {min-height: " + ((int) (((int) ((iH - ((identifier > 0 ? context2.getResources().getDimensionPixelSize(identifier) : 0) * 2)) * 0.95f)) / f)) + "px !important;}") + "\n</style>";
                loadDataWithBaseURL("file:///android_asset/", StringsKt.L(strA, "</body>", true) ? c.q(strA, "</body>", str2.concat("\n</body>"), false) : strA.concat(str2), "text/html", "utf-8", null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    vbh.o(bufferedReader, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            si30 si30Var2 = si30.a;
            si30.c(rr4.l("Failed to inject custom CSS into snippet.html: ", e.getMessage()), ezw.ERROR, 0, 4);
            loadUrl("file:///android_asset/snippet.html");
        }
        setBackgroundColor(color);
    }

    public final void a(final String str, final Function1 function1) {
        final jl30 jl30Var = this.e;
        final dl30 dl30Var = this.b;
        evaluateJavascript(str, new ValueCallback() { // from class: fl30
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                String str2 = str;
                dl30 dl30Var2 = dl30Var;
                dl30Var2.getClass();
                JsonReader jsonReader = new JsonReader(new StringReader((String) obj));
                jsonReader.setLenient(true);
                try {
                    try {
                        try {
                            JsonToken jsonTokenPeek = jsonReader.peek();
                            if (jsonTokenPeek != JsonToken.NULL && jsonTokenPeek == JsonToken.STRING) {
                                String strNextString = jsonReader.nextString();
                                strNextString.getClass();
                                Function1 function2 = function1;
                                if (function2 != null) {
                                    function2.invoke(strNextString);
                                }
                            }
                            jsonReader.close();
                        } catch (IOException e) {
                            String message = e.getMessage();
                            jl30 jl30Var2 = jl30Var;
                            dl30.g(dl30Var2, "Error evaluating javascript", null, ndx.c("\n                        Javascript was: " + str2 + ".\n                        Error message: " + message + ".\n                        Last console message: " + (jl30Var2 != null ? jl30Var2.c : null) + ".\n                        Last console message level: " + (jl30Var2 != null ? jl30Var2.b : null) + ".\n                    "), 26);
                            si30 si30Var = si30.a;
                            String message2 = e.getMessage();
                            StringBuilder sb = new StringBuilder("Error evaluating javascript: ");
                            sb.append(message2);
                            si30.c(sb.toString(), ezw.ERROR, 0, 4);
                            jsonReader.close();
                        }
                    } catch (Throwable th) {
                        try {
                            jsonReader.close();
                        } catch (IOException unused) {
                        }
                        throw th;
                    }
                } catch (IOException unused2) {
                }
            }
        });
    }

    public final void b() {
        si30 si30Var = si30.a;
        si30.c(d6e.B("Stopping any current ", nl30.class.getSimpleName(), " activity"), null, 0, 6);
        stopLoading();
    }

    public final void c(int i) {
        a(ndx.c("\n            (function(){\n                var el = document.querySelector('.ul-conversational-ui');\n                if(el){ el.style.setProperty('min-height','" + i + "px','important'); }\n            })();\n        "), null);
    }

    public final Map<String, Object> getConfiguration() {
        return this.d;
    }

    public final il30 getDismissOnPageChangeListener() {
        return this.f;
    }

    public final String getEnvironment() {
        return this.c;
    }

    public final jl30 getLastJSMessage$userleap_release() {
        return this.e;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        zk30.b.getClass();
        if (!zk30.w) {
            b();
        } else {
            si30 si30Var = si30.a;
            si30.c("Skipping WebView cleanup - config change in progress", null, 0, 6);
        }
    }

    public final void setDismissOnPageChangeListener(il30 il30Var) {
        this.f = il30Var;
    }

    public final void setLastJSMessage$userleap_release(jl30 jl30Var) {
        this.e = jl30Var;
    }

    public static /* synthetic */ void getLastJSMessage$userleap_release$annotations() {
    }
}
