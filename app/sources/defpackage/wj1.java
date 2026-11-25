package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract class wj1 {
    public static final Logger a = Logger.getLogger("io.opentelemetry.usage");
    public static final AtomicBoolean b = new AtomicBoolean();

    public static void a(String str, Class cls, String str2) {
        String strConcat = str2.concat(" is null");
        boolean zCompareAndSet = b.compareAndSet(false, true);
        Logger logger = a;
        if (zCompareAndSet) {
            logger.warning("OpenTelemetry API usage issue detected. To see more details, enable FINEST logging for io.opentelemetry.usage. Stacktraces are included to identify the offending call site.");
        }
        Level level = Level.FINEST;
        if (logger.isLoggable(level)) {
            logger.log(level, rr4.r(new StringBuilder(cls.getSimpleName()), ".", str, "(): ", strConcat), new Throwable());
        }
    }
}
