package defpackage;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public interface c74 extends Continuation {
    boolean cancel(Throwable th);

    void i(Function1 function1);

    boolean isCancelled();

    pq8 r(Object obj, y3e y3eVar);

    void v(Object obj, y3e y3eVar);

    void x(Object obj);
}
