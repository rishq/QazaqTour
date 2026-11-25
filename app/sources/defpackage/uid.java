package defpackage;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class uid extends n2 {
    public final /* synthetic */ byte d;
    public final qvu e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uid(egd egdVar, qvu qvuVar, byte b) {
        super(egdVar);
        this.d = b;
        this.e = qvuVar;
    }

    @Override // defpackage.egd
    public final void p(xhx xhxVar) {
        byte b = this.d;
        qvu qvuVar = this.e;
        egd egdVar = this.c;
        switch (b) {
            case 0:
                pvu pvuVarB = qvuVar.b();
                tid tidVar = new tid(xhxVar, pvuVarB, egdVar);
                xhxVar.e(tidVar);
                pvuVarB.a(tidVar);
                break;
            default:
                wid widVar = new wid(xhxVar, qvuVar.b());
                xhxVar.e(widVar);
                jj9.replace(widVar.d, widVar.c.b(new xid(0L, widVar), 2000L, TimeUnit.MILLISECONDS));
                egdVar.o(widVar);
                break;
        }
    }
}
