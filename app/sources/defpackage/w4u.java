package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class w4u {
    public final g4y a;
    public final k98 b;
    public final tfj c;

    public w4u(g4y g4yVar, k98 k98Var, tfj tfjVar) {
        g4yVar.getClass();
        k98Var.getClass();
        tfjVar.getClass();
        this.a = g4yVar;
        this.b = k98Var;
        this.c = tfjVar;
    }

    public final Object a(iy5 iy5Var, long j, yk6 yk6Var) {
        return p9q.J(this.b, gfj.d0(iy5Var, j), new Long(0L), new v4u(this, iy5Var, j, (byte) 0), yk6Var);
    }

    public final Object b(iy5 iy5Var, long j, yk6 yk6Var) {
        d0r d0rVarD0 = gfj.d0(iy5Var, j);
        ((duy) this.a).getClass();
        Object objL = p9q.L(this.b, d0rVarD0, new Long(System.currentTimeMillis()), new v4u(this, iy5Var, j, (byte) 1), yk6Var);
        return objL == vo6.COROUTINE_SUSPENDED ? objL : Unit.a;
    }
}
