package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.util.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class v270 extends m270 {
    public final v170 k;
    public final boolean l;
    public final nh40 m;
    public final tg40 n;
    public t270 o;
    public s270 p;
    public boolean q;
    public boolean r;
    public boolean s;

    public v270(v170 v170Var, boolean z) {
        boolean z2;
        this.k = v170Var;
        if (z) {
            v170Var.q();
            z2 = true;
        } else {
            z2 = false;
        }
        this.l = z2;
        this.m = new nh40();
        this.n = new tg40();
        v170Var.d();
        this.o = new t270(new u270(v170Var.c()), nh40.m, t270.e);
    }

    @Override // defpackage.v170
    public final void a(y270 y270Var) {
        s270 s270Var = (s270) y270Var;
        y270 y270Var2 = s270Var.e;
        if (y270Var2 != null) {
            v170 v170Var = s270Var.d;
            v170Var.getClass();
            v170Var.a(y270Var2);
        }
        if (y270Var == this.p) {
            this.p = null;
        }
    }

    @Override // defpackage.v170
    public final o040 c() {
        return this.k.c();
    }

    @Override // defpackage.v170
    public final void d() {
        this.k.d();
    }

    @Override // defpackage.v170
    public final void j(qe60 qe60Var) {
        this.j = qe60Var;
        int i = vi50.a;
        Looper looperMyLooper = Looper.myLooper();
        i150.c(looperMyLooper);
        this.i = new Handler(looperMyLooper, null);
        if (this.l) {
            return;
        }
        this.q = true;
        t(null, this.k);
    }

    @Override // defpackage.m270, defpackage.v170
    public final void m() {
        this.r = false;
        this.q = false;
        super.m();
    }

    @Override // defpackage.v170
    public final void p(o040 o040Var) {
        if (this.s) {
            t270 t270Var = this.o;
            this.o = new t270(new gt60(this.o.b, o040Var), t270Var.c, t270Var.d);
        } else {
            this.o = new t270(new u270(o040Var), nh40.m, t270.e);
        }
        this.k.p(o040Var);
    }

    @Override // defpackage.v170
    public final void q() {
        this.k.q();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0069  */
    @Override // defpackage.m270
    public final void s(Object obj, v170 v170Var, ci40 ci40Var) {
        long j;
        t270 t270Var;
        t270 t270Var2;
        z270 z270VarA = null;
        if (this.r) {
            t270 t270Var3 = this.o;
            this.o = new t270(ci40Var, t270Var3.c, t270Var3.d);
            s270 s270Var = this.p;
            if (s270Var != null) {
                y(s270Var.g);
            }
        } else if (ci40Var.o()) {
            if (this.s) {
                t270 t270Var4 = this.o;
                t270Var2 = new t270(ci40Var, t270Var4.c, t270Var4.d);
            } else {
                t270Var2 = new t270(ci40Var, nh40.m, t270.e);
            }
            this.o = t270Var2;
        } else {
            nh40 nh40Var = this.m;
            ci40Var.e(0, nh40Var, 0L);
            Object obj2 = nh40Var.a;
            s270 s270Var2 = this.p;
            tg40 tg40Var = this.n;
            if (s270Var2 != null) {
                long j2 = s270Var2.c;
                this.o.n(s270Var2.b.a, tg40Var);
                this.o.e(0, nh40Var, 0L);
                if (j2 != 0) {
                    j = j2;
                } else {
                    j = 0;
                }
            } else {
                j = 0;
            }
            Pair pairL = ci40Var.l(nh40Var, tg40Var, 0, j);
            Object obj3 = pairL.first;
            long jLongValue = ((Long) pairL.second).longValue();
            if (this.s) {
                t270 t270Var5 = this.o;
                t270Var = new t270(ci40Var, t270Var5.c, t270Var5.d);
            } else {
                t270Var = new t270(ci40Var, obj2, obj3);
            }
            this.o = t270Var;
            s270 s270Var3 = this.p;
            if (s270Var3 != null && y(jLongValue)) {
                z270 z270Var = s270Var3.b;
                Object obj4 = z270Var.a;
                if (this.o.d != null && obj4.equals(t270.e)) {
                    obj4 = this.o.d;
                }
                z270VarA = z270Var.a(obj4);
            }
        }
        this.s = true;
        this.r = true;
        k(this.o);
        if (z270VarA != null) {
            s270 s270Var4 = this.p;
            s270Var4.getClass();
            long j3 = s270Var4.c;
            long j4 = s270Var4.g;
            if (j4 != -9223372036854775807L) {
                j3 = j4;
            }
            v170 v170Var2 = s270Var4.d;
            v170Var2.getClass();
            y270 y270VarB = v170Var2.b(z270VarA, s270Var4.h, j3);
            s270Var4.e = y270VarB;
            if (s270Var4.f != null) {
                y270VarB.d(s270Var4, j3);
            }
        }
    }

    @Override // defpackage.m270
    public final /* bridge */ /* synthetic */ void u(Object obj) {
    }

    @Override // defpackage.m270
    public final /* synthetic */ void v(long j, Object obj) {
    }

    @Override // defpackage.m270
    public final z270 w(Object obj, z270 z270Var) {
        Object obj2 = this.o.d;
        Object obj3 = z270Var.a;
        if (obj2 != null && obj2.equals(obj3)) {
            obj3 = t270.e;
        }
        return z270Var.a(obj3);
    }

    @Override // defpackage.v170
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public final s270 b(z270 z270Var, m670 m670Var, long j) {
        s270 s270Var = new s270(z270Var, m670Var, j);
        i150.f(s270Var.d == null);
        v170 v170Var = this.k;
        s270Var.d = v170Var;
        if (this.r) {
            Object obj = z270Var.a;
            if (this.o.d != null && obj.equals(t270.e)) {
                obj = this.o.d;
            }
            z270 z270VarA = z270Var.a(obj);
            long j2 = s270Var.g;
            if (j2 != -9223372036854775807L) {
                j = j2;
            }
            v170 v170Var2 = s270Var.d;
            v170Var2.getClass();
            y270 y270VarB = v170Var2.b(z270VarA, m670Var, j);
            s270Var.e = y270VarB;
            if (s270Var.f != null) {
                y270VarB.d(s270Var, j);
                return s270Var;
            }
        } else {
            this.p = s270Var;
            if (!this.q) {
                this.q = true;
                t(null, v170Var);
            }
        }
        return s270Var;
    }

    public final boolean y(long j) {
        s270 s270Var = this.p;
        int iA = this.o.a(s270Var.b.a);
        if (iA == -1) {
            return false;
        }
        t270 t270Var = this.o;
        tg40 tg40Var = this.n;
        t270Var.d(iA, tg40Var, false);
        long j2 = tg40Var.d;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        s270Var.g = j;
        return true;
    }
}
