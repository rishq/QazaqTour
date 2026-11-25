package defpackage;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.h;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class zbt extends x23 {
    public zbt(Continuation continuation) {
        super(continuation);
        if (continuation == null || continuation.getContext() == h.b) {
            return;
        }
        k530.l("Coroutines with restricted suspension must have EmptyCoroutineContext");
        throw null;
    }

    @Override // kotlin.coroutines.Continuation
    public CoroutineContext getContext() {
        return h.b;
    }
}
