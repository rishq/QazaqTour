package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wtt implements ll9 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ aut c;

    public /* synthetic */ wtt(aut autVar, byte b) {
        this.b = b;
        this.c = autVar;
    }

    @Override // defpackage.ll9
    public final double c(double d) {
        byte b = this.b;
        aut autVar = this.c;
        switch (b) {
            case 0:
                return ixr.b(autVar.k.c(d), autVar.e, autVar.f);
            default:
                return autVar.n.c(ixr.b(d, autVar.e, autVar.f));
        }
    }
}
