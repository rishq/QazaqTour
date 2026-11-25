package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cmw implements slw {
    public final lc8 a;
    public final io6 b;
    public final tfj c;
    public final ti00 d;
    public final hv8 e;
    public final xoe f;
    public final qxe g;
    public final tq1 h;
    public final m0k i;
    public final hz0 j;

    public cmw(lc8 lc8Var, io6 io6Var, tfj tfjVar, ti00 ti00Var, hv8 hv8Var, xoe xoeVar, qxe qxeVar, tq1 tq1Var, m0k m0kVar, hz0 hz0Var) {
        io6Var.getClass();
        tfjVar.getClass();
        ti00Var.getClass();
        hv8Var.getClass();
        m0kVar.getClass();
        hz0Var.getClass();
        this.a = lc8Var;
        this.b = io6Var;
        this.c = tfjVar;
        this.d = ti00Var;
        this.e = hv8Var;
        this.f = xoeVar;
        this.g = qxeVar;
        this.h = tq1Var;
        this.i = m0kVar;
        this.j = hz0Var;
    }

    public final Object a(long j, yk6 yk6Var) {
        Object objK0 = ln1.K0(this.b, new ulw(j, this, null), yk6Var);
        return objK0 == vo6.COROUTINE_SUSPENDED ? objK0 : Unit.a;
    }

    public final ycd b() {
        return p45.G(new dbe(mwr.F(this.a.a, true, new String[]{"table_smart_download"}, new xb8((byte) 9)), (byte) 6), this.b);
    }

    public final Object c(long j, yk6 yk6Var) {
        return ln1.K0(this.b, new zlw(j, this, null), yk6Var);
    }

    public final Object d(long j, yk6 yk6Var) {
        return ln1.K0(this.b, new uds(this, j, null, (byte) 8), yk6Var);
    }

    public final ycd e(long j) {
        return p45.G(ued.c(this.h.a.a(ggc.SmartDownloads), new amw(j, this, null)), this.b);
    }

    public final ycd f(long j) {
        return p45.G(ued.c(this.h.a.a(ggc.SmartDownloads), new zsd(j, this, null, (byte) 4)), this.b);
    }
}
