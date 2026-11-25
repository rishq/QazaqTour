package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ivy implements fdt {
    public final long b;
    public final fdt c;

    public ivy(long j, fdt fdtVar) {
        oo3.w("Timeout must be non-negative.", j >= 0);
        this.b = j;
        this.c = fdtVar;
    }

    @Override // defpackage.fdt
    public final long a() {
        return this.b;
    }

    @Override // defpackage.fdt
    public final edt b(m44 m44Var) {
        edt edtVarB = this.c.b(m44Var);
        long j = this.b;
        return (j <= 0 || m44Var.b < j - ((long) edtVarB.a)) ? edtVarB : edt.d;
    }
}
