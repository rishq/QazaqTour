package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class r0n extends vcw implements c94 {
    public final q84 c;
    public final s0n d;
    public final od10 e;
    public final t210 f;
    public final boolean g;
    public final boolean h;

    /* JADX WARN: Illegal instructions before constructor call */
    public r0n(q84 q84Var, s0n s0nVar, od10 od10Var, t210 t210Var, boolean z, int i) {
        if ((i & 8) != 0) {
            t210.c.getClass();
            t210Var = t210.d;
        }
        this(q84Var, s0nVar, od10Var, t210Var, (i & 16) != 0 ? false : z, false);
    }

    @Override // defpackage.vmh
    public final List R() {
        return y9a.b;
    }

    @Override // defpackage.vmh
    public final t210 a0() {
        return this.f;
    }

    @Override // defpackage.vmh
    public final y210 c0() {
        return this.d;
    }

    @Override // defpackage.vmh
    public final boolean d0() {
        return this.g;
    }

    @Override // defpackage.vcw, defpackage.od10
    public final od10 h0(boolean z) {
        return new r0n(this.c, this.d, this.e, this.f, z, 32);
    }

    @Override // defpackage.vcw
    /* JADX INFO: renamed from: k0 */
    public final vcw h0(boolean z) {
        return new r0n(this.c, this.d, this.e, this.f, z, 32);
    }

    @Override // defpackage.od10
    /* JADX INFO: renamed from: l0 */
    public final vcw j0(t210 t210Var) {
        t210Var.getClass();
        return new r0n(this.c, this.d, this.e, t210Var, this.g, this.h);
    }

    @Override // defpackage.od10
    /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
    public final r0n f0(bnh bnhVar) {
        s0n s0nVar = this.d;
        c410 c410VarD = s0nVar.b.d(bnhVar);
        y5h y5hVar = s0nVar.c != null ? new y5h((Object) s0nVar, (Object) bnhVar, (byte) 17) : null;
        s0n s0nVar2 = s0nVar.d;
        if (s0nVar2 == null) {
            s0nVar2 = s0nVar;
        }
        s0n s0nVar3 = new s0n(c410VarD, y5hVar, s0nVar2, s0nVar.e);
        od10 od10Var = this.e;
        return new r0n(this.c, s0nVar3, od10Var != null ? od10Var : null, this.f, this.g, 32);
    }

    @Override // defpackage.vmh
    public final kuk w() {
        return oua.a(gua.CAPTURED_TYPE_SCOPE, true, new String[0]);
    }

    public r0n(q84 q84Var, s0n s0nVar, od10 od10Var, t210 t210Var, boolean z, boolean z2) {
        q84Var.getClass();
        s0nVar.getClass();
        t210Var.getClass();
        this.c = q84Var;
        this.d = s0nVar;
        this.e = od10Var;
        this.f = t210Var;
        this.g = z;
        this.h = z2;
    }
}
