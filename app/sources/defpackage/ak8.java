package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.h;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class ak8 extends zj8 implements Continuation {
    public sah b;
    public Object c;
    public Continuation d;
    public Object e;

    @Override // defpackage.zj8
    public final vo6 a(Unit unit, tah tahVar) {
        this.d = tahVar;
        this.c = unit;
        return vo6.COROUTINE_SUSPENDED;
    }

    @Override // kotlin.coroutines.Continuation
    public final CoroutineContext getContext() {
        return h.b;
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        this.d = null;
        this.e = obj;
    }
}
