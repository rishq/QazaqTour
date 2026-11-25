package defpackage;

import android.net.Uri;
import android.os.Looper;
import androidx.media3.common.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class wir extends d53 {
    public final a98 i;
    public final wco j;
    public final nt9 k;
    public final pv5 l;
    public final int m;
    public final a n;
    public boolean o = true;
    public long p = -9223372036854775807L;
    public boolean q;
    public boolean r;
    public boolean s;
    public nl8 t;
    public hqk u;

    public wir(hqk hqkVar, a98 a98Var, wco wcoVar, nt9 nt9Var, pv5 pv5Var, int i, a aVar) {
        this.u = hqkVar;
        this.i = a98Var;
        this.j = wcoVar;
        this.k = nt9Var;
        this.l = pv5Var;
        this.m = i;
        this.n = aVar;
    }

    @Override // defpackage.d53
    public final uqk a(ark arkVar, mq50 mq50Var, long j) {
        d98 d98VarA = this.i.a();
        nl8 nl8Var = this.t;
        if (nl8Var != null) {
            d98VarA.n(nl8Var);
        }
        eqk eqkVar = g().b;
        eqkVar.getClass();
        Uri uri = eqkVar.a;
        this.g.getClass();
        int i = 0;
        return new tir(uri, d98VarA, new pl40((f7c) this.j.c), this.k, new kt9(this.d.c, i, arkVar), this.l, new kt9(this.c.c, i, arkVar), this, mq50Var, this.m, this.n, va20.Q(eqkVar.e), null);
    }

    @Override // defpackage.d53
    public final synchronized hqk g() {
        return this.u;
    }

    @Override // defpackage.d53
    public final void k(nl8 nl8Var) {
        this.t = nl8Var;
        Looper looperMyLooper = Looper.myLooper();
        looperMyLooper.getClass();
        tiq tiqVar = this.g;
        tiqVar.getClass();
        nt9 nt9Var = this.k;
        nt9Var.a(looperMyLooper, tiqVar);
        nt9Var.prepare();
        s();
    }

    @Override // defpackage.d53
    public final void m(uqk uqkVar) {
        tir tirVar = (tir) uqkVar;
        if (tirVar.y) {
            for (qgu qguVar : tirVar.v) {
                qguVar.j();
                pxm pxmVar = qguVar.h;
                if (pxmVar != null) {
                    pxmVar.A(qguVar.e);
                    qguVar.h = null;
                    qguVar.g = null;
                }
            }
        }
        tirVar.m.z(tirVar);
        tirVar.r.removeCallbacksAndMessages(null);
        tirVar.s = null;
        tirVar.T = true;
    }

    @Override // defpackage.d53
    public final void o() {
        this.k.release();
    }

    @Override // defpackage.d53
    public final synchronized void r(hqk hqkVar) {
        this.u = hqkVar;
    }

    public final void s() {
        long j = this.p;
        boolean z = this.q;
        boolean z2 = this.r;
        hqk hqkVarG = g();
        avy mfwVar = new mfw(-9223372036854775807L, -9223372036854775807L, j, j, 0L, 0L, z, false, false, null, hqkVarG, z2 ? hqkVarG.c : null);
        if (this.o) {
            mfwVar = new uir(mfwVar);
        }
        l(mfwVar);
    }

    public final void t(long j, vav vavVar, boolean z) {
        if (this.s && vavVar.a()) {
            return;
        }
        this.s = !vavVar.a();
        if (j == -9223372036854775807L) {
            j = this.p;
        }
        boolean zD = vavVar.d();
        if (!this.o && this.p == j && this.q == zD && this.r == z) {
            return;
        }
        this.p = j;
        this.q = zD;
        this.r = z;
        this.o = false;
        s();
    }
}
