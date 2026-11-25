package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.google.android.gms.ads.internal.overlay.zzc;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public interface gt40 extends pq30, o450, ch40, ih40, s540, tv60 {
    void A(boolean z);

    void A0(eu30 eu30Var);

    void B(String str, String str2, boolean z, int i, boolean z2);

    boolean B0();

    void D();

    String E();

    eu30 F();

    void F0(boolean z);

    void G0(zn50 zn50Var);

    void H0(boolean z, int i, String str, boolean z2, boolean z3);

    void I(String str, jf40 jf40Var);

    void I0(Context context);

    boolean J();

    View K();

    void K0(eu30 eu30Var);

    void L0(int i);

    void M();

    void N(String str, ds40 ds40Var);

    void N0(fp50 fp50Var, hp50 hp50Var);

    boolean O();

    void O0(String str, String str2);

    Context P();

    void P0();

    eq50 Q0();

    zc40 R();

    boolean R0();

    void S();

    void S0(boolean z);

    x340 U();

    void U0(zc40 zc40Var);

    fp50 V();

    wt40 W();

    void W0(zzc zzcVar, boolean z, boolean z2, String str);

    String X();

    void X0(d850 d850Var);

    cu40 Y();

    void Y0();

    void Z(int i);

    void Z0(lg50 lg50Var);

    eu30 a0();

    void a1(boolean z);

    ArrayList b0();

    void c0(String str, String str2);

    void c1(String str, jf40 jf40Var);

    boolean canGoBack();

    int d();

    void d0(ut40 ut40Var);

    void destroy();

    Activity e();

    int f();

    Context getContext();

    ViewGroup.LayoutParams getLayoutParams();

    ViewParent getParent();

    int getWidth();

    void goBack();

    int h();

    lpi h0();

    hg50 i0();

    boolean isAttachedToWindow();

    g620 j();

    void j0(boolean z);

    void k0();

    void loadData(String str, String str2, String str3);

    void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5);

    void loadUrl(String str);

    f000 m();

    lg50 m0();

    hp50 n0();

    VersionInfoParcel o();

    zn50 o0();

    void onPause();

    void onResume();

    ut40 q();

    gi40 r();

    void r0(String str, hpk hpkVar);

    void s0();

    void setBackgroundColor(int i);

    void setOnClickListener(View.OnClickListener onClickListener);

    void setOnTouchListener(View.OnTouchListener onTouchListener);

    void setWebChromeClient(WebChromeClient webChromeClient);

    void setWebViewClient(WebViewClient webViewClient);

    void t0(long j, boolean z);

    WebView u();

    void u0(cu40 cu40Var);

    void v(int i);

    boolean v0();

    void w(int i, boolean z, boolean z2);

    void w0(hg50 hg50Var);

    void x(int i);

    void x0(boolean z);

    boolean z();
}
