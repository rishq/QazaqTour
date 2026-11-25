package defpackage;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.sequences.Sequence;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public interface m7h extends CoroutineContext.Element {
    void a(CancellationException cancellationException);

    Sequence c();

    ij9 e(boolean z, boolean z2, Function1 function1);

    CancellationException f();

    boolean isActive();

    boolean isCancelled();

    boolean isCompleted();

    ij9 m(Function1 function1);

    boolean start();

    Object w(Continuation continuation);

    sk4 y(u7h u7hVar);
}
