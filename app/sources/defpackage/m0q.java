package defpackage;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.chrono.ChronoZonedDateTime;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public interface m0q {
    static k0q h(m0q m0qVar, LocalDate localDate, LinkedHashSet linkedHashSet, Map map, LinkedHashSet linkedHashSet2, LocalDate localDate2, u0q u0qVar, int i) {
        if ((i & 1) != 0) {
            localDate = m0qVar.c();
        }
        LocalDate localDate3 = localDate;
        Set setE = linkedHashSet;
        if ((i & 2) != 0) {
            setE = m0qVar.e();
        }
        Set set = setE;
        if ((i & 4) != 0) {
            map = m0qVar.i();
        }
        Map map2 = map;
        Set setB = linkedHashSet2;
        if ((i & 8) != 0) {
            setB = m0qVar.b();
        }
        Set set2 = setB;
        if ((i & 16) != 0) {
            localDate2 = m0qVar.a();
        }
        LocalDate localDate4 = localDate2;
        if ((i & 32) != 0) {
            u0qVar = m0qVar.d();
        }
        m0qVar.getClass();
        return new k0q(localDate3, set, map2, set2, localDate4, u0qVar);
    }

    LocalDate a();

    Set b();

    LocalDate c();

    u0q d();

    Set e();

    default boolean f(LocalDate localDate) {
        localDate.getClass();
        return e().contains(localDate) || i().values().contains(localDate);
    }

    default h0q g(fd00 fd00Var, LocalDate localDate, f0q f0qVar) {
        ZonedDateTime zonedDateTime;
        Object next;
        ZonedDateTime zonedDateTime2;
        ZonedDateTime zonedDateTime3;
        ChronoZonedDateTime<LocalDate> chronoZonedDateTimeWithZoneSameInstant;
        ZonedDateTime zonedDateTime4;
        ChronoZonedDateTime<LocalDate> chronoZonedDateTimeWithZoneSameInstant2;
        List list = fd00Var.m;
        ZoneId zoneId = fd00Var.g;
        Iterator it = list.iterator();
        do {
            zonedDateTime = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((vxp) next).a.equals(localDate));
        vxp vxpVar = (vxp) next;
        if (vxpVar == null || (zonedDateTime4 = vxpVar.b) == null) {
            zonedDateTime2 = null;
        } else {
            if (zoneId != null && (chronoZonedDateTimeWithZoneSameInstant2 = zonedDateTime4.withZoneSameInstant(zoneId)) != null) {
                zonedDateTime4 = chronoZonedDateTimeWithZoneSameInstant2;
            }
            zonedDateTime2 = zonedDateTime4;
        }
        if (vxpVar != null && (zonedDateTime3 = vxpVar.c) != null) {
            zonedDateTime = (zoneId == null || (chronoZonedDateTimeWithZoneSameInstant = zonedDateTime3.withZoneSameInstant(zoneId)) == null) ? zonedDateTime3 : chronoZonedDateTimeWithZoneSameInstant;
        }
        return new h0q(localDate, zonedDateTime2, zonedDateTime, f0qVar, f(localDate), b().contains(localDate));
    }

    Map i();
}
