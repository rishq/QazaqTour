package defpackage;

import java.util.concurrent.locks.LockSupport;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class af3 extends j2 {
    public final Thread f;
    public final sxa g;

    public af3(CoroutineContext coroutineContext, Thread thread, sxa sxaVar) {
        super(coroutineContext, true, true);
        this.f = thread;
        this.g = sxaVar;
    }

    @Override // defpackage.u7h
    public final void o(Object obj) {
        Thread threadCurrentThread = Thread.currentThread();
        Thread thread = this.f;
        if (Intrinsics.f(threadCurrentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}
