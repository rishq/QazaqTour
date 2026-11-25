package defpackage;

import android.content.Context;
import android.text.format.DateFormat;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class nlo {
    public static final DateTimeFormatter b = DateTimeFormatter.ofPattern("HH:mm");
    public static final DateTimeFormatter c = DateTimeFormatter.ofPattern("h:mm a");
    public static final DateTimeFormatter d = DateTimeFormatter.ofPattern("HH:00");
    public static final DateTimeFormatter e = DateTimeFormatter.ofPattern("h:00 a");
    public final Context a;

    public nlo(Context context) {
        this.a = context;
    }

    public final apy a(ZonedDateTime zonedDateTime) {
        zonedDateTime.getClass();
        DateTimeFormatter dateTimeFormatterWithLocale = (DateFormat.is24HourFormat(this.a) ? b : c).withLocale(Locale.getDefault());
        dateTimeFormatterWithLocale.getClass();
        String str = zonedDateTime.format(dateTimeFormatterWithLocale);
        str.getClass();
        String lowerCase = str.toLowerCase(Locale.ROOT);
        return yjx.g(lowerCase, lowerCase);
    }
}
