package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class f0i implements d0i {
    public final k49 a;
    public final /* synthetic */ e1i b;
    public final /* synthetic */ boolean c;

    public f0i(e1i e1iVar, boolean z) {
        this.b = e1iVar;
        this.c = z;
        this.a = pqw.b(new de1(e1iVar, (byte) 11));
    }

    @Override // defpackage.d0i
    public final int a() {
        e1i e1iVar = this.b;
        return (-e1iVar.h().l) + e1iVar.h().p;
    }

    @Override // defpackage.d0i
    public final float b() {
        e1i e1iVar = this.b;
        int iD = e1iVar.e.d();
        int iE = e1iVar.e.e();
        return e1iVar.d() ? (iD * 500) + iE + 100.0f : (iD * 500) + iE;
    }

    @Override // defpackage.d0i
    public final dz4 c() {
        boolean z = this.c;
        k49 k49Var = this.a;
        return z ? new dz4(((Number) k49Var.getValue()).intValue(), 1) : new dz4(1, ((Number) k49Var.getValue()).intValue());
    }

    @Override // defpackage.d0i
    public final int d() {
        e1i e1iVar = this.b;
        return (int) (e1iVar.h().o == lbo.Vertical ? e1iVar.h().f() & 4294967295L : e1iVar.h().f() >> 32);
    }

    @Override // defpackage.d0i
    public final float e() {
        e1i e1iVar = this.b;
        return (e1iVar.e.d() * 500) + e1iVar.e.e();
    }

    @Override // defpackage.d0i
    public final Object f(int i, cq7 cq7Var) {
        Object objI = e1i.i(this.b, i, cq7Var);
        return objI == vo6.COROUTINE_SUSPENDED ? objI : Unit.a;
    }
}
