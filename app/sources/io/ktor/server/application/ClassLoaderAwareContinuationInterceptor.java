package io.ktor.server.application;

import ch.qos.logback.core.joran.action.Action;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.e;
import kotlin.coroutines.f;
import kotlin.coroutines.g;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001e\u0010\n\u001a\u0006\u0012\u0002\b\u00030\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lio/ktor/server/application/ClassLoaderAwareContinuationInterceptor;", "Lkotlin/coroutines/e;", "<init>", "()V", "T", "Lkotlin/coroutines/Continuation;", "continuation", "interceptContinuation", "(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;", "Lkotlin/coroutines/g;", Action.KEY_ATTRIBUTE, "Lkotlin/coroutines/g;", "getKey", "()Lkotlin/coroutines/g;", "ktor-server-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class ClassLoaderAwareContinuationInterceptor implements e {
    public static final ClassLoaderAwareContinuationInterceptor INSTANCE = new ClassLoaderAwareContinuationInterceptor();
    private static final g key = new g() { // from class: io.ktor.server.application.ClassLoaderAwareContinuationInterceptor$key$1
    };

    private ClassLoaderAwareContinuationInterceptor() {
    }

    @Override // kotlin.coroutines.CoroutineContext
    public <R> R fold(R r, Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
        function2.getClass();
        return (R) f.a(this, r, function2);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public <E extends CoroutineContext.Element> E get(g gVar) {
        return (E) d.a(this, gVar);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    public g getKey() {
        return key;
    }

    @Override // kotlin.coroutines.e
    public <T> Continuation<T> interceptContinuation(Continuation<? super T> continuation) {
        continuation.getClass();
        return new Continuation<T>(continuation, Thread.currentThread().getContextClassLoader()) { // from class: io.ktor.server.application.ClassLoaderAwareContinuationInterceptor.interceptContinuation.1
            final /* synthetic */ ClassLoader $classLoader;
            final /* synthetic */ Continuation<T> $continuation;
            private final CoroutineContext context;

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.$continuation = continuation;
                this.$classLoader = classLoader;
                this.context = continuation.getContext();
            }

            @Override // kotlin.coroutines.Continuation
            public CoroutineContext getContext() {
                return this.context;
            }

            @Override // kotlin.coroutines.Continuation
            public void resumeWith(Object result) {
                Thread.currentThread().setContextClassLoader(this.$classLoader);
                this.$continuation.resumeWith(result);
            }
        };
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext minusKey(g gVar) {
        return d.b(this, gVar);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext plus(CoroutineContext coroutineContext) {
        coroutineContext.getClass();
        return f.d(this, coroutineContext);
    }

    @Override // kotlin.coroutines.e
    public void releaseInterceptedContinuation(Continuation<?> continuation) {
        continuation.getClass();
    }
}
