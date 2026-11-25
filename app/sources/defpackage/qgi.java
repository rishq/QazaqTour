package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class qgi extends rgi {
    @Override // defpackage.rgi
    public final void a(long j, Object obj) {
        ((g5) ((zvg) fd10.j(obj, j))).b = false;
    }

    @Override // defpackage.rgi
    public final void b(Object obj, long j, Object obj2) {
        zvg zvgVarO = (zvg) fd10.j(obj, j);
        zvg zvgVar = (zvg) fd10.j(obj2, j);
        int size = zvgVarO.size();
        int size2 = zvgVar.size();
        if (size > 0 && size2 > 0) {
            if (!((g5) zvgVarO).b) {
                zvgVarO = zvgVarO.o(size2 + size);
            }
            zvgVarO.addAll(zvgVar);
        }
        if (size > 0) {
            zvgVar = zvgVarO;
        }
        fd10.p(obj, j, zvgVar);
    }
}
