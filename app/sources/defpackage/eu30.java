package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.CookieManager;
import android.webkit.WebChromeClient;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import android.widget.Toolbar;
import com.alltrails.alltrails.R;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.ads.internal.zzl;
import io.ktor.http.ContentType;
import io.ktor.util.cio.ByteBufferPoolKt;
import java.util.Collections;
import java.util.concurrent.ScheduledFuture;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class eu30 extends fl40 {
    public static final int z = Color.argb(0, 0, 0, 0);
    public final Activity c;
    public AdOverlayInfoParcel d;
    public gt40 e;
    public uc50 f;
    public f370 g;
    public FrameLayout i;
    public WebChromeClient.CustomViewCallback j;
    public qj60 m;
    public o340 q;
    public boolean r;
    public boolean s;
    public Toolbar w;
    public final /* synthetic */ byte y;
    public boolean h = false;
    public boolean k = false;
    public boolean l = false;
    public boolean n = false;
    public byte x = 1;
    public final Object o = new Object();
    public final zb p = new zb(this, 17);
    public boolean t = false;
    public boolean u = false;
    public boolean v = true;

    public eu30(Activity activity, byte b) {
        this.y = b;
        this.c = activity;
    }

    public static final void f4(View view, lg50 lg50Var) {
        if (lg50Var == null || view == null) {
            return;
        }
        if (((Boolean) qb40.d.c.a(xa40.W4)).booleanValue() && ((wt50) lg50Var.b.g) == wt50.HTML) {
            return;
        }
        u4u u4uVar = g470.A.v;
        u4u.j(lg50Var.a, view);
    }

    @Override // defpackage.gl40
    public final void B() {
        y070 y070Var;
        f();
        AdOverlayInfoParcel adOverlayInfoParcel = this.d;
        if (adOverlayInfoParcel != null && (y070Var = adOverlayInfoParcel.d) != null) {
            y070Var.C2();
        }
        if (!((Boolean) qb40.d.c.a(xa40.K4)).booleanValue() && this.e != null && (!this.c.isFinishing() || this.f == null)) {
            this.e.onPause();
        }
        K();
    }

    @Override // defpackage.gl40
    public final void C() {
        if (((Boolean) qb40.d.c.a(xa40.K4)).booleanValue() && this.e != null && (!this.c.isFinishing() || this.f == null)) {
            this.e.onPause();
        }
        K();
    }

    @Override // defpackage.gl40
    public final void J2(int i, int i2, Intent intent) {
        pa50 pa50Var;
        AdOverlayInfoParcel adOverlayInfoParcel;
        if (i == 236) {
            qa40 qa40Var = xa40.Hc;
            qb40 qb40Var = qb40.d;
            if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
                zvz.N("Callback from intent launch with requestCode: 236 and resultCode: " + i2);
                gt40 gt40Var = this.e;
                if (gt40Var == null || gt40Var.W() == null || (pa50Var = gt40Var.W().A) == null || (adOverlayInfoParcel = this.d) == null || !((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
                    return;
                }
                f000 f000VarA = pa50Var.a();
                f000VarA.B("action", "hilca");
                String str = adOverlayInfoParcel.r;
                if (str == null) {
                    str = "";
                }
                f000VarA.B("gqi", str);
                StringBuilder sb = new StringBuilder();
                sb.append(i2);
                f000VarA.B("hilr", sb.toString());
                if (i2 == -1 && intent != null) {
                    String stringExtra = intent.getStringExtra("callerPackage");
                    String stringExtra2 = intent.getStringExtra("loadingStage");
                    if (stringExtra != null) {
                        f000VarA.B("hilcp", stringExtra);
                    }
                    if (stringExtra2 != null) {
                        f000VarA.B("hills", stringExtra2);
                    }
                }
                ((pa50) f000VarA.d).b.execute(new oa50(f000VarA, (byte) 2));
            }
        }
    }

    public final void K() {
        AdOverlayInfoParcel adOverlayInfoParcel;
        y070 y070Var;
        if (!this.c.isFinishing() || this.t) {
            return;
        }
        this.t = true;
        gt40 gt40Var = this.e;
        if (gt40Var != null) {
            gt40Var.L0(this.x - 1);
            synchronized (this.o) {
                try {
                    if (!this.r && this.e.O()) {
                        qa40 qa40Var = xa40.I4;
                        qb40 qb40Var = qb40.d;
                        if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue() && !this.u && (adOverlayInfoParcel = this.d) != null && (y070Var = adOverlayInfoParcel.d) != null) {
                            y070Var.l0();
                        }
                        o340 o340Var = new o340(this, (byte) 24);
                        this.q = o340Var;
                        m170.l.postDelayed(o340Var, ((Long) qb40Var.c.a(xa40.X0)).longValue());
                        return;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        p();
    }

    @Override // defpackage.gl40
    public final void L() {
        y070 y070Var;
        AdOverlayInfoParcel adOverlayInfoParcel = this.d;
        if (adOverlayInfoParcel != null && (y070Var = adOverlayInfoParcel.d) != null) {
            y070Var.U2();
        }
        e4(this.c.getResources().getConfiguration());
        if (((Boolean) qb40.d.c.a(xa40.K4)).booleanValue()) {
            return;
        }
        gt40 gt40Var = this.e;
        if (gt40Var == null || gt40Var.z()) {
            zvz.W("The webview does not exist. Ignoring action.");
        } else {
            this.e.onResume();
        }
    }

    @Override // defpackage.gl40
    public final void Q() {
        if (((Boolean) qb40.d.c.a(xa40.K4)).booleanValue()) {
            gt40 gt40Var = this.e;
            if (gt40Var == null || gt40Var.z()) {
                zvz.W("The webview does not exist. Ignoring action.");
            } else {
                this.e.onResume();
            }
        }
    }

    @Override // defpackage.gl40
    public final void R0(h7g h7gVar) {
        e4((Configuration) ngn.E3(h7gVar));
    }

    @Override // defpackage.gl40
    public final boolean T1() {
        this.x = (byte) 1;
        if (this.e == null) {
            return true;
        }
        if (((Boolean) qb40.d.c.a(xa40.C8)).booleanValue() && this.e.canGoBack()) {
            this.e.goBack();
            return false;
        }
        boolean zB0 = this.e.B0();
        if (!zB0) {
            this.e.c("onbackblocked", Collections.EMPTY_MAP);
        }
        return zB0;
    }

    @Override // defpackage.gl40
    public final void X() {
        y070 y070Var;
        AdOverlayInfoParcel adOverlayInfoParcel = this.d;
        if (adOverlayInfoParcel == null || (y070Var = adOverlayInfoParcel.d) == null) {
            return;
        }
        y070Var.g0();
    }

    public final void b4(int i) {
        int i2;
        Activity activity = this.c;
        int i3 = activity.getApplicationInfo().targetSdkVersion;
        qa40 qa40Var = xa40.F5;
        qb40 qb40Var = qb40.d;
        wa40 wa40Var = qb40Var.c;
        wa40 wa40Var2 = qb40Var.c;
        if (i3 < ((Integer) wa40Var.a(qa40Var)).intValue() || activity.getApplicationInfo().targetSdkVersion > ((Integer) wa40Var2.a(xa40.G5)).intValue() || (i2 = Build.VERSION.SDK_INT) < ((Integer) wa40Var2.a(xa40.H5)).intValue() || i2 > ((Integer) wa40Var2.a(xa40.I5)).intValue()) {
            try {
                activity.setRequestedOrientation(i);
            } catch (Throwable th) {
                g470.A.g.g("AdOverlay.setRequestedOrientation", th);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x002c  */
    /* JADX WARN: Code duplicated, block: B:39:0x0064  */
    public final void c4(boolean z2) throws s560 {
        boolean z3;
        boolean z4;
        boolean z5;
        Activity activity = this.c;
        if (!this.s) {
            activity.requestWindowFeature(1);
        }
        Window window = activity.getWindow();
        if (window == null) {
            throw new s560("Invalid activity, no window available.");
        }
        gt40 gt40Var = this.d.e;
        wt40 wt40VarW = gt40Var != null ? gt40Var.W() : null;
        if (wt40VarW != null) {
            synchronized (wt40VarW.e) {
                z5 = wt40VarW.r;
            }
            if (z5) {
                z3 = true;
            } else {
                z3 = false;
            }
        } else {
            z3 = false;
        }
        this.n = false;
        if (z3) {
            int i = this.d.k;
            if (i == 6) {
                z4 = activity.getResources().getConfiguration().orientation == 1;
                this.n = z4;
            } else if (i == 7) {
                z4 = activity.getResources().getConfiguration().orientation == 2;
                this.n = z4;
            } else {
                z4 = false;
            }
        } else {
            z4 = false;
        }
        zvz.R("Delay onShow to next orientation change: " + z4);
        b4(this.d.k);
        window.setFlags(16777216, 16777216);
        zvz.R("Hardware acceleration on the AdActivity window enabled.");
        boolean z6 = this.l;
        qj60 qj60Var = this.m;
        if (z6) {
            qj60Var.setBackgroundColor(z);
        } else {
            qj60Var.setBackgroundColor(-16777216);
        }
        activity.setContentView(this.m);
        this.s = true;
        if (z2) {
            try {
                u4u u4uVar = g470.A.d;
                Activity activity2 = this.c;
                gt40 gt40Var2 = this.d.e;
                cu40 cu40VarY = gt40Var2 != null ? gt40Var2.Y() : null;
                gt40 gt40Var3 = this.d.e;
                String strX = gt40Var3 != null ? gt40Var3.X() : null;
                AdOverlayInfoParcel adOverlayInfoParcel = this.d;
                VersionInfoParcel versionInfoParcel = adOverlayInfoParcel.n;
                gt40 gt40Var4 = adOverlayInfoParcel.e;
                gt40 gt40VarF = u4u.f(activity2, cu40VarY, strX, true, z3, null, null, versionInfoParcel, null, gt40Var4 != null ? gt40Var4.j() : null, new i840(), null, null, null, null);
                this.e = gt40VarF;
                wt40 wt40VarW2 = gt40VarF.W();
                AdOverlayInfoParcel adOverlayInfoParcel2 = this.d;
                xe40 xe40Var = adOverlayInfoParcel2.q;
                ye40 ye40Var = adOverlayInfoParcel2.f;
                vr30 vr30Var = adOverlayInfoParcel2.j;
                gt40 gt40Var5 = adOverlayInfoParcel2.e;
                wt40VarW2.l(null, xe40Var, null, ye40Var, vr30Var, true, null, gt40Var5 != null ? gt40Var5.W().x : null, null, null, null, null, null, null, null, null, null, null, null);
                this.e.W().h = new vo30((Object) this, (byte) 16);
                AdOverlayInfoParcel adOverlayInfoParcel3 = this.d;
                String str = adOverlayInfoParcel3.m;
                if (str != null) {
                    this.e.loadUrl(str);
                } else {
                    String str2 = adOverlayInfoParcel3.i;
                    if (str2 == null) {
                        throw new s560("No URL or HTML to display in ad overlay.");
                    }
                    this.e.loadDataWithBaseURL(adOverlayInfoParcel3.g, str2, "text/html", "UTF-8", null);
                }
                gt40 gt40Var6 = this.d.e;
                if (gt40Var6 != null) {
                    gt40Var6.K0(this);
                }
            } catch (Exception e) {
                zvz.U("Error obtaining webview.", e);
                throw new s560("Could not obtain webview for the overlay.", e);
            }
        } else {
            gt40 gt40Var7 = this.d.e;
            this.e = gt40Var7;
            gt40Var7.I0(activity);
        }
        if (this.d.x) {
            CookieManager.getInstance().setAcceptThirdPartyCookies(this.e.u(), false);
        }
        this.e.A0(this);
        gt40 gt40Var8 = this.d.e;
        if (gt40Var8 != null) {
            f4(this.m, gt40Var8.m0());
        }
        if (this.d.l != 5) {
            ViewParent parent = this.e.getParent();
            if (parent != null && (parent instanceof ViewGroup)) {
                ((ViewGroup) parent).removeView(this.e.K());
            }
            if (this.l) {
                this.e.s0();
            }
            if (this.d.x) {
                Toolbar toolbar = new Toolbar(activity);
                this.w = toolbar;
                toolbar.setId(View.generateViewId());
                this.e.K().setId(View.generateViewId());
                this.w.setBackgroundColor(-12303292);
                this.w.setVisibility(0);
                try {
                    this.w.setNavigationIcon(g470.A.g.b().getDrawable(R.drawable.admob_close_button_white_cross, null));
                } catch (Resources.NotFoundException | NullPointerException e2) {
                    zvz.O("Error obtaining close icon.", e2);
                }
                this.w.setNavigationOnClickListener(this.p);
                this.w.setTitleMarginStart(0);
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
                layoutParams.addRule(10);
                this.m.addView(this.w, layoutParams);
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
                layoutParams2.addRule(3, this.w.getId());
                layoutParams2.addRule(12);
                this.m.addView(this.e.K(), layoutParams2);
                d4(this.w);
            } else {
                this.m.addView(this.e.K(), -1, -1);
            }
        }
        if (!z2 && !this.n) {
            this.e.k0();
        }
        AdOverlayInfoParcel adOverlayInfoParcel4 = this.d;
        if (adOverlayInfoParcel4.l == 5) {
            try {
                g4(new bf50(activity, this, adOverlayInfoParcel4.r, adOverlayInfoParcel4.s));
            } catch (RemoteException | s560 e3) {
                throw new s560(e3.getMessage(), e3);
            }
        } else {
            h4(z3);
            if (this.e.R0()) {
                i4(z3, true);
            }
        }
    }

    public final void d4(View view) {
        lg50 lg50VarM0;
        hg50 hg50VarI0;
        gt40 gt40Var = this.e;
        if (gt40Var == null) {
            return;
        }
        qa40 qa40Var = xa40.X4;
        qb40 qb40Var = qb40.d;
        if (!((Boolean) qb40Var.c.a(qa40Var)).booleanValue() || (hg50VarI0 = gt40Var.i0()) == null) {
            if (((Boolean) qb40Var.c.a(xa40.W4)).booleanValue() && (lg50VarM0 = gt40Var.m0()) != null && ((wt50) lg50VarM0.b.g) == wt50.HTML) {
                u4u u4uVar = g470.A.v;
                u4u.p(new z250(lg50VarM0.a, view, (byte) 5));
                return;
            }
            return;
        }
        synchronized (hg50VarI0) {
            f2w f2wVar = hg50VarI0.f;
            if (f2wVar != null) {
                u4u u4uVar2 = g470.A.v;
                u4u.p(new m650((Object) f2wVar, (Object) view, (byte) 4));
            }
        }
    }

    @Override // defpackage.gl40
    public final void e() {
        this.x = (byte) 1;
    }

    @Override // defpackage.gl40
    public final void e0() {
        gt40 gt40Var = this.e;
        if (gt40Var != null) {
            try {
                this.m.removeView(gt40Var.K());
            } catch (NullPointerException unused) {
            }
        }
        K();
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002b  */
    public final void e4(Configuration configuration) {
        boolean zIsInMultiWindowMode;
        zzl zzlVar;
        int i;
        zzl zzlVar2;
        AdOverlayInfoParcel adOverlayInfoParcel = this.d;
        boolean z2 = true;
        boolean z3 = false;
        boolean z4 = (adOverlayInfoParcel == null || (zzlVar2 = adOverlayInfoParcel.p) == null || !zzlVar2.c) ? false : true;
        o570 o570Var = g470.A.e;
        qa40 qa40Var = xa40.J4;
        qb40 qb40Var = qb40.d;
        wa40 wa40Var = qb40Var.c;
        wa40 wa40Var2 = qb40Var.c;
        boolean zBooleanValue = ((Boolean) wa40Var.a(qa40Var)).booleanValue();
        Activity activity = this.c;
        if (!zBooleanValue) {
            zIsInMultiWindowMode = false;
        } else if (((Boolean) wa40Var.a(xa40.L4)).booleanValue()) {
            zIsInMultiWindowMode = activity.isInMultiWindowMode();
        } else {
            sp50 sp50Var = ua40.f.a;
            int iN = sp50.n(configuration.screenHeightDp, activity);
            int iK = sp50.k(activity.getResources().getDisplayMetrics(), configuration.screenWidthDp);
            WindowManager windowManager = (WindowManager) activity.getApplicationContext().getSystemService("window");
            DisplayMetrics displayMetrics = new DisplayMetrics();
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
            int i2 = displayMetrics.heightPixels;
            int i3 = displayMetrics.widthPixels;
            int identifier = activity.getResources().getIdentifier("status_bar_height", "dimen", "android");
            int dimensionPixelSize = identifier > 0 ? activity.getResources().getDimensionPixelSize(identifier) : 0;
            int iIntValue = ((Integer) wa40Var.a(xa40.H4)).intValue() * ((int) Math.round(((double) activity.getResources().getDisplayMetrics().density) + 0.5d));
            if (Math.abs(i2 - (iN + dimensionPixelSize)) > iIntValue || Math.abs(i3 - iK) > iIntValue) {
                zIsInMultiWindowMode = true;
            } else {
                zIsInMultiWindowMode = false;
            }
        }
        if ((!this.l || z4 || ((Boolean) wa40Var2.a(xa40.H0)).booleanValue()) && (!zIsInMultiWindowMode || ((Boolean) wa40Var2.a(xa40.G0)).booleanValue())) {
            AdOverlayInfoParcel adOverlayInfoParcel2 = this.d;
            if (adOverlayInfoParcel2 != null && (zzlVar = adOverlayInfoParcel2.p) != null && zzlVar.h) {
                z3 = true;
            }
        } else {
            z2 = false;
        }
        Window window = activity.getWindow();
        if (((Boolean) wa40Var2.a(xa40.e1)).booleanValue()) {
            View decorView = window.getDecorView();
            if (z2) {
                i = z3 ? 5894 : 5380;
            } else {
                i = 256;
            }
            decorView.setSystemUiVisibility(i);
            return;
        }
        if (!z2) {
            window.addFlags(2048);
            window.clearFlags(1024);
            return;
        }
        window.addFlags(1024);
        window.clearFlags(2048);
        if (z3) {
            window.getDecorView().setSystemUiVisibility(ByteBufferPoolKt.DEFAULT_BUFFER_SIZE);
        }
    }

    public final void f() {
        AdOverlayInfoParcel adOverlayInfoParcel = this.d;
        if (adOverlayInfoParcel != null && this.h) {
            b4(adOverlayInfoParcel.k);
        }
        if (this.i != null) {
            this.c.setContentView(this.m);
            this.s = true;
            this.i.removeAllViews();
            this.i = null;
        }
        WebChromeClient.CustomViewCallback customViewCallback = this.j;
        if (customViewCallback != null) {
            customViewCallback.onCustomViewHidden();
            this.j = null;
        }
        this.h = false;
    }

    @Override // defpackage.gl40
    public final void f1(int i, String[] strArr, int[] iArr) {
        if (i == 12345) {
            Activity activity = this.c;
            if (activity == null) {
                k530.j("Null activity");
                return;
            }
            AdOverlayInfoParcel adOverlayInfoParcel = this.d;
            if (adOverlayInfoParcel.l != 5) {
                this = null;
            }
            try {
                adOverlayInfoParcel.w.s0(strArr, iArr, new ngn(new bf50(activity, this, null, null)));
            } catch (RemoteException unused) {
            }
        }
    }

    public final void g4(bf50 bf50Var) throws s560 {
        vk40 vk40Var;
        AdOverlayInfoParcel adOverlayInfoParcel = this.d;
        if (adOverlayInfoParcel == null || (vk40Var = adOverlayInfoParcel.w) == null) {
            throw new s560("noioou");
        }
        vk40Var.Z3(new ngn(bf50Var));
    }

    public final void h4(boolean z2) {
        if (this.d.x) {
            return;
        }
        qa40 qa40Var = xa40.N4;
        qb40 qb40Var = qb40.d;
        int iIntValue = ((Integer) qb40Var.c.a(qa40Var)).intValue();
        boolean z3 = ((Boolean) qb40Var.c.a(xa40.a1)).booleanValue() || z2;
        g270 g270Var = new g270();
        g270Var.a = 0;
        g270Var.b = 0;
        g270Var.c = 0;
        g270Var.d = (byte) 50;
        g270Var.a = true != z3 ? 0 : iIntValue;
        g270Var.b = true != z3 ? iIntValue : 0;
        g270Var.c = iIntValue;
        this.g = new f370(this.c, g270Var, this);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(10);
        layoutParams.addRule(true != z3 ? 9 : 11);
        i4(z2, this.d.h);
        this.m.addView(this.g, layoutParams);
        d4(this.g);
    }

    public final void i4(boolean z2, boolean z3) {
        AdOverlayInfoParcel adOverlayInfoParcel;
        zzl zzlVar;
        AdOverlayInfoParcel adOverlayInfoParcel2;
        zzl zzlVar2;
        qa40 qa40Var = xa40.Y0;
        qb40 qb40Var = qb40.d;
        wa40 wa40Var = qb40Var.c;
        wa40 wa40Var2 = qb40Var.c;
        boolean zBooleanValue = ((Boolean) wa40Var.a(qa40Var)).booleanValue();
        boolean z4 = true;
        boolean z5 = zBooleanValue && (adOverlayInfoParcel2 = this.d) != null && (zzlVar2 = adOverlayInfoParcel2.p) != null && zzlVar2.i;
        boolean z6 = ((Boolean) wa40Var2.a(xa40.Z0)).booleanValue() && (adOverlayInfoParcel = this.d) != null && (zzlVar = adOverlayInfoParcel.p) != null && zzlVar.j;
        if (z2 && z3 && z5 && !z6) {
            gt40 gt40Var = this.e;
            try {
                JSONObject jSONObjectPut = new JSONObject().put(ContentType.Message.TYPE, "Custom close has been disabled for interstitial ads in this ad slot.").put("action", "useCustomClose");
                if (gt40Var != null) {
                    gt40Var.b("onError", jSONObjectPut);
                }
            } catch (JSONException e) {
                zvz.U("Error occurred while dispatching error event.", e);
            }
        }
        f370 f370Var = this.g;
        if (f370Var != null) {
            if (!z6 && (!z3 || z5)) {
                z4 = false;
            }
            ImageButton imageButton = f370Var.b;
            if (!z4) {
                imageButton.setVisibility(0);
                return;
            }
            imageButton.setVisibility(8);
            if (((Long) wa40Var2.a(xa40.c1)).longValue() > 0) {
                imageButton.animate().cancel();
                imageButton.clearAnimation();
            }
        }
    }

    @Override // defpackage.gl40
    public final void j3(Bundle bundle) {
        bundle.putBoolean("com.google.android.gms.ads.internal.overlay.hasResumed", this.k);
    }

    public final void n() {
        this.x = (byte) 3;
        Activity activity = this.c;
        activity.finish();
        AdOverlayInfoParcel adOverlayInfoParcel = this.d;
        if (adOverlayInfoParcel == null || adOverlayInfoParcel.l != 5) {
            return;
        }
        activity.overridePendingTransition(0, 0);
        gt40 gt40Var = this.e;
        if (gt40Var != null) {
            gt40Var.A0(null);
        }
    }

    public final void p() {
        gt40 gt40Var;
        y070 y070Var;
        if (this.u) {
            return;
        }
        this.u = true;
        gt40 gt40Var2 = this.e;
        if (gt40Var2 != null) {
            this.m.removeView(gt40Var2.K());
            uc50 uc50Var = this.f;
            if (uc50Var != null) {
                this.e.I0((Context) uc50Var.f);
                this.e.S0(false);
                if (((Boolean) qb40.d.c.a(xa40.mc)).booleanValue() && this.e.getParent() != null) {
                    ((ViewGroup) this.e.getParent()).removeView(this.e.K());
                }
                ViewGroup viewGroup = (ViewGroup) this.f.e;
                View viewK = this.e.K();
                uc50 uc50Var2 = this.f;
                viewGroup.addView(viewK, uc50Var2.c, (ViewGroup.LayoutParams) uc50Var2.d);
                this.f = null;
            } else {
                Activity activity = this.c;
                if (activity.getApplicationContext() != null) {
                    this.e.I0(activity.getApplicationContext());
                }
            }
            this.e = null;
        }
        AdOverlayInfoParcel adOverlayInfoParcel = this.d;
        if (adOverlayInfoParcel != null && (y070Var = adOverlayInfoParcel.d) != null) {
            y070Var.E1(this.x);
        }
        AdOverlayInfoParcel adOverlayInfoParcel2 = this.d;
        if (adOverlayInfoParcel2 == null || (gt40Var = adOverlayInfoParcel2.e) == null) {
            return;
        }
        f4(this.d.e.K(), gt40Var.m0());
    }

    @Override // defpackage.gl40
    public void u1(Bundle bundle) {
        switch (this.y) {
            case 4:
                zvz.N("AdOverlayParcel is null or does not contain valid overlay type.");
                this.x = (byte) 4;
                this.c.finish();
                return;
            default:
                if (!this.s) {
                    this.c.requestWindowFeature(1);
                }
                this.k = bundle != null && bundle.getBoolean("com.google.android.gms.ads.internal.overlay.hasResumed", false);
                try {
                    AdOverlayInfoParcel adOverlayInfoParcelZ = AdOverlayInfoParcel.Z(this.c.getIntent());
                    this.d = adOverlayInfoParcelZ;
                    if (adOverlayInfoParcelZ == null) {
                        throw new s560("Could not get info for ad overlay.");
                    }
                    if (adOverlayInfoParcelZ.x) {
                        this.c.setShowWhenLocked(true);
                    }
                    if (this.d.n.d > 7500000) {
                        this.x = (byte) 4;
                    }
                    if (this.c.getIntent() != null) {
                        this.v = this.c.getIntent().getBooleanExtra("shouldCallOnOverlayOpened", true);
                    }
                    AdOverlayInfoParcel adOverlayInfoParcel = this.d;
                    zzl zzlVar = adOverlayInfoParcel.p;
                    byte b = 2;
                    if (zzlVar != null) {
                        boolean z2 = zzlVar.b;
                        this.l = z2;
                        if (z2) {
                            if (adOverlayInfoParcel.l != 5 && zzlVar.g != -1) {
                                new jp40(this, b).B1();
                            }
                        }
                        zvz.W(e.getMessage());
                        this.x = (byte) 4;
                        this.c.finish();
                        return;
                    }
                    if (adOverlayInfoParcel.l == 5) {
                        this.l = true;
                        if (adOverlayInfoParcel.l != 5) {
                            new jp40(this, b).B1();
                        }
                    } else {
                        this.l = false;
                    }
                    if (bundle == null) {
                        if (this.v) {
                            d150 d150Var = this.d.u;
                            if (d150Var != null) {
                                synchronized (d150Var) {
                                    ScheduledFuture scheduledFuture = d150Var.e;
                                    if (scheduledFuture != null) {
                                        scheduledFuture.cancel(true);
                                    }
                                }
                            }
                            y070 y070Var = this.d.d;
                            if (y070Var != null) {
                                y070Var.i1();
                            }
                        }
                        AdOverlayInfoParcel adOverlayInfoParcel2 = this.d;
                        if (adOverlayInfoParcel2.l != 1) {
                            pq30 pq30Var = adOverlayInfoParcel2.c;
                            if (pq30Var != null) {
                                pq30Var.f0();
                            }
                            o450 o450Var = this.d.v;
                            if (o450Var != null) {
                                o450Var.p0();
                            }
                        }
                    }
                    Activity activity = this.c;
                    AdOverlayInfoParcel adOverlayInfoParcel3 = this.d;
                    qj60 qj60Var = new qj60(activity, adOverlayInfoParcel3.o, adOverlayInfoParcel3.n.b, adOverlayInfoParcel3.t);
                    this.m = qj60Var;
                    qj60Var.setId(1000);
                    g470.A.e.j0(this.c);
                    AdOverlayInfoParcel adOverlayInfoParcel4 = this.d;
                    int i = adOverlayInfoParcel4.l;
                    if (i == 1) {
                        c4(false);
                        return;
                    }
                    if (i == 2) {
                        this.f = new uc50(adOverlayInfoParcel4.e);
                        c4(false);
                        return;
                    } else if (i == 3) {
                        c4(true);
                        return;
                    } else {
                        if (i != 5) {
                            throw new s560("Could not determine ad overlay type.");
                        }
                        c4(false);
                        return;
                    }
                } catch (s560 e) {
                    zvz.W(e.getMessage());
                    this.x = (byte) 4;
                    this.c.finish();
                    return;
                }
                break;
        }
    }

    @Override // defpackage.gl40
    public final void x() {
        this.s = true;
    }

    @Override // defpackage.gl40
    public final void P2() {
    }
}
