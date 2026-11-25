package io.ktor.server.netty;

import defpackage.d74;
import defpackage.ect;
import defpackage.fct;
import defpackage.gct;
import defpackage.kb;
import defpackage.ozg;
import defpackage.vo6;
import io.ktor.util.cio.ChannelWriteException;
import io.ktor.util.logging.KtorSimpleLoggerJvmKt;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.util.concurrent.Future;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import org.slf4j.Logger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001a \u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0086@¢\u0006\u0004\b\u0002\u0010\u0003\u001a \u0010\u0004\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0086@¢\u0006\u0004\b\u0004\u0010\u0003\u001a@\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u001e\u0010\t\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u0004\u0012\u00020\b0\u0005H\u0086@¢\u0006\u0004\b\u0002\u0010\n\u001a\u0014\u0010\u000b\u001a\u00020\u0006*\u00020\u0006H\u0082\u0010¢\u0006\u0004\b\u000b\u0010\f\"\u0018\u0010\u000f\u001a\u00060\rj\u0002`\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010\"0\u0010\u0011\u001a\u0018\u0012\u0004\u0012\u00020\u0006\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0007\u0012\u0004\u0012\u00020\b0\u00058\u0002X\u0082\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u0012\u0004\b\u0013\u0010\u0014\"0\u0010\u0015\u001a\u0018\u0012\u0004\u0012\u00020\u0006\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0007\u0012\u0004\u0012\u00020\b0\u00058\u0002X\u0082\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u0012\u0004\b\u0016\u0010\u0014¨\u0006\u0017"}, d2 = {"T", "Lio/netty/util/concurrent/Future;", "suspendAwait", "(Lio/netty/util/concurrent/Future;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "suspendWriteAwait", "Lkotlin/Function2;", "", "Lkotlin/coroutines/Continuation;", "", "exception", "(Lio/netty/util/concurrent/Future;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unwrap", "(Ljava/lang/Throwable;)Ljava/lang/Throwable;", "Lorg/slf4j/Logger;", "Lio/ktor/util/logging/Logger;", "LOG", "Lorg/slf4j/Logger;", "identityErrorHandler", "Lkotlin/jvm/functions/Function2;", "getIdentityErrorHandler$annotations", "()V", "wrappingErrorHandler", "getWrappingErrorHandler$annotations", "ktor-server-netty"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CIOKt {
    private static final Logger LOG = KtorSimpleLoggerJvmKt.KtorSimpleLogger("io.ktor.server.netty.CIO");
    private static final Function2<Throwable, Continuation<?>, Unit> identityErrorHandler = new kb(HttpConstants.CR);
    private static final Function2<Throwable, Continuation<?>, Unit> wrappingErrorHandler = new kb((byte) 14);

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit identityErrorHandler$lambda$0(Throwable th, Continuation continuation) {
        th.getClass();
        continuation.getClass();
        ect ectVar = gct.c;
        continuation.resumeWith(new fct(th));
        return Unit.a;
    }

    public static final <T> Object suspendAwait(Future<T> future, Function2<? super Throwable, ? super Continuation<? super T>, Unit> function2, Continuation<? super T> continuation) throws Throwable {
        if (future.isDone()) {
            try {
                return future.get();
            } catch (Throwable th) {
                throw unwrap(th);
            }
        }
        d74 d74Var = new d74(1, ozg.b(continuation));
        d74Var.q();
        future.addListener(new CoroutineListener(future, d74Var, function2));
        Object objO = d74Var.o();
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        return objO;
    }

    public static final <T> Object suspendWriteAwait(Future<T> future, Continuation<? super T> continuation) {
        return suspendAwait(future, wrappingErrorHandler, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Throwable unwrap(Throwable th) {
        while ((th instanceof ExecutionException) && th.getCause() != null) {
            th = th.getCause();
            th.getClass();
        }
        return th;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit wrappingErrorHandler$lambda$1(Throwable th, Continuation continuation) {
        th.getClass();
        continuation.getClass();
        if (th instanceof IOException) {
            ect ectVar = gct.c;
            continuation.resumeWith(new fct(new ChannelWriteException("Write operation future failed", th)));
        } else {
            ect ectVar2 = gct.c;
            continuation.resumeWith(new fct(th));
        }
        return Unit.a;
    }

    private static /* synthetic */ void getIdentityErrorHandler$annotations() {
    }

    private static /* synthetic */ void getWrappingErrorHandler$annotations() {
    }

    public static final <T> Object suspendAwait(Future<T> future, Continuation<? super T> continuation) {
        return suspendAwait(future, identityErrorHandler, continuation);
    }
}
