package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class din extends z4 {
    public final /* synthetic */ byte c;
    public final x3e d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ din(qgn qgnVar, x3e x3eVar, byte b) {
        super(qgnVar);
        this.c = b;
        this.d = x3eVar;
    }

    @Override // defpackage.qgn
    public final void D(mzn mznVar) {
        byte b = this.c;
        x3e x3eVar = this.d;
        njn njnVar = this.b;
        switch (b) {
            case 0:
                njnVar.b(new cin(mznVar, x3eVar));
                break;
            default:
                njnVar.b(new gin(mznVar, x3eVar));
                break;
        }
    }
}
