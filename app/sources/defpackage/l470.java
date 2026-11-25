package defpackage;

import android.net.Uri;
import android.os.Looper;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class l470 extends v170 {
    public final wx50 h;
    public final int i;
    public boolean j = true;
    public long k = -9223372036854775807L;
    public boolean l;
    public boolean m;
    public qe60 n;
    public o040 o;
    public final w030 p;

    public /* synthetic */ l470(o040 o040Var, wx50 wx50Var, w030 w030Var, l060 l060Var, int i) {
        this.o = o040Var;
        this.h = wx50Var;
        this.p = w030Var;
        this.i = i;
    }

    @Override // defpackage.v170
    public final y270 b(z270 z270Var, m670 m670Var, long j) {
        uy50 uy50VarMo406b = this.h.mo406b();
        qe60 qe60Var = this.n;
        if (qe60Var != null) {
            uy50VarMo406b.b(qe60Var);
        }
        vx30 vx30Var = c().b;
        vx30Var.getClass();
        Uri uri = vx30Var.a;
        i150.c(this.g);
        return new j470(uri, uy50VarMo406b, new xd50((fs30) this.p.c), new m330((CopyOnWriteArrayList) this.d.d, z270Var, false, (byte) 26), new m370((CopyOnWriteArrayList) this.c.b, z270Var), this, m670Var, this.i, vi50.t(-9223372036854775807L));
    }

    @Override // defpackage.v170
    public final synchronized o040 c() {
        return this.o;
    }

    @Override // defpackage.v170
    public final void j(qe60 qe60Var) {
        this.n = qe60Var;
        Looper.myLooper().getClass();
        i150.c(this.g);
        t();
    }

    @Override // defpackage.v170
    public final synchronized void p(o040 o040Var) {
        this.o = o040Var;
    }

    public final void s(long j, boolean z, boolean z2) {
        if (j == -9223372036854775807L) {
            j = this.k;
        }
        if (!this.j && this.k == j && this.l == z && this.m == z2) {
            return;
        }
        this.k = j;
        this.l = z;
        this.m = z2;
        this.j = false;
        t();
    }

    public final void t() {
        long j = this.k;
        boolean z = this.l;
        boolean z2 = this.m;
        o040 o040VarC = c();
        ci40 r470Var = new r470(j, j, z, o040VarC, z2 ? o040VarC.c : null);
        if (this.j) {
            r470Var = new k470(r470Var);
        }
        k(r470Var);
    }

    @Override // defpackage.v170
    public final void r() {
    }
}
