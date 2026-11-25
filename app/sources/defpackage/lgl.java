package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class lgl {
    public final m4w a = cn1.c(0, 16, im3.DROP_OLDEST, 1);

    public final Object a(fvg fvgVar, Continuation continuation) throws Throwable {
        Object objEmit = this.a.emit(fvgVar, continuation);
        return objEmit == vo6.COROUTINE_SUSPENDED ? objEmit : Unit.a;
    }

    public final boolean b(fvg fvgVar) {
        return this.a.a(fvgVar);
    }
}
