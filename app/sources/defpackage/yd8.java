package defpackage;

import android.content.Context;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class yd8 {
    public static DateTimeFormatter a;
    public static DateTimeFormatter b;
    public static DateTimeFormatter c;

    static {
        FormatStyle formatStyle = FormatStyle.SHORT;
        a = DateTimeFormatter.ofLocalizedTime(formatStyle);
        b = DateTimeFormatter.ofLocalizedDate(formatStyle);
        c = DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM);
    }

    public static DateTimeFormatter a(DateFormat dateFormat) {
        if ((dateFormat instanceof SimpleDateFormat ? (SimpleDateFormat) dateFormat : null) == null) {
            return null;
        }
        return DateTimeFormatter.ofPattern(((SimpleDateFormat) dateFormat).toPattern());
    }

    public static void b(Context context) {
        context.getClass();
        DateFormat timeFormat = android.text.format.DateFormat.getTimeFormat(context);
        timeFormat.getClass();
        DateTimeFormatter dateTimeFormatterA = a(timeFormat);
        if (dateTimeFormatterA == null) {
            dateTimeFormatterA = a;
        }
        a = dateTimeFormatterA;
        DateFormat dateFormat = android.text.format.DateFormat.getDateFormat(context);
        dateFormat.getClass();
        DateTimeFormatter dateTimeFormatterA2 = a(dateFormat);
        if (dateTimeFormatterA2 == null) {
            dateTimeFormatterA2 = b;
        }
        b = dateTimeFormatterA2;
        DateFormat mediumDateFormat = android.text.format.DateFormat.getMediumDateFormat(context);
        mediumDateFormat.getClass();
        DateTimeFormatter dateTimeFormatterA3 = a(mediumDateFormat);
        if (dateTimeFormatterA3 == null) {
            dateTimeFormatterA3 = c;
        }
        c = dateTimeFormatterA3;
        android.text.format.DateFormat.is24HourFormat(context);
    }
}
