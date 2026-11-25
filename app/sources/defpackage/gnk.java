package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class gnk extends q4 {
    public final /* synthetic */ byte c;
    public final qvu d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gnk(qmk qmkVar, qvu qvuVar, byte b) {
        super(qmkVar);
        this.c = b;
        this.d = qvuVar;
    }

    @Override // defpackage.qmk
    public final void d(hnk hnkVar) {
        byte b = this.c;
        qmk qmkVar = this.b;
        qvu qvuVar = this.d;
        switch (b) {
            case 0:
                qmkVar.c(new fnk(hnkVar, qvuVar));
                break;
            default:
                ae5 ae5Var = new ae5(hnkVar);
                hnkVar.c(ae5Var);
                jj9.replace((e74) ae5Var.c, qvuVar.c(new b6e(ae5Var, qmkVar, (byte) 8)));
                break;
        }
    }
}
