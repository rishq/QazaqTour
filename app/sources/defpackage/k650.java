package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.BitmapFactory;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import io.embrace.android.embracesdk.internal.instrumentation.bytecode.OnClickBytecodeEntrypoint;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class k650 extends pd40 implements ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, c750 {
    public static final g260 q;
    public final String c;
    public FrameLayout e;
    public FrameLayout f;
    public final pp40 g;
    public View h;
    public x550 j;
    public t540 k;
    public fd40 m;
    public boolean n;
    public GestureDetector p;
    public HashMap d = new HashMap();
    public h7g l = null;
    public boolean o = false;
    public final int i = 250505300;

    static {
        m160 m160Var = o160.c;
        Object[] objArr = {"2011", "1009", "3010"};
        ro40.c(3, objArr);
        q = o160.s(3, objArr);
    }

    public k650(FrameLayout frameLayout, FrameLayout frameLayout2) {
        String str;
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver viewTreeObserver2 = null;
        this.e = frameLayout;
        this.f = frameLayout2;
        String canonicalName = frameLayout.getClass().getCanonicalName();
        if ("com.google.android.gms.ads.formats.NativeContentAdView".equals(canonicalName)) {
            str = "1007";
        } else if ("com.google.android.gms.ads.formats.NativeAppInstallAdView".equals(canonicalName)) {
            str = "2009";
        } else {
            "com.google.android.gms.ads.formats.UnifiedNativeAdView".equals(canonicalName);
            str = "3012";
        }
        this.c = str;
        w5u w5uVar = g470.A.z;
        aq40 aq40Var = new aq40(frameLayout, this);
        View view = (View) ((WeakReference) aq40Var.c).get();
        ViewTreeObserver viewTreeObserver3 = (view == null || (viewTreeObserver3 = view.getViewTreeObserver()) == null || !viewTreeObserver3.isAlive()) ? null : viewTreeObserver3;
        if (viewTreeObserver3 != null) {
            aq40Var.V1(viewTreeObserver3);
        }
        bq40 bq40Var = new bq40(frameLayout, this);
        View view2 = (View) ((WeakReference) bq40Var.c).get();
        if (view2 != null && (viewTreeObserver = view2.getViewTreeObserver()) != null && viewTreeObserver.isAlive()) {
            viewTreeObserver2 = viewTreeObserver;
        }
        if (viewTreeObserver2 != null) {
            bq40Var.V1(viewTreeObserver2);
        }
        this.g = qp40.f;
        this.k = new t540(this.e.getContext(), this.e);
        frameLayout.setOnTouchListener(this);
        frameLayout.setOnClickListener(this);
    }

    @Override // defpackage.qd40
    public final synchronized void A1(String str, h7g h7gVar) {
        E3((View) ngn.E3(h7gVar), str);
    }

    @Override // defpackage.c750
    public final synchronized void E3(View view, String str) {
        if (!this.o) {
            HashMap map = this.d;
            if (view == null) {
                map.remove(str);
                return;
            }
            map.put(str, new WeakReference(view));
            if (!"1098".equals(str) && !"3011".equals(str)) {
                if (ym40.j(this.i)) {
                    view.setOnTouchListener(this);
                }
                view.setClickable(true);
                view.setOnClickListener(this);
            }
        }
    }

    @Override // defpackage.qd40
    public final synchronized void L0(h7g h7gVar) {
        x550 x550Var = this.j;
        View view = (View) ngn.E3(h7gVar);
        synchronized (x550Var) {
            x550Var.l.k(view);
        }
    }

    @Override // defpackage.qd40
    public final synchronized void W2(ngn ngnVar, int i) {
    }

    @Override // defpackage.qd40
    public final synchronized void Z1(h7g h7gVar) {
        if (this.o) {
            return;
        }
        Object objE3 = ngn.E3(h7gVar);
        if (!(objE3 instanceof x550)) {
            zvz.W("Not an instance of native engine. This is most likely a transient error");
            return;
        }
        x550 x550Var = this.j;
        if (x550Var != null) {
            x550Var.g(this);
        }
        synchronized (this) {
            this.g.execute(new o340(this, (byte) 26));
            x550 x550Var2 = (x550) objE3;
            this.j = x550Var2;
            x550Var2.f(this);
            this.j.e(this.e);
            x550 x550Var3 = this.j;
            FrameLayout frameLayout = this.f;
            lg50 lg50VarO = x550Var3.k.o();
            if (x550Var3.n.c() && lg50VarO != null && frameLayout != null) {
                u4u u4uVar = g470.A.v;
                u4u.p(new z250(lg50VarO.a, frameLayout, (byte) 5));
            }
            if (this.n) {
                z550 z550Var = this.j.C;
                fd40 fd40Var = this.m;
                synchronized (z550Var) {
                    z550Var.a = fd40Var;
                }
            }
            if (((Boolean) qb40.d.c.a(xa40.Q3)).booleanValue() && !TextUtils.isEmpty(this.j.n.b())) {
                b4(this.j.n.b());
            }
            c4();
        }
    }

    @Override // defpackage.c750
    public final synchronized String a() {
        return this.c;
    }

    public final synchronized void b4(String str) {
        DisplayMetrics displayMetrics;
        try {
            View frameLayout = new FrameLayout(this.f.getContext());
            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            Context context = this.f.getContext();
            frameLayout.setClickable(false);
            frameLayout.setFocusable(false);
            if (!TextUtils.isEmpty(str)) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                Resources resources = context.getResources();
                if (resources != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
                    try {
                        byte[] bArrDecode = Base64.decode(str, 0);
                        BitmapDrawable bitmapDrawable = new BitmapDrawable(BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length));
                        bitmapDrawable.setTargetDensity(displayMetrics.densityDpi);
                        Shader.TileMode tileMode = Shader.TileMode.REPEAT;
                        bitmapDrawable.setTileModeXY(tileMode, tileMode);
                        frameLayout.setBackground(bitmapDrawable);
                    } catch (IllegalArgumentException e) {
                        zvz.X("Encountered invalid base64 watermark.", e);
                    }
                }
            }
            this.f.addView(frameLayout);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void c4() {
        int iB;
        if (((Boolean) qb40.d.c.a(xa40.gb)).booleanValue()) {
            x550 x550Var = this.j;
            synchronized (x550Var) {
                iB = x550Var.l.b();
            }
            if (iB != 0) {
                this.p = new GestureDetector(this.e.getContext(), new q650(this.j, this));
            }
        }
    }

    @Override // defpackage.c750
    public final /* synthetic */ View d() {
        return this.e;
    }

    @Override // defpackage.c750
    public final t540 e() {
        return this.k;
    }

    @Override // defpackage.c750
    public final FrameLayout h() {
        return this.f;
    }

    @Override // defpackage.c750
    public final h7g j() {
        return this.l;
    }

    @Override // defpackage.qd40
    public final void l2(h7g h7gVar) {
        onTouch(this.e, (MotionEvent) ngn.E3(h7gVar));
    }

    @Override // defpackage.c750
    public final synchronized Map m() {
        return this.d;
    }

    @Override // defpackage.c750
    public final synchronized View n3(String str) {
        WeakReference weakReference;
        if (!this.o && (weakReference = (WeakReference) this.d.get(str)) != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // defpackage.c750
    public final synchronized Map o() {
        return this.d;
    }

    @Override // android.view.View.OnClickListener
    public final synchronized void onClick(View view) {
        boolean zH;
        OnClickBytecodeEntrypoint.onClick(view);
        x550 x550Var = this.j;
        if (x550Var != null) {
            synchronized (x550Var) {
                zH = x550Var.l.H();
            }
            if (zH) {
                x550 x550Var2 = this.j;
                synchronized (x550Var2) {
                    x550Var2.l.e();
                }
                this.j.c(view, this.e, m(), o(), false);
            }
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final synchronized void onGlobalLayout() {
        x550 x550Var = this.j;
        if (x550Var != null) {
            FrameLayout frameLayout = this.e;
            x550Var.b(frameLayout, m(), o(), x550.h(frameLayout));
        }
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final synchronized void onScrollChanged() {
        x550 x550Var = this.j;
        if (x550Var != null) {
            FrameLayout frameLayout = this.e;
            x550Var.b(frameLayout, m(), o(), x550.h(frameLayout));
        }
    }

    @Override // android.view.View.OnTouchListener
    public final synchronized boolean onTouch(View view, MotionEvent motionEvent) {
        int iB;
        x550 x550Var = this.j;
        if (x550Var != null) {
            FrameLayout frameLayout = this.e;
            synchronized (x550Var) {
                x550Var.l.l(frameLayout, motionEvent);
            }
            if (((Boolean) qb40.d.c.a(xa40.gb)).booleanValue() && this.p != null) {
                x550 x550Var2 = this.j;
                synchronized (x550Var2) {
                    iB = x550Var2.l.b();
                }
                if (iB != 0) {
                    this.p.onTouchEvent(motionEvent);
                }
            }
        }
        return false;
    }

    @Override // defpackage.qd40
    public final synchronized void p() {
        try {
            if (this.o) {
                return;
            }
            x550 x550Var = this.j;
            if (x550Var != null) {
                x550Var.g(this);
                this.j = null;
            }
            this.d.clear();
            this.e.removeAllViews();
            this.f.removeAllViews();
            this.d = null;
            this.e = null;
            this.f = null;
            this.h = null;
            this.k = null;
            this.o = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.c750
    public final synchronized Map r() {
        return null;
    }

    @Override // defpackage.c750
    public final synchronized JSONObject s() {
        JSONObject jSONObjectU;
        x550 x550Var = this.j;
        if (x550Var == null) {
            return null;
        }
        FrameLayout frameLayout = this.e;
        Map mapM = m();
        Map mapO = o();
        synchronized (x550Var) {
            jSONObjectU = x550Var.l.u(frameLayout, mapM, mapO, x550Var.j());
        }
        return jSONObjectU;
    }

    @Override // defpackage.c750
    public final synchronized JSONObject u() {
        JSONObject jSONObjectR;
        x550 x550Var = this.j;
        if (x550Var == null) {
            return null;
        }
        FrameLayout frameLayout = this.e;
        Map mapM = m();
        Map mapO = o();
        synchronized (x550Var) {
            jSONObjectR = x550Var.l.r(frameLayout, mapM, mapO, x550Var.j());
        }
        return jSONObjectR;
    }

    @Override // defpackage.qd40
    public final synchronized void u0(fd40 fd40Var) {
        if (!this.o) {
            this.n = true;
            this.m = fd40Var;
            x550 x550Var = this.j;
            if (x550Var != null) {
                z550 z550Var = x550Var.C;
                synchronized (z550Var) {
                    z550Var.a = fd40Var;
                }
            }
        }
    }

    @Override // defpackage.qd40
    public final synchronized void w0(h7g h7gVar) {
        if (this.o) {
            return;
        }
        this.l = h7gVar;
    }

    @Override // defpackage.qd40
    public final synchronized h7g z(String str) {
        return new ngn(n3(str));
    }
}
