package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class j0z extends lxy {
    public final String e;
    public final /* synthetic */ byte f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0z(ecw ecwVar, String str, byte b) {
        super(oxy.COMMENT, ecwVar, null, null);
        this.f = b;
        this.e = str;
    }

    @Override // defpackage.lxy
    public final boolean a(lxy lxyVar) {
        return lxyVar instanceof j0z;
    }

    @Override // defpackage.lxy
    public final String e() {
        byte b = this.f;
        String str = this.e;
        switch (b) {
            case 0:
                return "//".concat(str);
            default:
                return "#".concat(str);
        }
    }

    @Override // defpackage.lxy
    public final boolean equals(Object obj) {
        return super.equals(obj) && ((j0z) obj).e.equals(this.e);
    }

    @Override // defpackage.lxy
    public final int hashCode() {
        return fbu.a((this.a.hashCode() + 41) * 41, 41, this.e);
    }

    @Override // defpackage.lxy
    public final String toString() {
        return u.p(new StringBuilder("'#"), this.e, "' (COMMENT)");
    }
}
