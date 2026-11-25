package io.ktor.server.engine;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import defpackage.de1;
import defpackage.jo6;
import defpackage.ko6;
import defpackage.oo6;
import java.io.IOException;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.f;
import kotlin.coroutines.g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import org.slf4j.Logger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\u0010\u0005\u001a\f\u0012\b\u0012\u00060\u0003j\u0002`\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007B\u0015\b\u0016\u0012\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0004\b\u0006\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0005\u001a\f\u0012\b\u0012\u00060\u0003j\u0002`\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\u0018\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lio/ktor/server/engine/DefaultUncaughtExceptionHandler;", "Lko6;", "Lkotlin/Function0;", "Lorg/slf4j/Logger;", "Lio/ktor/util/logging/Logger;", "logger", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "(Lorg/slf4j/Logger;)V", "Lkotlin/coroutines/CoroutineContext;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "Lkotlin/jvm/functions/Function0;", "Lkotlin/coroutines/g;", "getKey", "()Lkotlin/coroutines/g;", Action.KEY_ATTRIBUTE, "ktor-server-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DefaultUncaughtExceptionHandler implements ko6 {
    private final Function0<Logger> logger;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DefaultUncaughtExceptionHandler(Logger logger) {
        this(new de1(logger, (byte) 6));
        logger.getClass();
    }

    @Override // kotlin.coroutines.CoroutineContext
    public <R> R fold(R r, Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
        return (R) f.a(this, r, function2);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public <E extends CoroutineContext.Element> E get(g gVar) {
        return (E) f.b(this, gVar);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    public g getKey() {
        return jo6.b;
    }

    @Override // defpackage.ko6
    public void handleException(CoroutineContext context, Throwable exception) {
        context.getClass();
        exception.getClass();
        if ((exception instanceof CancellationException) || (exception instanceof IOException)) {
            return;
        }
        Object string = (oo6) context.get(oo6.c);
        if (string == null) {
            string = context.toString();
        }
        ((Logger) this.logger.invoke()).error("Unhandled exception caught for " + string, exception);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext minusKey(g gVar) {
        return f.c(this, gVar);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext plus(CoroutineContext coroutineContext) {
        return f.d(this, coroutineContext);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DefaultUncaughtExceptionHandler(Function0<? extends Logger> function0) {
        function0.getClass();
        this.logger = function0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Logger _init_$lambda$0(Logger logger) {
        return logger;
    }
}
