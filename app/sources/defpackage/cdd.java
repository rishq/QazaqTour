package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class cdd implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ybr c;

    public /* synthetic */ cdd(ybr ybrVar, byte b) {
        this.b = b;
        this.c = ybrVar;
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        switch (this.b) {
            case 0:
                this.c.setValue(obj);
                break;
            case 1:
                this.c.setValue(obj);
                break;
            case 2:
                this.c.setValue(obj);
                break;
            default:
                this.c.setValue(obj);
                break;
        }
        return Unit.a;
    }
}
