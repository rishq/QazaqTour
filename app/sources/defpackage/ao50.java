package defpackage;

import android.app.KeyguardManager;
import android.content.Context;
import android.os.Bundle;
import android.os.PowerManager;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.client.zzr;
import java.util.HashSet;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ao50 {
    public final Context a;
    public final Executor b;
    public final av40 c;
    public final mj50 d;
    public final oj50 e;
    public final FrameLayout f;
    public eb40 g;
    public final c250 h;
    public final is50 i;
    public final u250 j;
    public final cq50 k;
    public qr50 l;
    public boolean m;
    public zze n;
    public uj50 o;

    public ao50(Context context, Executor executor, zzr zzrVar, av40 av40Var, mj50 mj50Var, oj50 oj50Var, cq50 cq50Var, u250 u250Var) {
        this.a = context;
        this.b = executor;
        this.c = av40Var;
        this.d = mj50Var;
        this.e = oj50Var;
        this.k = cq50Var;
        this.h = new c250((ScheduledExecutorService) av40Var.d.g(), (vl8) av40Var.f.g());
        this.i = av40Var.c();
        this.f = new FrameLayout(context);
        this.j = u250Var;
        cq50Var.b = zzrVar;
        this.m = true;
        this.n = null;
        this.o = null;
    }

    public final boolean a() {
        qr50 qr50Var = this.l;
        return (qr50Var == null || qr50Var.d.isDone()) ? false : true;
    }

    public final boolean b(zzm zzmVar, String str, tj50 tj50Var, uj50 uj50Var) {
        fv40 fv40Var;
        byte b = 7;
        byte b2 = 0;
        Executor executor = this.b;
        if (str == null) {
            zvz.T("Ad unit ID should not be null for banner ad.");
            executor.execute(new kd50(this, b));
            return false;
        }
        boolean zA = a();
        cq50 cq50Var = this.k;
        if (!zA) {
            qa40 qa40Var = xa40.C8;
            qb40 qb40Var = qb40.d;
            boolean zBooleanValue = ((Boolean) qb40Var.c.a(qa40Var)).booleanValue();
            av40 av40Var = this.c;
            if (zBooleanValue && zzmVar.g) {
                ((ec50) av40Var.v.g()).f(true);
            }
            Pair pair = new Pair(fa50.PUBLIC_API_CALL.zza(), Long.valueOf(zzmVar.A));
            String strZza = fa50.DYNAMITE_ENTER.zza();
            g470.A.getClass();
            Bundle bundleA = ha50.a(pair, new Pair(strZza, Long.valueOf(System.currentTimeMillis())));
            cq50Var.c = str;
            cq50Var.a = zzmVar;
            cq50Var.t = bundleA;
            dq50 dq50VarA = cq50Var.a();
            int iC = gs50.c(dq50VarA);
            Context context = this.a;
            ds50 ds50VarC = cs50.c(context, iC, 3, zzmVar);
            boolean zBooleanValue2 = ((Boolean) ic40.d.e()).booleanValue();
            hs50 hs50Var = null;
            mj50 mj50Var = this.d;
            if (!zBooleanValue2 || !cq50Var.b.l) {
                boolean zBooleanValue3 = ((Boolean) qb40Var.c.a(xa40.O7)).booleanValue();
                byte b3 = 14;
                FrameLayout frameLayout = this.f;
                u250 u250Var = this.j;
                c250 c250Var = this.h;
                if (zBooleanValue3) {
                    av40 av40Var2 = av40Var.b;
                    m050 m050Var = new m050();
                    m050Var.a = context;
                    m050Var.b = dq50VarA;
                    m050 m050Var2 = new m050(m050Var);
                    e18 e18Var = new e18();
                    e18Var.g(mj50Var, executor);
                    e18Var.h(mj50Var, executor);
                    b350 b350Var = new b350(e18Var);
                    xi50 xi50Var = new xi50(this.g, b2);
                    i550 i550Var = new i550(h650.h, hs50Var, b2);
                    ne20 ne20Var = new ne20(c250Var, u250Var, b3);
                    fv40Var = new fv40(av40Var2, new gfz(frameLayout, (byte) 14), i550Var, new kdw((byte) 23), b350Var, m050Var2, new gfz((byte) 22), xi50Var, ne20Var, null, null);
                } else {
                    av40 av40Var3 = av40Var.b;
                    m050 m050Var3 = new m050();
                    m050Var3.a = context;
                    m050Var3.b = dq50VarA;
                    m050 m050Var4 = new m050(m050Var3);
                    e18 e18Var2 = new e18();
                    HashSet hashSet = (HashSet) e18Var2.c;
                    e18Var2.g(mj50Var, executor);
                    hashSet.add(new i450(mj50Var, executor));
                    hashSet.add(new i450(this.e, executor));
                    e18Var2.i(mj50Var, executor);
                    ((HashSet) e18Var2.e).add(new i450(mj50Var, executor));
                    ((HashSet) e18Var2.d).add(new i450(mj50Var, executor));
                    ((HashSet) e18Var2.g).add(new i450(mj50Var, executor));
                    e18Var2.f(mj50Var, executor);
                    e18Var2.h(mj50Var, executor);
                    ((HashSet) e18Var2.o).add(new i450(mj50Var, executor));
                    b350 b350Var2 = new b350(e18Var2);
                    xi50 xi50Var2 = new xi50(this.g, b2);
                    i550 i550Var2 = new i550(h650.h, hs50Var, b2);
                    ne20 ne20Var2 = new ne20(c250Var, u250Var, (byte) 14);
                    fv40Var = new fv40(av40Var3, new gfz(frameLayout, (byte) 14), i550Var2, new kdw((byte) 23), b350Var2, m050Var4, new gfz((byte) 22), xi50Var2, ne20Var2, null, null);
                }
                if (((Boolean) xb40.c.e()).booleanValue()) {
                    hs50Var = (hs50) fv40Var.D.g();
                    hs50Var.i(3);
                    hs50Var.b(zzmVar.q);
                    hs50Var.f(zzmVar.n);
                }
                this.o = uj50Var;
                nz40 nz40Var = (nz40) fv40Var.N.g();
                qr50 qr50VarA = nz40Var.a(nz40Var.b());
                this.l = qr50VarA;
                fv40 fv40Var2 = fv40Var;
                qr50VarA.k(new d660(qr50VarA, new gi40(this, hs50Var, ds50VarC, fv40Var2, (byte) 12), b2), executor);
                return true;
            }
            if (mj50Var != null) {
                mj50Var.b1(qq50.e(7, null, null));
            }
        } else if (!cq50Var.p) {
            this.m = true;
            return false;
        }
        return false;
    }

    public final void c() {
        synchronized (this) {
            try {
                qr50 qr50Var = this.l;
                if (qr50Var != null && qr50Var.d.isDone()) {
                    try {
                        cy40 cy40Var = (cy40) this.l.d.get();
                        this.l = null;
                        this.f.removeAllViews();
                        cy40Var.getClass();
                        ViewParent parent = cy40Var.k.getParent();
                        if (parent instanceof ViewGroup) {
                            zvz.W("Banner view provided from " + cy40Var.f.b + " already has a parent view. Removing its old parent.");
                            ((ViewGroup) parent).removeView(cy40Var.k);
                        }
                        qa40 qa40Var = xa40.O7;
                        qb40 qb40Var = qb40.d;
                        if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
                            qvy qvyVar = cy40Var.g.b;
                            mj50 mj50Var = this.d;
                            m250 m250Var = (m250) qvyVar.c;
                            m250Var.c = mj50Var;
                            m250Var.d = this.e;
                        }
                        this.f.addView(cy40Var.k);
                        uj50 uj50Var = this.o;
                        if (uj50Var != null) {
                            uj50Var.k(cy40Var);
                        }
                        if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
                            Executor executor = this.b;
                            mj50 mj50Var2 = this.d;
                            Objects.requireNonNull(mj50Var2);
                            executor.execute(new kd50((Object) mj50Var2, (byte) 6));
                        }
                        int i = ((hp50) cy40Var.a.b.d).d;
                        if (i >= 0) {
                            this.m = false;
                            this.h.V1(i);
                            this.h.W1(cy40Var.b());
                        } else {
                            this.m = true;
                            this.h.V1(cy40Var.b());
                        }
                    } catch (InterruptedException e) {
                        e = e;
                        e();
                        zvz.O("Error occurred while refreshing the ad. Making a new ad request.", e);
                        this.m = true;
                        this.h.i();
                    } catch (ExecutionException e2) {
                        e = e2;
                        e();
                        zvz.O("Error occurred while refreshing the ad. Making a new ad request.", e);
                        this.m = true;
                        this.h.i();
                    }
                } else if (this.l != null) {
                    zvz.N("Show timer went off but there is an ongoing ad request.");
                    this.m = true;
                } else {
                    zvz.N("No ad request was in progress or an ad was cached when show timer went off. Hence requesting a new ad.");
                    this.m = true;
                    this.h.i();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean d() {
        Object parent = this.f.getParent();
        if (!(parent instanceof View)) {
            return false;
        }
        View view = (View) parent;
        m170 m170Var = g470.A.c;
        Context context = view.getContext();
        Context applicationContext = context.getApplicationContext();
        KeyguardManager keyguardManager = null;
        PowerManager powerManager = applicationContext != null ? (PowerManager) applicationContext.getSystemService("power") : null;
        Object systemService = context.getSystemService("keyguard");
        if (systemService != null && (systemService instanceof KeyguardManager)) {
            keyguardManager = (KeyguardManager) systemService;
        }
        return m170.o(view, powerManager, keyguardManager);
    }

    public final void e() {
        this.l = null;
        zze zzeVar = this.n;
        this.n = null;
        if (((Boolean) qb40.d.c.a(xa40.O7)).booleanValue() && zzeVar != null) {
            this.b.execute(new m650((Object) this, (Object) zzeVar, (byte) 6));
        }
        uj50 uj50Var = this.o;
        if (uj50Var != null) {
            uj50Var.mo424b();
        }
    }
}
