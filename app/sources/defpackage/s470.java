package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class s470 implements o470 {
    public final o470 a;
    public final long b;

    public s470(o470 o470Var, long j) {
        this.a = o470Var;
        this.b = j;
    }

    @Override // defpackage.o470
    public final int a(long j) {
        return this.a.a(j - this.b);
    }

    @Override // defpackage.o470
    public final int b(f000 f000Var, vj60 vj60Var, int i) {
        int iB = this.a.b(f000Var, vj60Var, i);
        if (iB != -4) {
            return iB;
        }
        vj60Var.f += this.b;
        return -4;
    }

    @Override // defpackage.o470
    public final boolean c() {
        return this.a.c();
    }

    @Override // defpackage.o470
    public final void k() {
        this.a.k();
    }
}
