package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class loj implements p1l {
    public p1l[] a;

    @Override // defpackage.p1l
    public final izr a(Class cls) {
        for (p1l p1lVar : this.a) {
            if (p1lVar.b(cls)) {
                return p1lVar.a(cls);
            }
        }
        k530.o("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // defpackage.p1l
    public final boolean b(Class cls) {
        for (p1l p1lVar : this.a) {
            if (p1lVar.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
