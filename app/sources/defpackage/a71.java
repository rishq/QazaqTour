package defpackage;

import android.util.Log;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.logging.Handler;
import java.util.logging.LogRecord;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class a71 extends Handler {
    public static final a71 a = new a71();

    @Override // java.util.logging.Handler
    public final void publish(LogRecord logRecord) {
        int iMin;
        logRecord.getClass();
        CopyOnWriteArraySet copyOnWriteArraySet = z61.a;
        String loggerName = logRecord.getLoggerName();
        loggerName.getClass();
        int iQ = d0f.q(logRecord);
        String message = logRecord.getMessage();
        message.getClass();
        Throwable thrown = logRecord.getThrown();
        String strJ = (String) z61.b.get(loggerName);
        if (strJ == null) {
            strJ = sdx.J(23, loggerName);
        }
        if (Log.isLoggable(strJ, iQ)) {
            if (thrown != null) {
                StringBuilder sbT = d6e.t(message, '\n');
                sbT.append(Log.getStackTraceString(thrown));
                message = sbT.toString();
            }
            int length = message.length();
            int i = 0;
            while (i < length) {
                int iQ2 = StringsKt.Q(message, '\n', i, 4);
                if (iQ2 == -1) {
                    iQ2 = length;
                }
                while (true) {
                    iMin = Math.min(iQ2, i + 4000);
                    Log.println(iQ, strJ, message.substring(i, iMin));
                    if (iMin >= iQ2) {
                        break;
                    } else {
                        i = iMin;
                    }
                }
                i = iMin + 1;
            }
        }
    }

    @Override // java.util.logging.Handler
    public final void close() {
    }

    @Override // java.util.logging.Handler
    public final void flush() {
    }
}
