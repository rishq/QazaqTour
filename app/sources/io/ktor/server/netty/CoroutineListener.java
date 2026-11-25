package io.ktor.server.netty;

import defpackage.c74;
import defpackage.ect;
import defpackage.gct;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u000e\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00010\u00042\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00070\u0005j\u0002`\bB=\u0012\u0006\u0010\t\u001a\u00028\u0001\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n\u0012\u001e\u0010\u000e\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\r\u0012\u0004\u0012\u00020\u00070\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\t\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0006H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\t\u001a\u00028\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0016R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0017R,\u0010\u000e\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\r\u0012\u0004\u0012\u00020\u00070\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0018¨\u0006\u0019"}, d2 = {"Lio/ktor/server/netty/CoroutineListener;", "T", "Lio/netty/util/concurrent/Future;", "F", "Lio/netty/util/concurrent/GenericFutureListener;", "Lkotlin/Function1;", "", "", "Lkotlinx/coroutines/CompletionHandler;", "future", "Lc74;", "continuation", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "exception", "<init>", "(Lio/netty/util/concurrent/Future;Lc74;Lkotlin/jvm/functions/Function2;)V", "operationComplete", "(Lio/netty/util/concurrent/Future;)V", "p1", "invoke", "(Ljava/lang/Throwable;)V", "Lio/netty/util/concurrent/Future;", "Lc74;", "Lkotlin/jvm/functions/Function2;", "ktor-server-netty"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class CoroutineListener<T, F extends Future<T>> implements GenericFutureListener<F>, Function1<Throwable, Unit> {
    private final c74 continuation;
    private final Function2<Throwable, Continuation<? super T>, Unit> exception;
    private final F future;

    /* JADX WARN: Multi-variable type inference failed */
    public CoroutineListener(F f, c74 c74Var, Function2<? super Throwable, ? super Continuation<? super T>, Unit> function2) {
        f.getClass();
        c74Var.getClass();
        function2.getClass();
        this.future = f;
        this.continuation = c74Var;
        this.exception = function2;
        c74Var.i(this);
    }

    public void invoke(Throwable p1) {
        this.future.removeListener(this);
        if (this.continuation.isCancelled()) {
            this.future.cancel(false);
        }
    }

    @Override // io.netty.util.concurrent.GenericFutureListener
    public void operationComplete(F future) {
        future.getClass();
        try {
            Object obj = future.get();
            c74 c74Var = this.continuation;
            ect ectVar = gct.c;
            c74Var.resumeWith(obj);
        } catch (Throwable th) {
            this.exception.invoke(CIOKt.unwrap(th), this.continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return Unit.a;
    }
}
