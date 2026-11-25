package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class min extends z4 {
    public final /* synthetic */ byte c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ min(njn njnVar, byte b) {
        super(njnVar);
        this.c = b;
    }

    @Override // defpackage.qgn
    public final void D(mzn mznVar) {
        switch (this.c) {
            case 0:
                this.b.b(new cnk(mznVar, (byte) 1));
                break;
            default:
                e74 e74Var = new e74((byte) 3);
                mznVar.c(e74Var);
                new xin(mznVar, Long.MAX_VALUE, e74Var, this.b).b();
                break;
        }
    }
}
