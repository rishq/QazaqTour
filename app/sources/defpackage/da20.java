package defpackage;

import java.util.Calendar;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class da20 {
    public static final AtomicReference a = new AtomicReference();

    public static long a(long j) {
        Calendar calendarD = d(null);
        calendarD.setTimeInMillis(j);
        return b(calendarD).getTimeInMillis();
    }

    public static Calendar b(Calendar calendar) {
        Calendar calendarD = d(calendar);
        Calendar calendarD2 = d(null);
        calendarD2.set(calendarD.get(1), calendarD.get(2), calendarD.get(5));
        return calendarD2;
    }

    public static Calendar c() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        calendar.setTimeZone(TimeZone.getTimeZone("UTC"));
        return calendar;
    }

    public static Calendar d(Calendar calendar) {
        Calendar calendar2 = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        if (calendar == null) {
            calendar2.clear();
            return calendar2;
        }
        calendar2.setTimeInMillis(calendar.getTimeInMillis());
        return calendar2;
    }
}
