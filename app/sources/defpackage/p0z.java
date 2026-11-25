package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class p0z extends lxy {
    public final i2 e;

    public p0z(i2 i2Var, String str) {
        super(oxy.VALUE, i2Var.b, str, null);
        this.e = i2Var;
    }

    @Override // defpackage.lxy
    public final boolean a(lxy lxyVar) {
        return lxyVar instanceof p0z;
    }

    @Override // defpackage.lxy
    public final boolean equals(Object obj) {
        return super.equals(obj) && ((p0z) obj).e.equals(this.e);
    }

    @Override // defpackage.lxy
    public final int hashCode() {
        return this.e.hashCode() + ((this.a.hashCode() + 41) * 41);
    }

    @Override // defpackage.lxy
    public final String toString() {
        i2 i2Var = this.e;
        if (i2Var.J() != s9t.RESOLVED) {
            return "'<unresolved value>' (" + i2Var.l().name() + ")";
        }
        return "'" + i2Var.d() + "' (" + i2Var.l().name() + ")";
    }
}
