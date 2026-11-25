package defpackage;

import java.io.IOException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class hl5 implements erk, lt9 {
    public final Object b;
    public kt9 c;
    public kt9 d;
    public final /* synthetic */ jl5 e;

    public hl5(jl5 jl5Var, Object obj) {
        this.e = jl5Var;
        int i = 0;
        ark arkVar = null;
        this.c = new kt9(jl5Var.c.c, i, arkVar);
        this.d = new kt9(jl5Var.d.c, i, arkVar);
        this.b = obj;
    }

    @Override // defpackage.erk
    public final void a(int i, ark arkVar, jqk jqkVar) {
        if (b(i, arkVar)) {
            kt9 kt9Var = this.c;
            jqk jqkVarC = c(jqkVar, arkVar);
            ark arkVar2 = kt9Var.b;
            arkVar2.getClass();
            kt9Var.a(new v90(kt9Var, arkVar2, jqkVarC, (byte) 15));
        }
    }

    public final boolean b(int i, ark arkVar) {
        ark arkVarS;
        Object obj = this.b;
        jl5 jl5Var = this.e;
        if (arkVar != null) {
            arkVarS = jl5Var.s(obj, arkVar);
            if (arkVarS == null) {
                return false;
            }
        } else {
            arkVarS = null;
        }
        int iU = jl5Var.u(i, obj);
        kt9 kt9Var = this.c;
        if (kt9Var.a != iU || !Objects.equals(kt9Var.b, arkVarS)) {
            this.c = new kt9(jl5Var.c.c, iU, arkVarS);
        }
        kt9 kt9Var2 = this.d;
        if (kt9Var2.a == iU && Objects.equals(kt9Var2.b, arkVarS)) {
            return true;
        }
        this.d = new kt9(jl5Var.d.c, iU, arkVarS);
        return true;
    }

    public final jqk c(jqk jqkVar, ark arkVar) {
        long j = jqkVar.f;
        jl5 jl5Var = this.e;
        Object obj = this.b;
        long jT = jl5Var.t(j, obj);
        long j2 = jqkVar.g;
        long jT2 = jl5Var.t(j2, obj);
        return (jT == j && jT2 == j2) ? jqkVar : new jqk(jqkVar.a, jqkVar.b, jqkVar.c, jqkVar.d, jqkVar.e, jT, jT2);
    }

    @Override // defpackage.erk
    public final void d(int i, ark arkVar, yzi yziVar, jqk jqkVar, IOException iOException, boolean z) {
        if (b(i, arkVar)) {
            kt9 kt9Var = this.c;
            kt9Var.a(new gfk(kt9Var, yziVar, c(jqkVar, arkVar), iOException, z));
        }
    }

    @Override // defpackage.erk
    public final void e(int i, ark arkVar, yzi yziVar, jqk jqkVar, int i2) {
        if (b(i, arkVar)) {
            kt9 kt9Var = this.c;
            kt9Var.a(new vk8(kt9Var, yziVar, c(jqkVar, arkVar), i2));
        }
    }

    @Override // defpackage.erk
    public final void h(int i, ark arkVar, jqk jqkVar) {
        if (b(i, arkVar)) {
            kt9 kt9Var = this.c;
            kt9Var.a(new qoi(kt9Var, c(jqkVar, arkVar), (byte) 11));
        }
    }

    @Override // defpackage.erk
    public final void j(int i, ark arkVar, yzi yziVar, jqk jqkVar) {
        if (b(i, arkVar)) {
            kt9 kt9Var = this.c;
            kt9Var.a(new crk(kt9Var, yziVar, c(jqkVar, arkVar), (byte) 1));
        }
    }

    @Override // defpackage.erk
    public final void m(int i, ark arkVar, yzi yziVar, jqk jqkVar) {
        if (b(i, arkVar)) {
            kt9 kt9Var = this.c;
            kt9Var.a(new crk(kt9Var, yziVar, c(jqkVar, arkVar), (byte) 0));
        }
    }
}
