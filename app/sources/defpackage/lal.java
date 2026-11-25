package defpackage;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.g;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public interface lal extends CoroutineContext.Element {
    @Override // kotlin.coroutines.CoroutineContext.Element
    default g getKey() {
        return vlf.n;
    }

    Object j(Function1 function1, Continuation continuation);
}
