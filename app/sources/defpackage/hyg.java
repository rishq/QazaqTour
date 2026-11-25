package defpackage;

import io.ktor.sse.ServerSentEventKt;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.FieldPosition;
import java.text.ParsePosition;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.SimpleTimeZone;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class hyg extends DateFormat {
    public static final SimpleTimeZone c = new SimpleTimeZone(0, "Z");
    public static volatile DecimalFormat d;
    public static volatile DecimalFormat e;
    public static volatile Pattern f;
    public GregorianCalendar b;

    static {
        Locale locale = Locale.US;
        d = new DecimalFormat("00", DecimalFormatSymbols.getInstance(locale));
        e = new DecimalFormat("0000", DecimalFormatSymbols.getInstance(locale));
        f = Pattern.compile("(\\d{4})-(\\d{2})-(\\d{2})[tT\\s](\\d{2}):(\\d{2}):(\\d{2})(\\.\\d+)?(?:([zZ])|(?:(\\+|\\-)(\\d{2}):(\\d{2})))");
    }

    public hyg(long j, TimeZone timeZone) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar(timeZone);
        this.b = gregorianCalendar;
        gregorianCalendar.setTimeInMillis(j);
    }

    public static String a() {
        return d(System.currentTimeMillis(), c);
    }

    public static void b(String str, GregorianCalendar gregorianCalendar) {
        Matcher matcher = f.matcher(str);
        if (!matcher.matches()) {
            k530.l(rr4.l("Invalid date/time: ", str));
            return;
        }
        gregorianCalendar.clear();
        gregorianCalendar.set(1, Integer.parseInt(matcher.group(1)));
        gregorianCalendar.set(2, Integer.parseInt(matcher.group(2)) - 1);
        gregorianCalendar.set(5, Integer.parseInt(matcher.group(3)));
        gregorianCalendar.set(11, Integer.parseInt(matcher.group(4)));
        gregorianCalendar.set(12, Integer.parseInt(matcher.group(5)));
        gregorianCalendar.set(13, Integer.parseInt(matcher.group(6)));
        if (matcher.group(7) != null) {
            gregorianCalendar.set(14, (int) (Float.parseFloat(matcher.group(7)) * 1000.0f));
        }
        if (matcher.group(8) != null) {
            gregorianCalendar.setTimeZone(new SimpleTimeZone(0, "Z"));
            return;
        }
        int i = ((Integer.parseInt(matcher.group(10)) * 60) + Integer.parseInt(matcher.group(11))) * (matcher.group(9).equals("-") ? -1 : 1);
        gregorianCalendar.setTimeZone(new SimpleTimeZone(i * 60000, Integer.toString(i)));
    }

    public static long c(String str) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        b(str, gregorianCalendar);
        return gregorianCalendar.getTimeInMillis();
    }

    public static String d(long j, TimeZone timeZone) {
        return new hyg(j, timeZone).toString();
    }

    public static hyg e(String str) {
        hyg hygVar = new hyg();
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        b(str, gregorianCalendar);
        hygVar.b = gregorianCalendar;
        return hygVar;
    }

    @Override // java.text.DateFormat
    public final StringBuffer format(Date date, StringBuffer stringBuffer, FieldPosition fieldPosition) {
        hyg hygVar = new hyg();
        GregorianCalendar gregorianCalendar = new GregorianCalendar(c);
        hygVar.b = gregorianCalendar;
        gregorianCalendar.setTime(date);
        stringBuffer.append(hygVar);
        return stringBuffer;
    }

    @Override // java.text.DateFormat
    public final Calendar getCalendar() {
        return (Calendar) this.b.clone();
    }

    @Override // java.text.DateFormat
    public final Date parse(String str) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        b(str, gregorianCalendar);
        return gregorianCalendar.getTime();
    }

    public final String toString() {
        GregorianCalendar gregorianCalendar = this.b;
        StringBuilder sb = new StringBuilder();
        sb.append(e.format(gregorianCalendar.get(1)));
        sb.append("-");
        sb.append(d.format(gregorianCalendar.get(2) + 1));
        sb.append("-");
        sb.append(d.format(gregorianCalendar.get(5)));
        sb.append("T");
        sb.append(d.format(gregorianCalendar.get(11)));
        sb.append(ServerSentEventKt.COLON);
        sb.append(d.format(gregorianCalendar.get(12)));
        sb.append(ServerSentEventKt.COLON);
        sb.append(d.format(gregorianCalendar.get(13)));
        int i = gregorianCalendar.get(14);
        if (i != 0) {
            sb.append(".");
            sb.append((int) (i / 10.0f));
        }
        int i2 = (gregorianCalendar.get(16) + gregorianCalendar.get(15)) / 60000;
        if (i2 == 0) {
            sb.append("Z");
        } else {
            if (i2 < 0) {
                i2 = -i2;
                sb.append("-");
            } else {
                sb.append(Marker.ANY_NON_NULL_MARKER);
            }
            int i3 = i2 / 60;
            sb.append(d.format(i3));
            sb.append(ServerSentEventKt.COLON);
            sb.append(d.format(i2 - (i3 * 60)));
        }
        return sb.toString();
    }

    @Override // java.text.DateFormat
    public final Date parse(String str, ParsePosition parsePosition) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        b(str, gregorianCalendar);
        return gregorianCalendar.getTime();
    }
}
