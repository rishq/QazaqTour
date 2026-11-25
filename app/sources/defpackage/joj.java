package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class joj implements n1l {
    public n1l[] a;

    @Override // defpackage.n1l
    public final gzr a(Class cls) {
        for (n1l n1lVar : this.a) {
            if (n1lVar.b(cls)) {
                return n1lVar.a(cls);
            }
        }
        k530.o("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // defpackage.n1l
    public final boolean b(Class cls) {
        for (n1l n1lVar : this.a) {
            if (n1lVar.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
