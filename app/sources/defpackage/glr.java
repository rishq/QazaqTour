package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class glr extends b5 {
    public final /* synthetic */ byte a;

    @Override // defpackage.b5
    public final Object b(hs4 hs4Var, z5c z5cVar) {
        switch (this.a) {
            case 0:
                return new hlr(hs4Var);
            case 1:
                return new qlr(hs4Var, z5cVar);
            case 2:
                return new vlr(hs4Var, z5cVar);
            case 3:
                return new rmr(hs4Var, z5cVar);
            default:
                return new bnr(hs4Var);
        }
    }
}
