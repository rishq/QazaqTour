package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class dlv implements add {
    public final yiv b;

    public dlv(yiv yivVar) {
        this.b = yivVar;
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        Object objSend = this.b.send(obj, continuation);
        return objSend == vo6.COROUTINE_SUSPENDED ? objSend : Unit.a;
    }
}
