package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class l0z extends lxy {
    @Override // defpackage.lxy
    public final boolean a(lxy lxyVar) {
        return lxyVar instanceof l0z;
    }

    @Override // defpackage.lxy
    public final String e() {
        return "\n";
    }

    @Override // defpackage.lxy
    public final boolean equals(Object obj) {
        return super.equals(obj) && ((l0z) obj).b() == b();
    }

    @Override // defpackage.lxy
    public final int hashCode() {
        return b() + ((this.a.hashCode() + 41) * 41);
    }

    @Override // defpackage.lxy
    public final String toString() {
        return "'\\n'@" + b();
    }
}
