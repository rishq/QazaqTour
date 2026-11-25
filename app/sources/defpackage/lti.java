package defpackage;

import java.time.Duration;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class lti {
    public static final DateTimeFormatter a;

    static {
        DateTimeFormatter dateTimeFormatterOfLocalizedTime = DateTimeFormatter.ofLocalizedTime(FormatStyle.SHORT);
        dateTimeFormatterOfLocalizedTime.getClass();
        a = dateTimeFormatterOfLocalizedTime;
    }

    public static final boolean a(jri jriVar, long j) {
        jriVar.getClass();
        ZonedDateTime zonedDateTimeC = c(jriVar);
        return zonedDateTimeC != null && Duration.between(ZonedDateTime.now(), zonedDateTimeC).toMinutes() > j;
    }

    public static final boolean b(jri jriVar) {
        jriVar.getClass();
        return (jriVar.g() == null || jriVar.d() == null || jriVar.j() != null) ? false : true;
    }

    public static final ZonedDateTime c(jri jriVar) {
        jriVar.getClass();
        String strD = jriVar.d();
        if (strD != null) {
            return Instant.parse(strD).atZone(ZoneId.systemDefault());
        }
        return null;
    }
}
