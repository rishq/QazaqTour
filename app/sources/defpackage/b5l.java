package defpackage;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.a;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b5l implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ j5l c;
    public final /* synthetic */ LocalDate d;

    public /* synthetic */ b5l(LocalDate localDate, j5l j5lVar) {
        this.b = (byte) 2;
        this.d = localDate;
        this.c = j5lVar;
    }

    /* JADX WARN: Type inference failed for: r10v6, types: [java.time.ZonedDateTime] */
    /* JADX WARN: Type inference failed for: r11v10, types: [java.time.ZonedDateTime] */
    /* JADX WARN: Type inference failed for: r11v14, types: [java.time.ZonedDateTime] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        y4l y4lVar;
        byte b = this.b;
        LocalDate localDate = this.d;
        j5l j5lVar = this.c;
        switch (b) {
            case 0:
                localDate.getClass();
                LocalDate localDatePlusDays = localDate.plusDays(2L);
                localDatePlusDays.getClass();
                return j5lVar.e(localDatePlusDays, y9a.b);
            case 1:
                localDate.getClass();
                LocalDate localDatePlusDays2 = localDate.plusDays(10L);
                localDatePlusDays2.getClass();
                return j5lVar.e(localDatePlusDays2, y9a.b);
            case 2:
                LocalDate localDatePlusDays3 = localDate.plusDays(10L);
                localDatePlusDays3.getClass();
                List list = a5l.a;
                return j5lVar.e(localDatePlusDays3, a.c(new qzp(34L, localDatePlusDays3.toString(), localDatePlusDays3.minusDays(2L).atStartOfDay(a5l.b).minusSeconds(3600L).toString())));
            case 3:
                localDate.getClass();
                y9a y9aVar = y9a.b;
                return id00.a(j5lVar.e(localDate, y9aVar), new rxp(y9aVar), null, 114687);
            default:
                ZoneId zoneId = z4l.a;
                y9a y9aVar2 = y9a.b;
                localDate.getClass();
                y9aVar2.getClass();
                Double dValueOf = Double.valueOf(37.2591d);
                Double dValueOf2 = Double.valueOf(-112.95122d);
                ZoneId zoneId2 = z4l.a;
                String id = zoneId2.getId();
                zzp zzpVar = new zzp("Permits are required to hike the chains section of Angels Landing.", "Zion runs a lottery for each season, plus a day-before lottery for the next day's hikes.");
                fyp fypVar = new fyp("(435) 772-3256", a.c("Zion National Park, Springdale, UT 84767"));
                long j = 1;
                njj njjVar = new njj(1L, 60L);
                ArrayList arrayList = new ArrayList(jz4.q(10, njjVar));
                Iterator it = njjVar.iterator();
                while (((ljj) it).c) {
                    long j2 = j;
                    long jNextLong = ((yij) it).nextLong();
                    LocalDate localDatePlusDays4 = localDate.plusDays(jNextLong);
                    x4l x4lVar = y4l.Companion;
                    localDatePlusDays4.getClass();
                    x4lVar.getClass();
                    Iterator<E> it2 = y4l.getEntries().iterator();
                    do {
                        if (!it2.hasNext()) {
                            wg3.r("Collection contains no element matching the predicate.");
                            return null;
                        }
                        y4lVar = (y4l) it2.next();
                    } while (!y4lVar.getMonths().contains(localDatePlusDays4.getMonth()));
                    boolean z = jNextLong == j2;
                    String string = localDatePlusDays4.toString();
                    String string2 = z ? localDate.atTime(0, 1).atZone(zoneId2).toString() : null;
                    String string3 = z ? localDate.atTime(15, 0).atZone(zoneId2).toString() : null;
                    String string4 = z ? localDate.atTime(17, 0).atZone(zoneId2).toString() : null;
                    List list2 = z4l.b;
                    ZoneId zoneId3 = zoneId2;
                    zzp zzpVar2 = zzpVar;
                    arrayList.add(new yxp(string, string2, string3, string4, 125, (Integer) list2.get((int) (jNextLong % ((long) list2.size()))), z ? d6e.m(y4lVar.getApplicationUrl(), "/lottery/01b0ab55") : y4lVar.getApplicationUrl(), Long.valueOf(y4lVar.getPeriodId()), y4lVar.name(), 14));
                    j = j2;
                    zoneId2 = zoneId3;
                    zzpVar = zzpVar2;
                }
                zzp zzpVar3 = zzpVar;
                rxp rxpVar = new rxp(arrayList);
                wra<y4l> entries = y4l.getEntries();
                ArrayList arrayList2 = new ArrayList(jz4.q(10, entries));
                for (y4l y4lVar2 : entries) {
                    arrayList2.add(new e0q(Long.valueOf(y4lVar2.getPeriodId()), y4lVar2.name(), y4lVar2.getApplicationUrl()));
                }
                return j5lVar.h(new id00((Long) 91L, "Angels Landing", "Angels Landing Permits", "Zion National Park", "https://www.nps.gov/zion/planyourvisit/angels-landing-hiking-permits.htm", dValueOf, dValueOf2, id, "quota_only", zzpVar3, (nzp) null, (kyp) null, fypVar, rxpVar, (List) y9aVar2, arrayList2, 11264));
        }
    }

    public /* synthetic */ b5l(j5l j5lVar, LocalDate localDate, byte b) {
        this.b = b;
        this.c = j5lVar;
        this.d = localDate;
    }
}
