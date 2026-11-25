package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class koj implements o1l {
    public o1l[] a;

    @Override // defpackage.o1l
    public final hzr a(Class cls) {
        for (o1l o1lVar : this.a) {
            if (o1lVar.b(cls)) {
                return o1lVar.a(cls);
            }
        }
        k530.o("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // defpackage.o1l
    public final boolean b(Class cls) {
        for (o1l o1lVar : this.a) {
            if (o1lVar.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
