package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.internal.ads.zzcec;
import io.netty.handler.codec.http.HttpConstants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class x550 extends cz40 {
    public static final /* synthetic */ int G = 0;
    public final VersionInfoParcel A;
    public final Context B;
    public final z550 C;
    public final nj50 D;
    public final HashMap E;
    public final ArrayList F;
    public final Executor j;
    public final b650 k;
    public final e650 l;
    public final n650 m;
    public final d650 n;
    public final h650 o;
    public final pl60 p;
    public final pl60 q;
    public final pl60 r;
    public final pl60 s;
    public final pl60 t;
    public c750 u;
    public boolean v;
    public boolean w;
    public boolean x;
    public final lo40 y;
    public final x340 z;

    static {
        m160 m160Var = o160.c;
        Object[] objArr = {"3010", "3008", "1005", "1009", "2011", "2007"};
        ro40.c(6, objArr);
        o160.s(6, objArr);
    }

    public x550(dl dlVar, Executor executor, b650 b650Var, e650 e650Var, n650 n650Var, d650 d650Var, h650 h650Var, pl60 pl60Var, pl60 pl60Var2, pl60 pl60Var3, pl60 pl60Var4, pl60 pl60Var5, lo40 lo40Var, x340 x340Var, VersionInfoParcel versionInfoParcel, Context context, z550 z550Var, nj50 nj50Var) {
        super(dlVar);
        this.j = executor;
        this.k = b650Var;
        this.l = e650Var;
        this.m = n650Var;
        this.n = d650Var;
        this.o = h650Var;
        this.p = pl60Var;
        this.q = pl60Var2;
        this.r = pl60Var3;
        this.s = pl60Var4;
        this.t = pl60Var5;
        this.y = lo40Var;
        this.z = x340Var;
        this.A = versionInfoParcel;
        this.B = context;
        this.C = z550Var;
        this.D = nj50Var;
        this.E = new HashMap();
        this.F = new ArrayList();
    }

    public static boolean h(View view) {
        qa40 qa40Var = xa40.ka;
        qb40 qb40Var = qb40.d;
        if (!((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
            return view.isShown() && view.getGlobalVisibleRect(new Rect(), new Point());
        }
        m170 m170Var = g470.A.c;
        long J = m170.J(view);
        if (view.isShown() && view.getGlobalVisibleRect(new Rect(), new Point())) {
            return J >= ((long) ((Integer) qb40Var.c.a(xa40.la)).intValue());
        }
        return false;
    }

    @Override // defpackage.cz40
    public final void a() {
        u550 u550Var = new u550(this, (byte) 0);
        Executor executor = this.j;
        executor.execute(u550Var);
        if (this.k.g() != 7) {
            e650 e650Var = this.l;
            Objects.requireNonNull(e650Var);
            executor.execute(new o340(e650Var, (byte) 25));
        }
        super.a();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0048 A[Catch: all -> 0x0044, TryCatch #0 {all -> 0x0044, blocks: (B:3:0x0001, B:6:0x0007, B:8:0x0019, B:10:0x001f, B:11:0x0029, B:13:0x002f, B:19:0x0048, B:22:0x005c, B:23:0x0064, B:25:0x006a, B:27:0x007e, B:29:0x0084, B:34:0x008b), top: B:39:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x006a A[Catch: all -> 0x0044, TryCatch #0 {all -> 0x0044, blocks: (B:3:0x0001, B:6:0x0007, B:8:0x0019, B:10:0x001f, B:11:0x0029, B:13:0x002f, B:19:0x0048, B:22:0x005c, B:23:0x0064, B:25:0x006a, B:27:0x007e, B:29:0x0084, B:34:0x008b), top: B:39:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x008b A[Catch: all -> 0x0044, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0044, blocks: (B:3:0x0001, B:6:0x0007, B:8:0x0019, B:10:0x001f, B:11:0x0029, B:13:0x002f, B:19:0x0048, B:22:0x005c, B:23:0x0064, B:25:0x006a, B:27:0x007e, B:29:0x0084, B:34:0x008b), top: B:39:0x0001 }] */
    public final synchronized void b(View view, Map map, Map map2, boolean z) {
        Iterator it;
        View view2;
        try {
            if (!this.w) {
                if (((Boolean) qb40.d.c.a(xa40.J1)).booleanValue() && this.b.k0) {
                    Iterator it2 = this.E.keySet().iterator();
                    while (it2.hasNext()) {
                        if (!((Boolean) this.E.get((String) it2.next())).booleanValue()) {
                        }
                    }
                    if (!z) {
                        l(view, map, map2);
                        return;
                    }
                    if (((Boolean) qb40.d.c.a(xa40.P3)).booleanValue()) {
                        it = map.entrySet().iterator();
                        while (it.hasNext()) {
                            view2 = (View) ((WeakReference) ((Map.Entry) it.next()).getValue()).get();
                            if (view2 == null) {
                            }
                        }
                    }
                } else {
                    if (!z) {
                        l(view, map, map2);
                        return;
                    }
                    if (((Boolean) qb40.d.c.a(xa40.P3)).booleanValue() && map != null) {
                        it = map.entrySet().iterator();
                        while (it.hasNext()) {
                            view2 = (View) ((WeakReference) ((Map.Entry) it.next()).getValue()).get();
                            if (view2 == null && h(view2)) {
                                l(view, map, map2);
                                return;
                            }
                        }
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003e A[Catch: all -> 0x005a, TryCatch #0 {, blocks: (B:3:0x0001, B:6:0x000b, B:9:0x0012, B:11:0x001a, B:14:0x0027, B:15:0x002c, B:17:0x003e, B:20:0x0047, B:22:0x004d), top: B:31:0x0001, inners: #1 }] */
    public final synchronized void c(View view, View view2, Map map, Map map2, boolean z) {
        b650 b650Var;
        gt40 gt40VarM;
        n650 n650Var = this.m;
        c750 c750Var = this.u;
        y650 y650Var = n650Var.e;
        if (c750Var == null || y650Var == null || c750Var.h() == null || !n650Var.c.f()) {
            this.l.d(view, view2, map, map2, z, j());
            if (this.x) {
                b650Var = this.k;
                if (b650Var.m() != null && (gt40VarM = b650Var.m()) != null) {
                    gt40VarM.c("onSdkAdUserInteractionClick", new j52(0));
                    return;
                }
            }
            return;
        }
        try {
            c750Var.h().addView(y650Var.a());
        } catch (zzcec e) {
            zvz.O("web view can not be obtained", e);
        }
        this.l.d(view, view2, map, map2, z, j());
        if (this.x) {
            b650Var = this.k;
            if (b650Var.m() != null) {
                gt40VarM.c("onSdkAdUserInteractionClick", new j52(0));
                return;
            }
        }
        return;
        throw th;
    }

    public final synchronized void d(final View view, final int i) {
        if (((Boolean) qb40.d.c.a(xa40.gb)).booleanValue()) {
            c750 c750Var = this.u;
            if (c750Var == null) {
                zvz.R("Ad should be associated with an ad view before calling performClickForCustomGesture()");
            } else {
                final boolean z = c750Var instanceof j650;
                this.j.execute(new Runnable() { // from class: v550
                    @Override // java.lang.Runnable
                    public final void run() {
                        x550 x550Var = this.b;
                        c750 c750Var2 = x550Var.u;
                        if (c750Var2 == null) {
                            zvz.R("Ad should be associated with an ad view before calling performClickForCustomGesture()");
                            return;
                        }
                        x550Var.l.g(view, c750Var2.d(), x550Var.u.m(), x550Var.u.o(), z, x550Var.j(), i);
                    }
                });
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e(View view) {
        sp40 sp40Var;
        b650 b650Var = this.k;
        if (!((Boolean) qb40.d.c.a(xa40.b5)).booleanValue() || b650Var.g() == 3) {
            m(view, b650Var.o());
            return;
        }
        synchronized (b650Var) {
            sp40Var = b650Var.n;
        }
        if (sp40Var == null) {
            return;
        }
        ne20 ne20Var = new ne20(this, view, false, (byte) 15);
        sp40Var.k(new d660(sp40Var, ne20Var, 0 == true ? 1 : 0), this.j);
    }

    public final synchronized void f(c750 c750Var) {
        if (((Boolean) qb40.d.c.a(xa40.H1)).booleanValue()) {
            m170.l.post(new a6e(this, c750Var, (byte) 29));
        } else {
            n(c750Var);
        }
    }

    public final synchronized void g(c750 c750Var) {
        if (((Boolean) qb40.d.c.a(xa40.H1)).booleanValue()) {
            m170.l.post(new b6e(this, c750Var, (byte) 29));
        } else {
            o(c750Var);
        }
    }

    public final synchronized boolean i(Bundle bundle) {
        if (this.w) {
            return true;
        }
        boolean zM = this.l.m(bundle);
        this.w = zM;
        return zM;
    }

    public final synchronized ImageView.ScaleType j() {
        c750 c750Var = this.u;
        if (c750Var == null) {
            zvz.R("Ad should be associated with an ad view before calling getMediaviewScaleType()");
            return null;
        }
        h7g h7gVarJ = c750Var.j();
        if (h7gVarJ != null) {
            return (ImageView.ScaleType) ngn.E3(h7gVarJ);
        }
        return n650.k;
    }

    public final void k() {
        lpi lpiVar;
        if (!((Boolean) qb40.d.c.a(xa40.b5)).booleanValue()) {
            r("Google", true);
            return;
        }
        b650 b650Var = this.k;
        synchronized (b650Var) {
            lpiVar = b650Var.m;
        }
        if (lpiVar == null) {
            return;
        }
        yg20 yg20Var = new yg20(this, HttpConstants.CR);
        lpiVar.k(new d660(lpiVar, yg20Var, (byte) 0), this.j);
    }

    public final synchronized void l(View view, Map map, Map map2) {
        this.m.a(this.u);
        this.l.a(view, map, map2, j());
        this.w = true;
    }

    public final void m(View view, lg50 lg50Var) {
        gt40 gt40VarL = this.k.l();
        if (!this.n.c() || lg50Var == null || gt40VarL == null || view == null) {
            return;
        }
        u4u u4uVar = g470.A.v;
        u4u.j(lg50Var.a, view);
    }

    public final synchronized void n(c750 c750Var) {
        Iterator<String> itKeys;
        View view;
        q340 q340Var;
        try {
            if (!this.v) {
                this.u = c750Var;
                n650 n650Var = this.m;
                n650Var.g.execute(new m650((Object) n650Var, (Object) c750Var, (byte) 0));
                this.l.n(c750Var.d(), c750Var.o(), c750Var.r(), c750Var, c750Var);
                qa40 qa40Var = xa40.B2;
                qb40 qb40Var = qb40.d;
                if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue() && (q340Var = this.z.b) != null) {
                    q340Var.a(c750Var.d());
                }
                if (((Boolean) qb40Var.c.a(xa40.J1)).booleanValue()) {
                    fp50 fp50Var = this.b;
                    if (fp50Var.k0 && (itKeys = fp50Var.j0.keys()) != null) {
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            c750 c750Var2 = this.u;
                            WeakReference weakReference = c750Var2 == null ? null : (WeakReference) c750Var2.m().get(next);
                            this.E.put(next, Boolean.FALSE);
                            if (weakReference != null && (view = (View) weakReference.get()) != null) {
                                t540 t540Var = new t540(this.B, view);
                                this.F.add(t540Var);
                                t540Var.m.add(new w550(this, next));
                                t540Var.c(3);
                            }
                        }
                    }
                }
                if (c750Var.e() != null) {
                    t540 t540VarE = c750Var.e();
                    t540VarE.m.add(this.y);
                    t540VarE.c(3);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void o(c750 c750Var) {
        View viewD = c750Var.d();
        c750Var.m();
        this.l.o(viewD);
        if (c750Var.h() != null) {
            c750Var.h().setClickable(false);
            c750Var.h().removeAllViews();
        }
        if (c750Var.e() != null) {
            t540 t540VarE = c750Var.e();
            t540VarE.m.remove(this.y);
        }
        this.u = null;
    }

    public final synchronized void p() {
        byte b = 1;
        this.v = true;
        this.j.execute(new u550(this, b));
        m150 m150Var = this.c;
        m150Var.getClass();
        m150Var.R1(new ho3(null, (byte) 3));
    }

    public final lg50 r(String str, boolean z) {
        boolean z2;
        boolean z3;
        String str2;
        gg50 gg50Var;
        fg50 fg50Var;
        lg50 lg50Var;
        Object objA;
        String str3;
        if (this.n.c() && !TextUtils.isEmpty(str)) {
            b650 b650Var = this.k;
            gt40 gt40VarL = b650Var.l();
            gt40 gt40VarM = b650Var.m();
            if (gt40VarL == null && gt40VarM == null) {
                zvz.W("Omid display and video webview are null. Skipping initialization.");
                return null;
            }
            this.n.a();
            int iO = this.n.a().o();
            int i = iO - 1;
            if (i != 0) {
                if (i != 1) {
                    if (iO != 1) {
                        str3 = iO != 2 ? "UNKNOWN" : "DISPLAY";
                    } else {
                        str3 = "VIDEO";
                    }
                    zvz.W("Unknown omid media type: " + str3 + ". Not initializing Omid.");
                    return null;
                }
                if (gt40VarL == null) {
                    zvz.W("Omid media type was display but there was no display webview.");
                    return null;
                }
                z3 = false;
                z2 = true;
            } else if (gt40VarM != null) {
                z2 = false;
                z3 = true;
            } else {
                zvz.W("Omid media type was video but there was no video webview.");
            }
            if (z2) {
                str2 = null;
            } else {
                str2 = "javascript";
                gt40VarL = gt40VarM;
            }
            if (gt40VarL == null) {
                zvz.W("Webview is null in InternalNativeAd");
                return null;
            }
            Context context = this.B;
            u4u u4uVar = g470.A.v;
            if (!u4u.l(context)) {
                zvz.W("Failed to initialize omid in InternalNativeAd");
                return null;
            }
            VersionInfoParcel versionInfoParcel = this.A;
            String str4 = versionInfoParcel.c + "." + versionInfoParcel.d;
            if (z3) {
                fg50Var = fg50.VIDEO;
                gg50Var = gg50.DEFINED_BY_JAVASCRIPT;
            } else {
                b650 b650Var2 = this.k;
                fg50 fg50Var2 = fg50.NATIVE_DISPLAY;
                gg50Var = b650Var2.g() == 3 ? gg50.UNSPECIFIED : gg50.ONE_PIXEL;
                fg50Var = fg50Var2;
            }
            WebView webViewU = gt40VarL.u();
            String str5 = this.b.l0;
            if (((Boolean) qb40.d.c.a(xa40.U4)).booleanValue() && nn1.k.c) {
                try {
                    objA = new eg50(str, str4, str2, fg50Var, webViewU, str5, gg50Var).a();
                } catch (RuntimeException e) {
                    g470.A.g.g("omid exception", e);
                    objA = null;
                }
                lg50Var = (lg50) objA;
            } else {
                lg50Var = null;
            }
            if (lg50Var == null) {
                zvz.W("Failed to create omid session in InternalNativeAd");
                return null;
            }
            b650 b650Var3 = this.k;
            synchronized (b650Var3) {
                b650Var3.l = lg50Var;
            }
            gt40VarL.Z0(lg50Var);
            if (z3) {
                xt50 xt50Var = lg50Var.a;
                if (gt40VarM != null) {
                    u4u.j(xt50Var, gt40VarM.K());
                }
                this.x = true;
            }
            if (z) {
                u4u.k(lg50Var.a);
                gt40VarL.c("onSdkLoaded", new j52(0));
            }
            return lg50Var;
        }
        return null;
    }
}
