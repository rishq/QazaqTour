package defpackage;

import io.ktor.sse.ServerSentEventKt;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class ec10 {
    public static volatile Locale a;
    public static final DecimalFormat b = new DecimalFormat("###,###,##0.00");
    public static final DecimalFormat c = new DecimalFormat("###,###,##0.0");
    public static final DecimalFormat d = new DecimalFormat("###,###,###");

    public static String a(double d2) {
        h();
        return b.format(d2);
    }

    public static String b(double d2) {
        h();
        return c.format(d2);
    }

    public static String c(double d2) {
        h();
        return d.format(d2);
    }

    public static String d(long j) {
        int i = (int) (j % 2147483647L);
        int i2 = i / 3600;
        int i3 = i % 3600;
        StringBuffer stringBuffer = new StringBuffer();
        g(i2, false, stringBuffer);
        stringBuffer.append(ServerSentEventKt.COLON);
        g(i3 / 60, true, stringBuffer);
        stringBuffer.append(ServerSentEventKt.COLON);
        g(i3 % 60, true, stringBuffer);
        return stringBuffer.toString();
    }

    public static String e(int i) {
        StringBuffer stringBuffer = new StringBuffer();
        g(i / 60, false, stringBuffer);
        stringBuffer.append(ServerSentEventKt.COLON);
        g(i % 60, true, stringBuffer);
        return stringBuffer.toString();
    }

    public static String f(long j) {
        long j2 = j / 3600;
        long j3 = j % 3600;
        long j4 = j3 / 60;
        long j5 = j3 % 60;
        StringBuffer stringBuffer = new StringBuffer();
        boolean z = j2 > 0;
        if (z) {
            g(j2, false, stringBuffer);
            stringBuffer.append(ServerSentEventKt.COLON);
        }
        g(j4, z, stringBuffer);
        stringBuffer.append(ServerSentEventKt.COLON);
        g(j5, true, stringBuffer);
        return stringBuffer.toString();
    }

    public static void g(long j, boolean z, StringBuffer stringBuffer) {
        if (j <= 0) {
            if (z) {
                stringBuffer.append("00");
                return;
            } else {
                stringBuffer.append("0");
                return;
            }
        }
        if (j >= 10) {
            stringBuffer.append(j);
            return;
        }
        if (z) {
            stringBuffer.append("0");
        }
        stringBuffer.append(j);
    }

    public static void h() {
        Locale locale = Locale.getDefault();
        if (locale.equals(a)) {
            return;
        }
        synchronized (ec10.class) {
            try {
                if (!locale.equals(a)) {
                    DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(locale);
                    d.setDecimalFormatSymbols(decimalFormatSymbols);
                    c.setDecimalFormatSymbols(decimalFormatSymbols);
                    b.setDecimalFormatSymbols(decimalFormatSymbols);
                    a = locale;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
