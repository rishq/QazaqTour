package defpackage;

import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class nwi {
    public static final DateTimeFormatter a = DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM);
    public static final DateTimeFormatter b = DateTimeFormatter.ofLocalizedTime(FormatStyle.SHORT);

    public static final ZonedDateTime a(ZonedDateTime zonedDateTime) {
        zonedDateTime.getClass();
        ZonedDateTime zonedDateTimePlus = zonedDateTime.truncatedTo(ChronoUnit.HOURS).plus(((long) gmk.b(zonedDateTime.getMinute() / 15.0f)) * 15, (TemporalUnit) ChronoUnit.MINUTES);
        zonedDateTimePlus.getClass();
        return zonedDateTimePlus;
    }
}
