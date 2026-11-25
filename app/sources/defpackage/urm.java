package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class urm implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ dsm c;

    public /* synthetic */ urm(dsm dsmVar, byte b) {
        this.b = b;
        this.c = dsmVar;
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        byte b = this.b;
        dsm dsmVar = this.c;
        switch (b) {
            case 0:
                dsmVar.c.G(((Number) obj).intValue());
                break;
            default:
                dsmVar.e.E(((Boolean) obj).booleanValue());
                break;
        }
        return Unit.a;
    }
}
