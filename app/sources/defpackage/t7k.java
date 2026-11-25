package defpackage;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.ranges.IntRange;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class t7k {
    public static final IntRange b = new IntRange(0, 6, 1);
    public static final IntRange c = new IntRange(-1, 7, 1);
    public static final IntRange d = new IntRange(0, 23, 1);
    public static final List e = iz4.j(0, 30);
    public final g4y a;

    public t7k(g4y g4yVar) {
        g4yVar.getClass();
        this.a = g4yVar;
    }

    public final ArrayList a(ZoneId zoneId) {
        zoneId.getClass();
        IntRange intRange = b;
        ArrayList arrayList = new ArrayList(jz4.q(10, intRange));
        Iterator it = intRange.iterator();
        while (((oug) it).d) {
            ZoneId zoneId2 = zoneId;
            LocalDate localDatePlusDays = Instant.ofEpochMilli(wu9.f(((duy) this.a).a())).atZone(zoneId2).toLocalDate().plusDays(((hug) it).nextInt());
            localDatePlusDays.getClass();
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = d.iterator();
            while (((oug) it2).d) {
                int iNextInt = ((hug) it2).nextInt();
                List list = e;
                ArrayList arrayList3 = new ArrayList(jz4.q(10, list));
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    arrayList3.add(ZonedDateTime.of(localDatePlusDays.getYear(), localDatePlusDays.getMonthValue(), localDatePlusDays.getDayOfMonth(), iNextInt, ((Number) it3.next()).intValue(), 0, 0, zoneId2));
                    zoneId2 = zoneId;
                }
                oz4.w(arrayList2, arrayList3);
                zoneId2 = zoneId;
            }
            arrayList.add(arrayList2);
        }
        return arrayList;
    }

    public final String b() {
        return c(((duy) this.a).a());
    }

    /* JADX WARN: Code duplicated, block: B:18:0x00c8  */
    public final String c(long j) {
        vu9 vu9Var = wu9.c;
        cv9 cv9Var = cv9.SECONDS;
        long jN = wu9.q(j, cv9Var) % 1800 >= 900 ? wu9.n(bb20.H0((wu9.q(j, cv9Var) / 1800) * 1800, cv9Var), bb20.G0(1800, cv9Var)) : bb20.H0((wu9.q(j, cv9Var) / 1800) * 1800, cv9Var);
        long jA = ((duy) this.a).a();
        cv9 cv9Var2 = cv9.DAYS;
        long jQ = wu9.q(jA, cv9Var2);
        wu9.e(jA);
        wu9.g(jA);
        wu9.i(jA);
        long jQ2 = wu9.q(jN, cv9Var2);
        wu9.e(jN);
        wu9.g(jN);
        wu9.i(jN);
        long j2 = jQ2 - jQ;
        String strI = j2 < 0 ? d6e.i(Math.abs(j2), "-") : d6e.i(j2, Marker.ANY_NON_NULL_MARKER);
        wu9.q(jN, cv9Var2);
        int iE = wu9.e(jN);
        int iG = wu9.g(jN);
        wu9.i(jN);
        Locale locale = Locale.US;
        String str = String.format(locale, "%02d", Arrays.copyOf(new Object[]{Integer.valueOf(iE)}, 1));
        String str2 = String.format(locale, "%02d", Arrays.copyOf(new Object[]{Integer.valueOf(iG)}, 1));
        int i = (int) j2;
        int i2 = Integer.parseInt(str);
        int i3 = Integer.parseInt(str2);
        IntRange intRange = c;
        int i4 = intRange.b;
        int i5 = intRange.c;
        List list = e;
        if (i <= i5 && i4 <= i) {
            IntRange intRange2 = d;
            int i6 = intRange2.b;
            if (i2 > intRange2.c || i6 > i2 || !list.contains(Integer.valueOf(i3))) {
                if (i == 7) {
                }
                k530.l("Invalid time for overlays tile service: ".concat(xty.b(j)));
                return null;
            }
        } else if (i == 7 || i2 < 0 || i2 >= 13 || !list.contains(Integer.valueOf(i3))) {
            k530.l("Invalid time for overlays tile service: ".concat(xty.b(j)));
            return null;
        }
        return u.p(rr4.w("today", strI, "DT", str, "_"), str2, "_00Z");
    }
}
