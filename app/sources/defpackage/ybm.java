package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ybm implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ t6m c;

    public /* synthetic */ ybm(t6m t6mVar, byte b) {
        this.b = b;
        this.c = t6mVar;
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        t2a t2aVar;
        byte b = this.b;
        nxl nxlVar = nxl.b;
        t6m t6mVar = this.c;
        switch (b) {
            case 0:
                ((s6m) t6mVar).e.B6(nxlVar);
                break;
            case 1:
                ((s6m) t6mVar).e.B6(nxlVar);
                break;
            default:
                tfg tfgVar = (tfg) obj;
                ((s6m) t6mVar).z.l((tfgVar == null || (t2aVar = (t2a) mri.F(tfgVar)) == null) ? null : t2aVar.e);
                break;
        }
        return Unit.a;
    }
}
