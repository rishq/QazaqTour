package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class qin extends z4 {
    public final /* synthetic */ byte c;
    public final x3e d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qin(qgn qgnVar, x3e x3eVar, byte b) {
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
                njnVar.b(new xhn(mznVar, x3eVar, (byte) 1));
                break;
            case 1:
                tin tinVar = new tin(mznVar, x3eVar);
                mznVar.c((e74) tinVar.f);
                njnVar.b(tinVar);
                break;
            default:
                njnVar.b(new qe5(mznVar, x3eVar, (byte) 2));
                break;
        }
    }
}
