package defpackage;

import ch.qos.logback.core.CoreConstants;
import com.qazaqtour.qazaqtour.R;
import java.text.ParseException;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class gbe {
    public final zd8 a;

    public gbe(zd8 zd8Var) {
        zd8Var.getClass();
        this.a = zd8Var;
    }

    public final cpy a(String str) {
        String str2;
        zd8 zd8Var = this.a;
        str.getClass();
        try {
            nop nopVar = nop.YearMonthDay;
            zd8Var.getClass();
            Date dateB = zd8.b(str, nopVar);
            Date date = new Date();
            if (date.getTime() - dateB.getTime() < CoreConstants.MILLIS_IN_ONE_DAY) {
                return new bpy(R.string.gallery_today);
            }
            if (date.getTime() - dateB.getTime() < 172800000) {
                return new bpy(R.string.gallery_yesterday);
            }
            vu9 vu9Var = wu9.c;
            long jH0 = bb20.H0(dateB.toInstant().getEpochSecond(), cv9.SECONDS);
            int i = xty.b;
            if (wu9.f(jH0) > 0) {
                str2 = ZonedDateTime.ofInstant(Instant.ofEpochMilli(wu9.f(jH0)), ZoneId.systemDefault()).format(DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM).withLocale(Locale.getDefault()));
                str2.getClass();
            } else {
                str2 = "";
            }
            return new apy(str2);
        } catch (ParseException e) {
            y.b("GallerySightsSectionDateFormatter", "Error parsing photo date", e);
            return new apy("");
        }
    }
}
