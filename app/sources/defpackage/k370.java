package defpackage;

import android.content.Context;
import android.os.AsyncTask;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.internal.client.zzfx;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.ads.internal.client.zzx;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import io.netty.handler.codec.http.HttpConstants;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class k370 extends wn40 {
    public final VersionInfoParcel b;
    public final zzr c;
    public final lpi d = qp40.a.b(new im50(this, HttpConstants.CR));
    public final Context e;
    public final sb60 f;
    public WebView g;
    public eg40 h;
    public x340 i;
    public AsyncTask j;

    public k370(Context context, zzr zzrVar, String str, VersionInfoParcel versionInfoParcel) {
        this.e = context;
        this.b = versionInfoParcel;
        this.c = zzrVar;
        this.g = new WebView(context);
        this.f = new sb60(context, str);
        b4(0);
        this.g.setVerticalScrollBarEnabled(false);
        this.g.getSettings().setJavaScriptEnabled(true);
        this.g.setWebViewClient(new od4(this, (byte) 4));
        this.g.setOnTouchListener(new smi(this, (byte) 3));
    }

    @Override // defpackage.mo40
    public final String A() {
        return null;
    }

    @Override // defpackage.mo40
    public final void B2(vy40 vy40Var) {
        throw new IllegalStateException("Unused method");
    }

    @Override // defpackage.mo40
    public final void C1(eb40 eb40Var) {
        throw new IllegalStateException("Unused method");
    }

    @Override // defpackage.mo40
    public final String E() {
        throw new IllegalStateException("getAdUnitId not implemented");
    }

    @Override // defpackage.mo40
    public final void E2(eg40 eg40Var) {
        this.h = eg40Var;
    }

    @Override // defpackage.mo40
    public final void F() {
        throw new IllegalStateException("Unused method");
    }

    @Override // defpackage.mo40
    public final boolean G1(zzm zzmVar) {
        cn1.y(this.g, "This Search Ad has already been torn down");
        sb60 sb60Var = this.f;
        TreeMap treeMap = (TreeMap) sb60Var.e;
        sb60Var.f = zzmVar.k.b;
        Bundle bundle = zzmVar.n.getBundle(AdMobAdapter.class.getName());
        if (bundle != null) {
            String str = (String) ob40.c.e();
            for (String str2 : bundle.keySet()) {
                if (str.equals(str2)) {
                    sb60Var.g = bundle.getString(str2);
                } else if (str2.startsWith("csa_")) {
                    treeMap.put(str2.substring(4), bundle.getString(str2));
                }
            }
            treeMap.put("SDKVersion", this.b.b);
            if (((Boolean) ob40.a.e()).booleanValue()) {
                Bundle bundleR0 = x2j.r0((Context) sb60Var.d, (String) ob40.b.e());
                for (String str3 : bundleR0.keySet()) {
                    treeMap.put(str3, bundleR0.get(str3).toString());
                }
            }
        }
        this.j = new x070(this).execute(new Void[0]);
        return true;
    }

    @Override // defpackage.mo40
    public final void G2(zzx zzxVar) {
        throw new IllegalStateException("Unused method");
    }

    @Override // defpackage.mo40
    public final void H() {
        cn1.t("resume must be called on the main UI thread.");
    }

    @Override // defpackage.mo40
    public final String J() {
        return null;
    }

    @Override // defpackage.mo40
    public final void M() {
        cn1.t("pause must be called on the main UI thread.");
    }

    @Override // defpackage.mo40
    public final void N0() {
        throw new IllegalStateException("Unused method");
    }

    @Override // defpackage.mo40
    public final void P() {
        throw new IllegalStateException("Unused method");
    }

    @Override // defpackage.mo40
    public final void Q0(u640 u640Var) {
        throw new IllegalStateException("Unused method");
    }

    @Override // defpackage.mo40
    public final void R() {
        throw new IllegalStateException("Unused method");
    }

    @Override // defpackage.mo40
    public final void T0(uw40 uw40Var) {
        throw new IllegalStateException("Unused method");
    }

    @Override // defpackage.mo40
    public final boolean U1() {
        return false;
    }

    @Override // defpackage.mo40
    public final vd50 a() {
        return null;
    }

    @Override // defpackage.mo40
    public final void a1(zzr zzrVar) {
        throw new IllegalStateException("AdSize must be set before initialization");
    }

    @Override // defpackage.mo40
    public final boolean a2() {
        return false;
    }

    public final void b4(int i) {
        if (this.g == null) {
            return;
        }
        this.g.setLayoutParams(new ViewGroup.LayoutParams(-1, i));
    }

    @Override // defpackage.mo40
    public final eg40 e() {
        throw new IllegalStateException("getIAdListener not implemented");
    }

    @Override // defpackage.mo40
    public final zzr f() {
        return this.c;
    }

    @Override // defpackage.mo40
    public final void g2(tm40 tm40Var) {
        throw new IllegalStateException("Unused method");
    }

    @Override // defpackage.mo40
    public final void h0() {
        throw new IllegalStateException("Unused method");
    }

    @Override // defpackage.mo40
    public final uw40 j() {
        throw new IllegalStateException("getIAppEventListener not implemented");
    }

    @Override // defpackage.mo40
    public final Bundle k() {
        throw new IllegalStateException("Unused method");
    }

    @Override // defpackage.mo40
    public final boolean k0() {
        return false;
    }

    @Override // defpackage.mo40
    public final zf50 m() {
        return null;
    }

    @Override // defpackage.mo40
    public final void m0() {
        throw new IllegalStateException("Unused method");
    }

    @Override // defpackage.mo40
    public final void n0() {
        throw new IllegalStateException("Unused method");
    }

    @Override // defpackage.mo40
    public final void o0() {
        throw new IllegalStateException("Unused method");
    }

    @Override // defpackage.mo40
    public final void p2(zzfx zzfxVar) {
        throw new IllegalStateException("Unused method");
    }

    public final String q() {
        String str = (String) this.f.g;
        if (true == TextUtils.isEmpty(str)) {
            str = "www.google.com";
        }
        return d6e.B("https://", str, (String) ob40.d.e());
    }

    @Override // defpackage.mo40
    public final h7g r() {
        cn1.t("getAdFrame must be called on the main UI thread.");
        return new ngn(this.g);
    }

    @Override // defpackage.mo40
    public final void s3(ue40 ue40Var) {
        throw new IllegalStateException("Unused method");
    }

    @Override // defpackage.mo40
    public final void x() {
        cn1.t("destroy must be called on the main UI thread.");
        this.j.cancel(true);
        this.d.cancel(false);
        this.g.destroy();
        this.g = null;
    }

    @Override // defpackage.mo40
    public final void z3(boolean z) {
        throw new IllegalStateException("Unused method");
    }

    @Override // defpackage.mo40
    public final void W3(boolean z) {
    }

    @Override // defpackage.mo40
    public final void f3(h7g h7gVar) {
    }

    @Override // defpackage.mo40
    public final void g3(na50 na50Var) {
    }

    @Override // defpackage.mo40
    public final void q1(zz40 zz40Var) {
    }

    @Override // defpackage.mo40
    public final void e2(zzm zzmVar, di40 di40Var) {
    }
}
