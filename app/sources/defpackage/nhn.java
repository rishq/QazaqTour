package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class nhn extends z4 {
    public final /* synthetic */ byte c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nhn(njn njnVar, byte b) {
        super(njnVar);
        this.c = b;
    }

    @Override // defpackage.qgn
    public final void D(mzn mznVar) {
        switch (this.c) {
            case 0:
                this.b.b(new mhn(mznVar));
                break;
            case 1:
                this.b.b(new lin(mznVar, (byte) 0));
                break;
            case 2:
                this.b.b(new mjn(mznVar));
                break;
            default:
                this.b.b(new rjn(mznVar));
                break;
        }
    }
}
