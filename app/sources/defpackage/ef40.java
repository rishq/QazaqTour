package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import io.ktor.sse.ServerSentEventKt;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ef40 {
    public final aij a;
    public boolean b;
    public long c;
    public long d;

    public ef40(aij aijVar) {
        uhj.X(aijVar, "ticker");
        this.a = aijVar;
    }

    public final void a() {
        uhj.Z("This stopwatch is already running.", !this.b);
        this.b = true;
        this.d = this.a.U();
    }

    public final String toString() {
        TimeUnit timeUnit;
        String str;
        long jU = this.b ? (this.a.U() - this.d) + this.c : this.c;
        long j = jU / 86400000000000L;
        TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
        if (j > 0) {
            timeUnit = TimeUnit.DAYS;
        } else if (jU / 3600000000000L > 0) {
            timeUnit = TimeUnit.HOURS;
        } else if (jU / 60000000000L > 0) {
            timeUnit = TimeUnit.MINUTES;
        } else if (jU / 1000000000 > 0) {
            timeUnit = TimeUnit.SECONDS;
        } else if (jU / 1000000 > 0) {
            timeUnit = TimeUnit.MILLISECONDS;
        } else {
            timeUnit = jU / 1000 > 0 ? TimeUnit.MICROSECONDS : timeUnit2;
        }
        String str2 = String.format(Locale.ROOT, "%.4g", Double.valueOf(jU / timeUnit2.convert(1L, timeUnit)));
        switch (qe40.a[timeUnit.ordinal()]) {
            case 1:
                str = "ns";
                break;
            case 2:
                str = "μs";
                break;
            case 3:
                str = "ms";
                break;
            case 4:
                str = "s";
                break;
            case 5:
                str = "min";
                break;
            case 6:
                str = "h";
                break;
            case 7:
                str = DateTokenConverter.CONVERTER_KEY;
                break;
            default:
                throw new AssertionError();
        }
        return d6e.B(str2, ServerSentEventKt.SPACE, str);
    }
}
