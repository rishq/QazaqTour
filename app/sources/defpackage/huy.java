package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class huy implements rgu {
    public final rgu a;
    public final long b;

    public huy(rgu rguVar, long j) {
        this.a = rguVar;
        this.b = j;
    }

    @Override // defpackage.rgu
    public final int a() {
        return this.a.a();
    }

    @Override // defpackage.rgu
    public final void b() {
        this.a.b();
    }

    @Override // defpackage.rgu
    public final int c(anc ancVar, ai8 ai8Var, int i) {
        int iC = this.a.c(ancVar, ai8Var, i);
        if (iC == -4) {
            ai8Var.h += this.b;
        }
        return iC;
    }

    @Override // defpackage.rgu
    public final boolean d() {
        return this.a.d();
    }

    @Override // defpackage.rgu
    public final int e(long j) {
        return this.a.e(j - this.b);
    }
}
