package defpackage;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class y4f implements rvu, t4o, a0b {
    public static final String p = tgj.f("GreedyScheduler");
    public final Context b;
    public final vt8 d;
    public boolean e;
    public final wbr h;
    public final s39 i;
    public final kt5 j;
    public Boolean l;
    public final p410 m;
    public final iey n;
    public final m930 o;
    public final HashMap c = new HashMap();
    public final Object f = new Object();
    public final s39 g = new s39((byte) 22);
    public final HashMap k = new HashMap();

    public y4f(Context context, kt5 kt5Var, bfz bfzVar, wbr wbrVar, s39 s39Var, iey ieyVar) {
        this.b = context;
        un8 un8Var = kt5Var.e;
        this.d = new vt8(this, un8Var, kt5Var.c);
        this.o = new m930(un8Var, s39Var);
        this.n = ieyVar;
        this.m = new p410(bfzVar);
        this.j = kt5Var;
        this.h = wbrVar;
        this.i = s39Var;
    }

    @Override // defpackage.a0b
    public final void a(r830 r830Var, boolean z) {
        m7h m7hVar;
        o4x o4xVarK = this.g.K(r830Var);
        if (o4xVarK != null) {
            this.o.f(o4xVarK);
        }
        synchronized (this.f) {
            m7hVar = (m7h) this.c.remove(r830Var);
        }
        if (m7hVar != null) {
            tgj.d().a(p, "Stopping tracking for " + r830Var);
            m7hVar.a(null);
        }
        if (z) {
            return;
        }
        synchronized (this.f) {
            this.k.remove(r830Var);
        }
    }

    @Override // defpackage.rvu
    public final void b(String str) {
        Runnable runnable;
        Boolean boolValueOf = this.l;
        if (boolValueOf == null) {
            int i = rbr.a;
            Context context = this.b;
            context.getClass();
            this.j.getClass();
            boolValueOf = Boolean.valueOf(Intrinsics.f(vh1.a.a(), context.getApplicationInfo().processName));
            this.l = boolValueOf;
        }
        boolean zBooleanValue = boolValueOf.booleanValue();
        String str2 = p;
        if (!zBooleanValue) {
            tgj.d().e(str2, "Ignoring schedule request in non-main process");
            return;
        }
        if (!this.e) {
            this.h.a(this);
            this.e = true;
        }
        tgj.d().a(str2, "Cancelling work ID " + str);
        vt8 vt8Var = this.d;
        if (vt8Var != null && (runnable = (Runnable) vt8Var.c.remove(str)) != null) {
            ((Handler) vt8Var.b.c).removeCallbacks(runnable);
        }
        for (o4x o4xVar : this.g.L(str)) {
            this.o.f(o4xVar);
            s39 s39Var = this.i;
            s39Var.getClass();
            s39Var.P(o4xVar, -512);
        }
    }

    @Override // defpackage.rvu
    public final void c(t930... t930VarArr) {
        long jMax;
        Boolean boolValueOf = this.l;
        if (boolValueOf == null) {
            Context context = this.b;
            kt5 kt5Var = this.j;
            int i = rbr.a;
            context.getClass();
            kt5Var.getClass();
            boolValueOf = Boolean.valueOf(Intrinsics.f(vh1.a.a(), context.getApplicationInfo().processName));
            this.l = boolValueOf;
        }
        if (!boolValueOf.booleanValue()) {
            tgj.d().e(p, "Ignoring schedule request in a secondary process");
            return;
        }
        if (!this.e) {
            this.h.a(this);
            this.e = true;
        }
        HashSet<t930> hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (t930 t930Var : t930VarArr) {
            if (!this.g.y(ghz.c(t930Var))) {
                synchronized (this.f) {
                    try {
                        r830 r830VarC = ghz.c(t930Var);
                        x4f x4fVar = (x4f) this.k.get(r830VarC);
                        if (x4fVar == null) {
                            int i2 = t930Var.k;
                            zgx zgxVar = this.j.c;
                            x4fVar = new x4f(i2, System.currentTimeMillis());
                            this.k.put(r830VarC, x4fVar);
                        }
                        jMax = (((long) Math.max((t930Var.k - x4fVar.a) - 5, 0)) * 30000) + x4fVar.b;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                long jMax2 = Math.max(t930Var.a(), jMax);
                zgx zgxVar2 = this.j.c;
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (t930Var.b == t830.ENQUEUED) {
                    if (jCurrentTimeMillis < jMax2) {
                        vt8 vt8Var = this.d;
                        if (vt8Var != null) {
                            un8 un8Var = vt8Var.b;
                            HashMap map = vt8Var.c;
                            Runnable runnable = (Runnable) map.remove(t930Var.a);
                            if (runnable != null) {
                                ((Handler) un8Var.c).removeCallbacks(runnable);
                            }
                            g050 g050Var = new g050(vt8Var, t930Var, false, (byte) 1);
                            map.put(t930Var.a, g050Var);
                            ((Handler) un8Var.c).postDelayed(g050Var, jMax2 - System.currentTimeMillis());
                        }
                    } else if (t930Var.b()) {
                        a96 a96Var = t930Var.j;
                        if (a96Var.c) {
                            tgj.d().a(p, "Ignoring " + t930Var + ". Requires device idle.");
                        } else if (a96Var.h.isEmpty()) {
                            hashSet.add(t930Var);
                            hashSet2.add(t930Var.a);
                        } else {
                            tgj.d().a(p, "Ignoring " + t930Var + ". Requires ContentUri triggers.");
                        }
                    } else if (!this.g.y(ghz.c(t930Var))) {
                        tgj.d().a(p, "Starting work for " + t930Var.a);
                        s39 s39Var = this.g;
                        s39Var.getClass();
                        o4x o4xVarR = s39Var.R(ghz.c(t930Var));
                        this.o.p(o4xVarR);
                        s39 s39Var2 = this.i;
                        s39Var2.getClass();
                        s39Var2.O(o4xVarR, null);
                    }
                }
            }
        }
        synchronized (this.f) {
            try {
                if (!hashSet.isEmpty()) {
                    tgj.d().a(p, "Starting tracking for " + TextUtils.join(",", hashSet2));
                    for (t930 t930Var2 : hashSet) {
                        r830 r830VarC2 = ghz.c(t930Var2);
                        if (!this.c.containsKey(r830VarC2)) {
                            this.c.put(r830VarC2, k830.a(this.m, t930Var2, ((i930) this.n).b, this));
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // defpackage.t4o
    public final void d(t930 t930Var, l96 l96Var) {
        r830 r830VarC = ghz.c(t930Var);
        boolean z = l96Var instanceof j96;
        s39 s39Var = this.i;
        m930 m930Var = this.o;
        String str = p;
        s39 s39Var2 = this.g;
        if (z) {
            if (s39Var2.y(r830VarC)) {
                return;
            }
            tgj.d().a(str, "Constraints met: Scheduling work ID " + r830VarC);
            o4x o4xVarR = s39Var2.R(r830VarC);
            m930Var.p(o4xVarR);
            s39Var.getClass();
            s39Var.O(o4xVarR, null);
            return;
        }
        tgj.d().a(str, "Constraints not met: Cancelling work ID " + r830VarC);
        o4x o4xVarK = s39Var2.K(r830VarC);
        if (o4xVarK != null) {
            m930Var.f(o4xVarK);
            int iA = ((k96) l96Var).a();
            s39Var.getClass();
            s39Var.P(o4xVarK, iA);
        }
    }

    @Override // defpackage.rvu
    public final boolean e() {
        return false;
    }
}
