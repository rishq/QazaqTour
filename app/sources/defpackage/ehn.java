package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ehn extends z4 {
    public final /* synthetic */ byte c = 0;
    public final int d;
    public final Object e;

    public ehn(qgn qgnVar, int i, tta ttaVar) {
        super(qgnVar);
        this.e = ttaVar;
        this.d = Math.max(8, i);
    }

    @Override // defpackage.qgn
    public final void D(mzn mznVar) {
        byte b = this.c;
        int i = this.d;
        Object obj = this.e;
        njn njnVar = this.b;
        switch (b) {
            case 0:
                tta ttaVar = (tta) obj;
                if (!e78.W(njnVar, mznVar, cn1.c)) {
                    if (ttaVar != tta.IMMEDIATE) {
                        njnVar.b(new bhn(mznVar, i, ttaVar == tta.END));
                    } else {
                        njnVar.b(new dhn(new zmv(mznVar), i));
                    }
                    break;
                }
                break;
            default:
                qvu qvuVar = (qvu) obj;
                if (!(qvuVar instanceof rn00)) {
                    njnVar.b(new sin(mznVar, qvuVar.b(), i));
                } else {
                    njnVar.b(mznVar);
                }
                break;
        }
    }

    public ehn(qgn qgnVar, qvu qvuVar, int i) {
        super(qgnVar);
        this.e = qvuVar;
        this.d = i;
    }
}
