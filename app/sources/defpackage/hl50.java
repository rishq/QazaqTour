package defpackage;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class hl50 {
    public static final SimpleDateFormat a;
    public static final StringBuilder b;

    static {
        Locale locale = Locale.ROOT;
        a = new SimpleDateFormat("MM-dd HH:mm:ss.SSS", locale);
        new SimpleDateFormat("MM-dd HH:mm:ss", locale);
        b = new StringBuilder(33);
    }

    public static String a(long j) {
        String string;
        StringBuilder sb = b;
        synchronized (sb) {
            sb.setLength(0);
            b(j, sb);
            string = sb.toString();
        }
        return string;
    }

    public static void b(long j, StringBuilder sb) {
        if (j == 0) {
            sb.append("0s");
            return;
        }
        sb.ensureCapacity(sb.length() + 27);
        boolean z = false;
        if (j < 0) {
            sb.append("-");
            if (j != Long.MIN_VALUE) {
                j = -j;
            } else {
                z = true;
                j = Long.MAX_VALUE;
            }
        }
        if (j >= CoreConstants.MILLIS_IN_ONE_DAY) {
            sb.append(j / CoreConstants.MILLIS_IN_ONE_DAY);
            sb.append(DateTokenConverter.CONVERTER_KEY);
            j %= CoreConstants.MILLIS_IN_ONE_DAY;
        }
        if (z) {
            j++;
        }
        if (j >= CoreConstants.MILLIS_IN_ONE_HOUR) {
            sb.append(j / CoreConstants.MILLIS_IN_ONE_HOUR);
            sb.append("h");
            j %= CoreConstants.MILLIS_IN_ONE_HOUR;
        }
        if (j >= 60000) {
            sb.append(j / 60000);
            sb.append("m");
            j %= 60000;
        }
        if (j >= 1000) {
            sb.append(j / 1000);
            sb.append("s");
            j %= 1000;
        }
        if (j > 0) {
            sb.append(j);
            sb.append("ms");
        }
    }
}
