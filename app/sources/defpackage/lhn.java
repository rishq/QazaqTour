package defpackage;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class lhn extends z4 {
    public final /* synthetic */ byte c;
    public final qvu d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lhn(qgn qgnVar, qvu qvuVar, byte b) {
        super(qgnVar);
        this.c = b;
        this.d = qvuVar;
    }

    @Override // defpackage.qgn
    public final void D(mzn mznVar) {
        byte b = this.c;
        qvu qvuVar = this.d;
        njn njnVar = this.b;
        switch (b) {
            case 0:
                njnVar.b(new umk(new zmv(mznVar), qvuVar.b(), (byte) 6));
                break;
            case 1:
                njnVar.b(new sjn(mznVar, qvuVar.b()));
                break;
            default:
                tjn tjnVar = new tjn(mznVar, qvuVar.b());
                mznVar.c(tjnVar);
                jj9.replace(tjnVar.d, tjnVar.c.b(new xd8(0L, tjnVar), 2L, TimeUnit.SECONDS));
                njnVar.b(tjnVar);
                break;
        }
    }
}
