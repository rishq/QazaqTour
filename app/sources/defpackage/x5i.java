package defpackage;

import androidx.compose.runtime.b;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class x5i {
    public final uhl A;
    public final uhl B;
    public xjy a;
    public final f6s b;
    public final trw c;
    public final s39 d;
    public pmy e;
    public final uhl f;
    public final uhl g;
    public guh h;
    public final uhl i;
    public vf1 j;
    public final uhl k;
    public final uhl l;
    public final uhl m;
    public final uhl n;
    public final uhl o;
    public boolean p;
    public final uhl q;
    public final cih r;
    public final uhl s;
    public final uhl t;
    public Function1 u;
    public final dn6 v;
    public final dn6 w;
    public final dn6 x;
    public final o71 y;
    public long z;

    public x5i(xjy xjyVar, f6s f6sVar, trw trwVar) {
        this.a = xjyVar;
        this.b = f6sVar;
        this.c = trwVar;
        s39 s39Var = new s39((byte) 7, false);
        vf1 vf1Var = wf1.a;
        long j = tny.b;
        vly vlyVar = new vly(vf1Var, j, (tny) null);
        s39Var.c = vlyVar;
        s39Var.d = new qz9(vf1Var, vlyVar.b);
        this.d = s39Var;
        Boolean bool = Boolean.FALSE;
        vlf vlfVar = vlf.t;
        this.f = b.d(bool, vlfVar);
        this.g = b.d(new fp9(0.0f), vlfVar);
        this.i = b.d(null, vlfVar);
        this.k = b.d(rhf.None, vlfVar);
        this.l = b.d(bool, vlfVar);
        this.m = b.d(bool, vlfVar);
        this.n = b.d(bool, vlfVar);
        this.o = b.d(bool, vlfVar);
        this.p = true;
        this.q = b.d(Boolean.TRUE, vlfVar);
        this.r = new cih(trwVar);
        this.s = b.d(bool, vlfVar);
        this.t = b.d(bool, vlfVar);
        this.u = new cpg((byte) 29);
        this.v = new dn6(this, (byte) 1);
        this.w = new dn6(this, (byte) 2);
        this.x = new dn6(this, (byte) 3);
        this.y = jq6.j();
        this.z = vz4.j;
        this.A = b.d(new tny(j), vlfVar);
        this.B = b.d(new tny(j), vlfVar);
    }

    public final void A(boolean z) {
        ((nqw) this.l).setValue(Boolean.valueOf(z));
    }

    public final void B(boolean z) {
        ((nqw) this.n).setValue(Boolean.valueOf(z));
    }

    public final void C(boolean z) {
        ((nqw) this.m).setValue(Boolean.valueOf(z));
    }

    public final void D(vf1 vf1Var, vf1 vf1Var2, ioy ioyVar, boolean z, j39 j39Var, fqd fqdVar, Function1 function1, dih dihVar, kmd kmdVar, long j) {
        this.u = function1;
        this.z = j;
        cih cihVar = this.r;
        cihVar.b = dihVar;
        cihVar.c = kmdVar;
        this.j = vf1Var;
        xjy xjyVar = this.a;
        y9a y9aVar = y9a.b;
        if (!Intrinsics.f(xjyVar.a, vf1Var2) || !Intrinsics.f(xjyVar.b, ioyVar) || xjyVar.c != z || !Intrinsics.f(xjyVar.d, j39Var) || !Intrinsics.f(xjyVar.f, y9aVar) || xjyVar.e != fqdVar) {
            xjyVar = new xjy(vf1Var2, ioyVar, z, j39Var, fqdVar, y9aVar);
        }
        if (this.a != xjyVar) {
            this.p = true;
        }
        this.a = xjyVar;
    }

    public final long a() {
        return ((tny) ((nqw) this.B).getValue()).a;
    }

    public final rhf b() {
        return (rhf) ((nqw) this.k).getValue();
    }

    public final boolean c() {
        return ((Boolean) ((nqw) this.f).getValue()).booleanValue();
    }

    public final pmy d() {
        return this.e;
    }

    public final boolean e() {
        return ((Boolean) ((nqw) this.t).getValue()).booleanValue();
    }

    public final trw f() {
        return this.c;
    }

    public final guh g() {
        guh guhVar = this.h;
        if (guhVar == null || !guhVar.h()) {
            return null;
        }
        return guhVar;
    }

    public final fny h() {
        return (fny) ((nqw) this.i).getValue();
    }

    public final dn6 i() {
        return this.w;
    }

    public final dn6 j() {
        return this.v;
    }

    public final s39 k() {
        return this.d;
    }

    public final long l() {
        return ((tny) ((nqw) this.A).getValue()).a;
    }

    public final boolean m() {
        return ((Boolean) ((nqw) this.o).getValue()).booleanValue();
    }

    public final boolean n() {
        return ((Boolean) ((nqw) this.l).getValue()).booleanValue();
    }

    public final boolean o() {
        return ((Boolean) ((nqw) this.n).getValue()).booleanValue();
    }

    public final boolean p() {
        return ((Boolean) ((nqw) this.m).getValue()).booleanValue();
    }

    public final xjy q() {
        return this.a;
    }

    public final boolean r() {
        return (tny.c(l()) && tny.c(a())) ? false : true;
    }

    public final boolean s() {
        return ((Boolean) ((nqw) this.q).getValue()).booleanValue();
    }

    public final boolean t() {
        return this.p;
    }

    public final void u(long j) {
        ((nqw) this.B).setValue(new tny(j));
    }

    public final void v(rhf rhfVar) {
        ((nqw) this.k).setValue(rhfVar);
    }

    public final void w(boolean z) {
        ((nqw) this.q).setValue(Boolean.valueOf(z));
    }

    public final void x(pmy pmyVar) {
        this.e = pmyVar;
    }

    public final void y(long j) {
        ((nqw) this.A).setValue(new tny(j));
    }

    public final void z(boolean z) {
        ((nqw) this.o).setValue(Boolean.valueOf(z));
    }
}
