package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.qazaqtour.qazaqtour.R;
import com.google.android.gms.ads.internal.overlay.zzc;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class pt40 extends FrameLayout implements gt40 {
    public final st40 b;
    public final gi40 c;
    public final AtomicBoolean d;

    public pt40(st40 st40Var) {
        super(st40Var.getContext());
        this.d = new AtomicBoolean();
        this.b = st40Var;
        this.c = new gi40(st40Var.b.c, this, this);
        addView(st40Var);
    }

    @Override // defpackage.gt40
    public final void A(boolean z) {
        this.b.o.E = z;
    }

    @Override // defpackage.gt40
    public final void A0(eu30 eu30Var) {
        this.b.A0(eu30Var);
    }

    @Override // defpackage.gt40
    public final void B(String str, String str2, boolean z, int i, boolean z2) {
        this.b.B(str, str2, z, i, z2);
    }

    @Override // defpackage.gt40
    public final boolean B0() {
        return this.b.B0();
    }

    @Override // defpackage.o450
    public final void C() {
        st40 st40Var = this.b;
        if (st40Var != null) {
            st40Var.C();
        }
    }

    @Override // defpackage.gt40
    public final void D() {
        this.b.D();
    }

    @Override // defpackage.gt40
    public final String E() {
        return this.b.E();
    }

    @Override // defpackage.gt40
    public final eu30 F() {
        return this.b.F();
    }

    @Override // defpackage.gt40
    public final void F0(boolean z) {
        this.b.F0(z);
    }

    @Override // defpackage.gt40
    public final void G0(zn50 zn50Var) {
        this.b.G0(zn50Var);
    }

    @Override // defpackage.s540
    public final void H(r540 r540Var) {
        this.b.H(r540Var);
    }

    @Override // defpackage.gt40
    public final void H0(boolean z, int i, String str, boolean z2, boolean z3) {
        this.b.H0(z, i, str, z2, z3);
    }

    @Override // defpackage.gt40
    public final void I(String str, jf40 jf40Var) {
        this.b.I(str, jf40Var);
    }

    @Override // defpackage.gt40
    public final void I0(Context context) {
        this.b.I0(context);
    }

    @Override // defpackage.gt40
    public final boolean J() {
        return this.b.J();
    }

    @Override // defpackage.gt40
    public final void K0(eu30 eu30Var) {
        this.b.K0(eu30Var);
    }

    @Override // defpackage.gt40
    public final void L0(int i) {
        this.b.L0(i);
    }

    @Override // defpackage.gt40
    public final void M() {
        lg50 lg50VarM0;
        hg50 hg50VarI0;
        st40 st40Var = this.b;
        TextView textView = new TextView(getContext());
        g470 g470Var = g470.A;
        m170 m170Var = g470Var.c;
        Resources resourcesB = g470Var.g.b();
        textView.setText(resourcesB != null ? resourcesB.getString(R.string.s7) : "Test Ad");
        textView.setTextSize(15.0f);
        textView.setTextColor(-1);
        byte b = 5;
        textView.setPadding(5, 0, 5, 0);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(-12303292);
        gradientDrawable.setCornerRadius(8.0f);
        textView.setBackground(gradientDrawable);
        addView(textView, new FrameLayout.LayoutParams(-2, -2, 49));
        bringChildToFront(textView);
        qa40 qa40Var = xa40.X4;
        qb40 qb40Var = qb40.d;
        if (!((Boolean) qb40Var.c.a(qa40Var)).booleanValue() || (hg50VarI0 = st40Var.i0()) == null) {
            if (((Boolean) qb40Var.c.a(xa40.W4)).booleanValue() && (lg50VarM0 = st40Var.m0()) != null && ((wt50) lg50VarM0.b.g) == wt50.HTML) {
                u4u.p(new z250(lg50VarM0.a, textView, b));
                return;
            }
            return;
        }
        synchronized (hg50VarI0) {
            f2w f2wVar = hg50VarI0.f;
            if (f2wVar != null) {
                u4u u4uVar = g470Var.v;
                u4u.p(new m650((Object) f2wVar, (Object) textView, (byte) 4));
            }
        }
    }

    @Override // defpackage.gt40
    public final void N(String str, ds40 ds40Var) {
        this.b.N(str, ds40Var);
    }

    @Override // defpackage.gt40
    public final void N0(fp50 fp50Var, hp50 hp50Var) {
        st40 st40Var = this.b;
        st40Var.k = fp50Var;
        st40Var.l = hp50Var;
    }

    @Override // defpackage.gt40
    public final boolean O() {
        return this.b.O();
    }

    @Override // defpackage.gt40
    public final void O0(String str, String str2) {
        this.b.O0(str, str2);
    }

    @Override // defpackage.gt40
    public final Context P() {
        return this.b.b.c;
    }

    @Override // defpackage.gt40
    public final void P0() {
        this.b.P0();
    }

    @Override // defpackage.gt40
    public final eq50 Q0() {
        return this.b.d;
    }

    @Override // defpackage.gt40
    public final zc40 R() {
        return this.b.R();
    }

    @Override // defpackage.gt40
    public final boolean R0() {
        return this.b.R0();
    }

    @Override // defpackage.gt40
    public final void S() {
        this.b.y1 = true;
    }

    @Override // defpackage.gt40
    public final void S0(boolean z) {
        this.b.S0(z);
    }

    @Override // defpackage.gt40
    public final x340 U() {
        return this.b.c;
    }

    @Override // defpackage.gt40
    public final void U0(zc40 zc40Var) {
        this.b.U0(zc40Var);
    }

    @Override // defpackage.gt40
    public final fp50 V() {
        return this.b.k;
    }

    @Override // defpackage.gt40
    public final wt40 W() {
        return this.b.o;
    }

    @Override // defpackage.gt40
    public final void W0(zzc zzcVar, boolean z, boolean z2, String str) {
        this.b.W0(zzcVar, z, z2, str);
    }

    @Override // defpackage.gt40
    public final String X() {
        return this.b.X();
    }

    @Override // defpackage.gt40
    public final void X0(d850 d850Var) {
        this.b.X0(d850Var);
    }

    @Override // defpackage.gt40
    public final cu40 Y() {
        return this.b.Y();
    }

    @Override // defpackage.gt40
    public final void Y0() {
        this.b.Y0();
    }

    @Override // defpackage.gt40
    public final void Z(int i) {
        this.b.Z(i);
    }

    @Override // defpackage.gt40
    public final void Z0(lg50 lg50Var) {
        this.b.Z0(lg50Var);
    }

    @Override // defpackage.ih40
    public final void a(String str, String str2) {
        this.b.a("window.inspectorInfo", str2);
    }

    @Override // defpackage.gt40
    public final eu30 a0() {
        return this.b.a0();
    }

    @Override // defpackage.gt40
    public final void a1(boolean z) {
        this.b.a1(z);
    }

    @Override // defpackage.ch40
    public final void b(String str, JSONObject jSONObject) {
        this.b.b(str, jSONObject);
    }

    @Override // defpackage.gt40
    public final ArrayList b0() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt != this.b) {
                arrayList.add(childAt);
            }
        }
        return arrayList;
    }

    @Override // defpackage.ch40
    public final void c(String str, Map map) {
        this.b.c(str, map);
    }

    @Override // defpackage.gt40
    public final void c0(String str, String str2) throws Throwable {
        this.b.c0(str, str2);
    }

    @Override // defpackage.gt40
    public final void c1(String str, jf40 jf40Var) {
        this.b.c1(str, jf40Var);
    }

    @Override // defpackage.gt40
    public final boolean canGoBack() {
        return this.b.canGoBack();
    }

    @Override // defpackage.gt40
    public final int d() {
        return this.b.d();
    }

    @Override // defpackage.gt40
    public final void d0(ut40 ut40Var) {
        this.b.d0(ut40Var);
    }

    @Override // defpackage.gt40
    public final void destroy() {
        hg50 hg50VarI0;
        st40 st40Var = this.b;
        lg50 lg50VarM0 = st40Var.m0();
        if (lg50VarM0 != null) {
            rp50 rp50Var = m170.l;
            rp50Var.post(new o340(lg50VarM0, (byte) 16));
            rp50Var.postDelayed(new ot40(st40Var, (byte) 0), ((Integer) qb40.d.c.a(xa40.V4)).intValue());
        } else if (!((Boolean) qb40.d.c.a(xa40.X4)).booleanValue() || (hg50VarI0 = st40Var.i0()) == null) {
            st40Var.destroy();
        } else {
            m170.l.post(new b6e(this, hg50VarI0, (byte) 25));
        }
    }

    @Override // defpackage.gt40
    public final Activity e() {
        return this.b.b.a;
    }

    @Override // defpackage.gt40
    public final int f() {
        return ((Boolean) qb40.d.c.a(xa40.O3)).booleanValue() ? this.b.getMeasuredHeight() : getMeasuredHeight();
    }

    @Override // defpackage.pq30
    public final void f0() {
        st40 st40Var = this.b;
        if (st40Var != null) {
            st40Var.f0();
        }
    }

    @Override // defpackage.tv60
    public final void g() {
        this.b.g();
    }

    @Override // defpackage.gt40
    public final void goBack() {
        this.b.goBack();
    }

    @Override // defpackage.gt40
    public final int h() {
        return ((Boolean) qb40.d.c.a(xa40.O3)).booleanValue() ? this.b.getMeasuredWidth() : getMeasuredWidth();
    }

    @Override // defpackage.gt40
    public final lpi h0() {
        return this.b.h0();
    }

    @Override // defpackage.gt40
    public final hg50 i0() {
        return this.b.i0();
    }

    @Override // defpackage.gt40
    public final g620 j() {
        return this.b.h;
    }

    @Override // defpackage.gt40
    public final void j0(boolean z) {
        this.b.j0(z);
    }

    @Override // defpackage.gt40
    public final void k0() {
        this.b.k0();
    }

    @Override // defpackage.ih40
    public final void l(String str) {
        this.b.Q(str);
    }

    @Override // defpackage.gt40
    public final void loadData(String str, String str2, String str3) {
        this.b.loadData(str, "text/html", str3);
    }

    @Override // defpackage.gt40
    public final void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        this.b.loadDataWithBaseURL(str, str2, "text/html", "UTF-8", null);
    }

    @Override // defpackage.gt40
    public final void loadUrl(String str) {
        this.b.loadUrl(str);
    }

    @Override // defpackage.gt40
    public final f000 m() {
        return this.b.M;
    }

    @Override // defpackage.gt40
    public final lg50 m0() {
        return this.b.m0();
    }

    @Override // defpackage.ih40
    public final void n(String str, JSONObject jSONObject) {
        this.b.a(str, jSONObject.toString());
    }

    @Override // defpackage.gt40
    public final hp50 n0() {
        return this.b.l;
    }

    @Override // defpackage.gt40
    public final VersionInfoParcel o() {
        return this.b.f;
    }

    @Override // defpackage.gt40
    public final zn50 o0() {
        return this.b.o0();
    }

    @Override // defpackage.gt40
    public final void onPause() {
        fq40 fq40Var;
        gi40 gi40Var = this.c;
        gi40Var.getClass();
        cn1.t("onPause must be called from the UI thread.");
        iq40 iq40Var = (iq40) gi40Var.f;
        if (iq40Var != null && (fq40Var = iq40Var.h) != null) {
            fq40Var.s();
        }
        this.b.onPause();
    }

    @Override // defpackage.gt40
    public final void onResume() {
        this.b.onResume();
    }

    @Override // defpackage.tv60
    public final void p() {
        this.b.p();
    }

    @Override // defpackage.o450
    public final void p0() {
        st40 st40Var = this.b;
        if (st40Var != null) {
            st40Var.p0();
        }
    }

    @Override // defpackage.gt40
    public final ut40 q() {
        return this.b.q();
    }

    @Override // defpackage.gt40
    public final gi40 r() {
        return this.c;
    }

    @Override // defpackage.gt40
    public final void r0(String str, hpk hpkVar) {
        this.b.r0(str, hpkVar);
    }

    public final void s() {
        gi40 gi40Var = this.c;
        gi40Var.getClass();
        cn1.t("onDestroy must be called from the UI thread.");
        iq40 iq40Var = (iq40) gi40Var.f;
        if (iq40Var != null) {
            iq40Var.f.a();
            fq40 fq40Var = iq40Var.h;
            if (fq40Var != null) {
                fq40Var.x();
            }
            iq40Var.b();
            ((pt40) gi40Var.e).removeView((iq40) gi40Var.f);
            gi40Var.f = null;
        }
        this.b.s();
    }

    @Override // defpackage.gt40
    public final void s0() {
        setBackgroundColor(0);
        this.b.setBackgroundColor(0);
    }

    @Override // android.view.View, defpackage.gt40
    public final void setOnClickListener(View.OnClickListener onClickListener) {
        this.b.setOnClickListener(onClickListener);
    }

    @Override // android.view.View, defpackage.gt40
    public final void setOnTouchListener(View.OnTouchListener onTouchListener) {
        this.b.setOnTouchListener(onTouchListener);
    }

    @Override // defpackage.gt40
    public final void setWebChromeClient(WebChromeClient webChromeClient) {
        this.b.setWebChromeClient(webChromeClient);
    }

    @Override // defpackage.gt40
    public final void setWebViewClient(WebViewClient webViewClient) {
        this.b.setWebViewClient(webViewClient);
    }

    @Override // defpackage.gt40
    public final void t0(long j, boolean z) {
        this.b.t0(j, z);
    }

    @Override // defpackage.gt40
    public final WebView u() {
        return this.b;
    }

    @Override // defpackage.gt40
    public final void u0(cu40 cu40Var) {
        this.b.u0(cu40Var);
    }

    @Override // defpackage.gt40
    public final void v(int i) {
        iq40 iq40Var = (iq40) this.c.f;
        if (iq40Var != null) {
            if (((Boolean) qb40.d.c.a(xa40.J)).booleanValue()) {
                iq40Var.c.setBackgroundColor(i);
                iq40Var.d.setBackgroundColor(i);
            }
        }
    }

    @Override // defpackage.gt40
    public final boolean v0() {
        return this.d.get();
    }

    @Override // defpackage.gt40
    public final void w(int i, boolean z, boolean z2) {
        this.b.w(i, z, z2);
    }

    @Override // defpackage.gt40
    public final void w0(hg50 hg50Var) {
        this.b.w0(hg50Var);
    }

    @Override // defpackage.gt40
    public final void x(int i) {
        this.b.x(i);
    }

    @Override // defpackage.gt40
    public final void x0(boolean z) {
        this.b.x0(z);
    }

    @Override // defpackage.gt40
    public final boolean z() {
        return this.b.z();
    }

    @Override // defpackage.gt40
    public final View K() {
        return this;
    }
}
