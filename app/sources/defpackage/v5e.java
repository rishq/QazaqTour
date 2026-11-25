package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class v5e implements uw3, d72 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ lpi c;

    public /* synthetic */ v5e(lpi lpiVar, byte b) {
        this.b = b;
        this.c = lpiVar;
    }

    @Override // defpackage.d72
    /* JADX INFO: renamed from: apply */
    public lpi mo567apply(Object obj) {
        byte b = this.b;
        lpi lpiVar = this.c;
        switch (b) {
            case 2:
                return ((a24) lpiVar.get()).a();
            default:
                return ((a24) lpiVar.get()).b();
        }
    }

    @Override // defpackage.uw3
    public Object u(tw3 tw3Var) {
        byte b = this.b;
        lpi lpiVar = this.c;
        switch (b) {
            case 0:
                lpiVar.k(new cr8(tw3Var, (byte) 1), pg9.b());
                return "transformVoidFuture [" + lpiVar + "]";
            default:
                k4q.W(false, lpiVar, tw3Var, pg9.b());
                return "nonCancellationPropagating[" + lpiVar + "]";
        }
    }
}
