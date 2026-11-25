package io.ktor.util.logging;

import defpackage.fbu;
import defpackage.tos;
import io.ktor.http.ContentType;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.slf4j.Logger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u001d\u0010\u0005\u001a\u00020\u0004*\u00060\u0000j\u0002`\u00012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a)\u0010\n\u001a\u00020\u0004*\u00060\u0000j\u0002`\u00012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0086\bø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\f"}, d2 = {"Lorg/slf4j/Logger;", "Lio/ktor/util/logging/Logger;", "", "exception", "", "error", "(Lorg/slf4j/Logger;Ljava/lang/Throwable;)V", "Lkotlin/Function0;", "", ContentType.Message.TYPE, "trace", "(Lorg/slf4j/Logger;Lkotlin/jvm/functions/Function0;)V", "ktor-utils"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class LoggerKt {
    public static final void error(Logger logger, Throwable th) {
        logger.getClass();
        th.getClass();
        String message = th.getMessage();
        if (message == null) {
            StringBuilder sb = new StringBuilder("Exception of type ");
            message = fbu.g(tos.a, th.getClass(), sb);
        }
        logger.error(message, th);
    }

    public static final void trace(Logger logger, Function0<String> function0) {
        logger.getClass();
        function0.getClass();
        if (LoggerJvmKt.isTraceEnabled(logger)) {
            logger.trace((String) function0.invoke());
        }
    }
}
