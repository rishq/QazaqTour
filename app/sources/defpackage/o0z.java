package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class o0z extends lxy {
    public final String e;

    public o0z(ns5 ns5Var, String str) {
        super(oxy.UNQUOTED_TEXT, ns5Var, null, null);
        this.e = str;
    }

    @Override // defpackage.lxy
    public final boolean a(lxy lxyVar) {
        return lxyVar instanceof o0z;
    }

    @Override // defpackage.lxy
    public final String e() {
        return this.e;
    }

    @Override // defpackage.lxy
    public final boolean equals(Object obj) {
        return super.equals(obj) && ((o0z) obj).e.equals(this.e);
    }

    @Override // defpackage.lxy
    public final int hashCode() {
        return this.e.hashCode() + ((this.a.hashCode() + 41) * 41);
    }

    @Override // defpackage.lxy
    public final String toString() {
        return u.p(new StringBuilder("'"), this.e, "'");
    }
}
