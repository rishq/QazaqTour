package co.datadome.sdk;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.CookieManager;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.ProgressBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import co.datadome.sdk.internal.SDKTestingMode;
import com.qazaqtour.qazaqtour.R;
import defpackage.dgh;
import defpackage.g7;
import defpackage.gz3;
import defpackage.h7z;
import defpackage.i94;
import defpackage.ij30;
import defpackage.k530;
import defpackage.khl;
import defpackage.lj20;
import defpackage.md4;
import defpackage.mk1;
import defpackage.nd4;
import defpackage.od4;
import defpackage.pd4;
import defpackage.rj30;
import defpackage.rr4;
import defpackage.sjk;
import defpackage.t2o;
import defpackage.tj20;
import defpackage.tos;
import defpackage.uos;
import defpackage.zk60;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ChallengeActivity extends mk1 {
    public static final /* synthetic */ dgh[] n;
    public static final Map o;
    public i94 c;
    public String d;
    public boolean e;
    public boolean f;
    public boolean h;
    public String i;
    public String j;
    public DataDomeSDK.BackBehaviour g = DataDomeSDK.BackBehaviour.GO_BACKGROUND;
    public final OkHttpClient k = new t2o().b();
    public final pd4 l = new pd4(this, (byte) 0);
    public final pd4 m = new pd4(this, (byte) 1);

    static {
        khl khlVar = new khl(ChallengeActivity.class, "isLoading", "isLoading()Z", 0);
        uos uosVar = tos.a;
        n = new dgh[]{uosVar.f(khlVar), rr4.c(ChallengeActivity.class, "isChallengeVisible", "isChallengeVisible()Z", 0, uosVar)};
        o = sjk.e(new Pair(-2, "ERROR_HOST_LOOKUP"), new Pair(-6, "ERROR_CONNECT"), new Pair(-8, "ERROR_TIMEOUT"), new Pair(-11, "ERROR_FAILED_SSL_HANDSHAKE"));
    }

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        if (((Boolean) this.m.getValue(this, n[1])).booleanValue()) {
            return;
        }
        overridePendingTransition(0, 0);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        int i = a.a[this.g.ordinal()];
        if (i != 2) {
            if (i != 3) {
                return;
            }
            try {
                i94 i94Var = this.c;
                if (i94Var == null) {
                    Intrinsics.l("binding");
                    throw null;
                }
                ((WebView) i94Var.c).stopLoading();
                finish();
                return;
            } catch (Exception unused) {
            } catch (Throwable th) {
                finish();
                throw th;
            }
        } else if (isFinishing() || !this.e) {
            moveTaskToBack(true);
            return;
        }
        finish();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0030 A[Catch: Exception -> 0x0089, PHI: r0
  0x0030: PHI (r0v3 int) = (r0v2 int), (r0v25 int) binds: [B:4:0x0019, B:6:0x0024] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x0089, blocks: (B:3:0x0003, B:5:0x001b, B:7:0x0026, B:9:0x0042, B:11:0x0086, B:14:0x008b, B:16:0x00b1, B:18:0x00d8, B:19:0x00dd, B:8:0x0030), top: B:22:0x0003 }] */
    @Override // androidx.fragment.app.q, androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public final void onCreate(Bundle bundle) {
        i94 i94Var;
        super.onCreate(bundle);
        try {
            View viewInflate = getLayoutInflater().inflate(R.layout.activity_challenge, (ViewGroup) null, false);
            int i = R.id.progressBar;
            ProgressBar progressBar = (ProgressBar) h7z.a(viewInflate, R.id.progressBar);
            if (progressBar != null) {
                i = R.id.webview;
                WebView webView = (WebView) h7z.a(viewInflate, R.id.webview);
                if (webView != null) {
                    i94Var = new i94((ConstraintLayout) viewInflate, progressBar, webView, (byte) 12);
                } else {
                    k530.j("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
                    i94Var = null;
                }
            } else {
                k530.j("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
                i94Var = null;
            }
            this.c = i94Var;
            ConstraintLayout constraintLayout = (ConstraintLayout) i94Var.b;
            gz3 gz3Var = new gz3((byte) 15);
            WeakHashMap weakHashMap = tj20.a;
            lj20.c(constraintLayout, gz3Var);
            Intent intent = getIntent();
            this.m.setValue(this, n[1], Boolean.valueOf(intent.getBooleanExtra("responsePageVisibility", true)));
            this.f = intent.getBooleanExtra("isSfcc", false);
            this.d = intent.getStringExtra("captcha_url");
            DataDomeSDK.BackBehaviour backBehaviour = (DataDomeSDK.BackBehaviour) intent.getSerializableExtra("backBehaviour");
            if (backBehaviour == null) {
                backBehaviour = DataDomeSDK.BackBehaviour.GO_BACKGROUND;
            }
            this.g = backBehaviour;
            this.e = intent.getBooleanExtra("is_response_type_hard_block", false);
            this.h = getIntent().getBooleanExtra("is_response_type_HTML", false);
            this.i = getIntent().getStringExtra("request_url");
            i94 i94Var2 = this.c;
            if (i94Var2 == null) {
                Intrinsics.l("binding");
                throw null;
            }
            setContentView((ConstraintLayout) i94Var2.b);
            CookieManager.getInstance().removeAllCookies(new nd4(new md4(this, getIntent().getStringArrayListExtra("blockedResponseCookie"), (byte) 0), (byte) 2));
            t();
        } catch (Exception e) {
            Log.e("DataDome", "Error occurred while initializing challenge WebView", e);
            finish();
        }
    }

    @Override // defpackage.mk1, androidx.fragment.app.q, android.app.Activity
    public final void onDestroy() {
        i94 i94Var = this.c;
        if (i94Var != null) {
            ((WebView) i94Var.c).destroy();
        }
        d.resetHandlingResponseInProgress();
        Intent intent = new Intent();
        intent.setAction("co.datadome.sdk.CAPTCHA_RESULT");
        intent.putExtra("captcha_result", 0);
        intent.putExtra("captcha_url", this.d);
        intent.putExtra("request_url", this.i);
        g7.j(this).s(intent);
        super.onDestroy();
    }

    public final void s() {
        HashMap map = new HashMap();
        String stringExtra = getIntent().getStringExtra("responsePageLanguage");
        this.j = stringExtra;
        if (!DataDomeUtils.isNullOrEmpty(stringExtra).booleanValue()) {
            map.put("Accept-Language", this.j);
        }
        String str = this.d;
        if (str != null) {
            boolean z = this.h;
            i94 i94Var = this.c;
            if (z) {
                if (i94Var == null) {
                    Intrinsics.l("binding");
                    throw null;
                }
                ((WebView) i94Var.c).loadDataWithBaseURL(this.i, str, "text/html", "UTF-8", null);
            } else {
                if (i94Var == null) {
                    Intrinsics.l("binding");
                    throw null;
                }
                ((WebView) i94Var.c).loadUrl(str, map);
            }
            rj30.a("Loading challenge: ".concat(str));
        }
    }

    public final void t() {
        CookieManager.getInstance().setAcceptCookie(true);
        String stringExtra = getIntent().getStringExtra("cookie");
        i94 i94Var = this.c;
        if (i94Var == null) {
            Intrinsics.l("binding");
            throw null;
        }
        WebView webView = (WebView) i94Var.c;
        webView.setWebViewClient(new od4(this, (byte) 0));
        webView.setWebChromeClient(new WebChromeClient());
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setAllowFileAccessFromFileURLs(false);
        if (SDKTestingMode.INSTANCE.isEnabled()) {
            settings.setUserAgentString(settings.getUserAgentString() + getIntent().getStringExtra("user_agent"));
        }
        webView.addJavascriptInterface(new ij30(new zk60(stringExtra, this, (byte) 14)), "android");
    }
}
