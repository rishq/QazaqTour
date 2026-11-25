package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.infra.db.database.content.DatabaseContent;
import java.time.DayOfWeek;
import java.time.Month;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.b;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ic00 extends c5q implements ki00 {
    public final DatabaseContent k;
    public final ofy l;
    public final b5i m;
    public final gb00 n;
    public final dc8 o;
    public final caz p;

    public ic00(DatabaseContent databaseContent, ofy ofyVar, b5i b5iVar, gb00 gb00Var) {
        databaseContent.getClass();
        ofyVar.getClass();
        this.k = databaseContent;
        this.l = ofyVar;
        this.m = b5iVar;
        this.n = gb00Var;
        this.o = databaseContent.z();
        daz dazVar = eaz.V0;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(e3o.t);
        linkedHashSet.add(evg.u);
        linkedHashSet.add(w2l.t);
        linkedHashSet.add(fb20.r);
        linkedHashSet.add(s2l.u);
        dazVar.getClass();
        this.p = new caz("TrailPageApiModelToDatabaseContentWriter", linkedHashSet);
    }

    public final void Q(ec00 ec00Var, long j) {
        List parentTrails = ec00Var.getParentTrails();
        if (parentTrails == null) {
            parentTrails = y9a.b;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = parentTrails.iterator();
        byte b = 0;
        int i = 0;
        while (true) {
            xa8 xa8Var = null;
            if (!it.hasNext()) {
                dc8 dc8Var = this.o;
                bvt bvtVar = dc8Var.a;
                bvt bvtVar2 = dc8Var.a;
                byte b2 = 1;
                khg.x0(bvtVar, false, true, new n9(j, (byte) 24));
                if (!arrayList.isEmpty()) {
                    khg.x0(bvtVar2, false, true, new rb8(dc8Var, arrayList, b));
                }
                List childTrails = ec00Var.getChildTrails();
                if (childTrails == null) {
                    childTrails = y9a.b;
                }
                ArrayList arrayList2 = new ArrayList();
                int i2 = 0;
                for (Object obj : childTrails) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        iz4.p();
                        throw null;
                    }
                    ec00.d dVar = (ec00.d) obj;
                    long id = dVar.getId();
                    String slug = dVar.getSlug();
                    ua8 ua8Var = slug == null ? null : new ua8(i2, j, id, dVar.getVerifiedMapId(), slug);
                    if (ua8Var != null) {
                        arrayList2.add(ua8Var);
                    }
                    i2 = i3;
                }
                khg.x0(bvtVar2, false, true, new n9(j, (byte) 25));
                if (arrayList2.isEmpty()) {
                    return;
                }
                khg.x0(bvtVar2, false, true, new rb8(dc8Var, arrayList2, b2));
                return;
            }
            Object next = it.next();
            int i4 = i + 1;
            if (i < 0) {
                iz4.p();
                throw null;
            }
            ec00.n nVar = (ec00.n) next;
            long id2 = nVar.getId();
            String slug2 = nVar.getSlug();
            if (slug2 != null) {
                String name = nVar.getName();
                if (name == null) {
                    name = "";
                }
                xa8Var = new xa8(name, j, id2, slug2, i);
            }
            if (xa8Var != null) {
                arrayList.add(xa8Var);
            }
            i = i4;
        }
    }

    public final void R(ec00 ec00Var, i8h i8hVar, long j, long j2, long j3) {
        Long lValueOf;
        Object fctVar;
        k8h k8hVar;
        long jLongValue;
        k8h k8hVar2;
        k8h k8hVar3;
        ma8 ma8Var;
        ec00.b area = ec00Var.getArea();
        if (area != null) {
            ec00.b.a location = area.getLocation();
            Double latitude = location != null ? location.getLatitude() : null;
            ec00.b.a location2 = area.getLocation();
            Double longitude = location2 != null ? location2.getLongitude() : null;
            vie vieVar = (latitude == null || longitude == null) ? null : new vie(latitude.doubleValue(), longitude.doubleValue(), (n3l) null);
            ec00.k location3 = ec00Var.getLocation();
            Double latitude2 = location3 != null ? location3.getLatitude() : null;
            ec00.k location4 = ec00Var.getLocation();
            Double longitude2 = location4 != null ? location4.getLongitude() : null;
            vie vieVar2 = (latitude2 == null || longitude2 == null) ? null : new vie(latitude2.doubleValue(), longitude2.doubleValue(), (n3l) null);
            byte b = 1;
            dc8 dc8Var = this.o;
            Long lValueOf2 = (i8hVar == null || (k8hVar3 = i8hVar.c) == null || (ma8Var = (ma8) CollectionsKt.firstOrNull(dc8Var.G(k8hVar3.b.a))) == null) ? null : Long.valueOf(ma8Var.a);
            Long lValueOf3 = i8hVar != null ? Long.valueOf(i8hVar.i.a) : null;
            if (vieVar == null) {
                vieVar = vieVar2;
            }
            if (vieVar != null) {
                double d = vieVar.b;
                double d2 = vieVar.c;
                if (Intrinsics.f(lValueOf3, lValueOf2)) {
                    lValueOf2 = null;
                }
                lValueOf = Long.valueOf(((Number) dc8Var.N(new ma8(c5q.G(lValueOf2), d, d2)).get(0)).longValue());
            } else {
                lValueOf = null;
            }
            try {
                ect ectVar = gct.c;
                if (lValueOf != null) {
                    long jLongValue2 = lValueOf.longValue();
                    if (jLongValue2 == j) {
                        jLongValue = j2;
                    } else {
                        long[] jArr = {jLongValue2};
                        dc8Var.getClass();
                        StringBuilder sbN = coi.n("SELECT * FROM table_address WHERE coordinateId IN (");
                        p45.l(jArr.length, sbN);
                        sbN.append(")");
                        la8 la8Var = (la8) CollectionsKt.firstOrNull((List) khg.x0(dc8Var.a, true, false, new sb8(sbN.toString(), jArr, b)));
                        if (la8Var != null) {
                            jLongValue = la8Var.a;
                        } else {
                            long jG = c5q.G((i8hVar == null || (k8hVar2 = i8hVar.c) == null) ? null : Long.valueOf(k8hVar2.c.a));
                            String city = area.getCity();
                            jLongValue = ((Number) dc8Var.M(new la8(jG, jLongValue2, city != null ? StringsKt.p0(10, city) : null, area.getCity(), area.getCom.appsflyer.AdRevenueScheme.COUNTRY java.lang.String(), area.getCountryName(), area.getState(), area.getStateName(), null, null, null)).get(0)).longValue();
                        }
                    }
                    fctVar = Long.valueOf(jLongValue);
                } else {
                    fctVar = null;
                }
            } catch (Throwable th) {
                ect ectVar2 = gct.c;
                fctVar = new fct(th);
            }
            if (fctVar instanceof fct) {
                fctVar = null;
            }
            Long l = (Long) fctVar;
            if (lValueOf != null) {
                long jLongValue3 = lValueOf.longValue();
                long jG2 = c5q.G((i8hVar == null || (k8hVar = i8hVar.c) == null) ? null : Long.valueOf(k8hVar.a.a));
                long id = area.getId();
                String str = area.getIo.ktor.http.LinkHeader.Parameters.Type java.lang.String();
                String name = area.getName();
                String mapUrl = area.getMapUrl();
                String popularity = area.getPopularity();
                Double dF = popularity != null ? b.f(popularity) : null;
                Integer trailsCount = area.getTrailsCount();
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:131:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e2  */
    public final void S(ec00 ec00Var, long j) throws Throwable {
        ec00.x range;
        Double max;
        ec00.x range2;
        Double min;
        Integer totalActivities;
        ec00.x range3;
        Double max2;
        ec00.x range4;
        Double min2;
        Integer totalActivities2;
        Object fctVar;
        Object fctVar2;
        ec00.v visitations = ec00Var.getVisitations();
        if (visitations == null) {
            return;
        }
        ec00.e daily = visitations.getDaily();
        ec00.m monthly = visitations.getMonthly();
        List<ec00.f> days = daily != null ? daily.getDays() : null;
        if (days == null) {
            days = y9a.b;
        }
        ArrayList arrayList = new ArrayList();
        for (ec00.f fVar : days) {
            String token = fVar.getToken();
            if (token == null) {
                lr6.h(c5q.D("Visitations.Daily.Day", "token"));
                return;
            }
            String lowerCase = token.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            switch (lowerCase) {
                case "fri":
                    ect ectVar = gct.c;
                    fctVar2 = Integer.valueOf(DayOfWeek.FRIDAY.getValue());
                    break;
                case "mon":
                    ect ectVar2 = gct.c;
                    fctVar2 = Integer.valueOf(DayOfWeek.MONDAY.getValue());
                    break;
                case "sat":
                    ect ectVar3 = gct.c;
                    fctVar2 = Integer.valueOf(DayOfWeek.SATURDAY.getValue());
                    break;
                case "sun":
                    ect ectVar4 = gct.c;
                    fctVar2 = Integer.valueOf(DayOfWeek.SUNDAY.getValue());
                    break;
                case "thu":
                    ect ectVar5 = gct.c;
                    fctVar2 = Integer.valueOf(DayOfWeek.THURSDAY.getValue());
                    break;
                case "tue":
                    ect ectVar6 = gct.c;
                    fctVar2 = Integer.valueOf(DayOfWeek.TUESDAY.getValue());
                    break;
                case "wed":
                    ect ectVar7 = gct.c;
                    fctVar2 = Integer.valueOf(DayOfWeek.WEDNESDAY.getValue());
                    break;
                default:
                    ect ectVar8 = gct.c;
                    fctVar2 = new fct(new IllegalArgumentException("Visitations.Daily.Day - invalid token: ".concat(token)));
                    break;
            }
            Throwable thB = gct.b(fctVar2);
            if (thB != null) {
                throw thB;
            }
            int iIntValue = ((Number) fctVar2).intValue();
            List hours = fVar.getHours();
            if (hours == null) {
                hours = y9a.b;
            }
            List<ec00.w> list = hours;
            ArrayList arrayList2 = new ArrayList(jz4.q(10, list));
            for (ec00.w wVar : list) {
                String token2 = wVar.getToken();
                if (token2 == null) {
                    lr6.h(c5q.D("Visitations.Daily.Hour", "token"));
                    return;
                }
                int i = Integer.parseInt(token2);
                Double value = wVar.getValue();
                double dDoubleValue = value != null ? value.doubleValue() : 0.0d;
                Integer busynessLabelIndex = wVar.getBusynessLabelIndex();
                arrayList2.add(new eb8(j, iIntValue, i, dDoubleValue, busynessLabelIndex != null ? busynessLabelIndex.intValue() : 0));
            }
            oz4.w(arrayList, arrayList2);
        }
        List months = monthly != null ? monthly.getMonths() : null;
        if (months == null) {
            months = y9a.b;
        }
        List<ec00.w> list2 = months;
        double dDoubleValue2 = 0.0d;
        ArrayList arrayList3 = new ArrayList(jz4.q(10, list2));
        for (ec00.w wVar2 : list2) {
            String token3 = wVar2.getToken();
            if (token3 == null) {
                lr6.h(c5q.D("Visitations.Monthly.Month", "token"));
                return;
            }
            String lowerCase2 = token3.toLowerCase(Locale.ROOT);
            lowerCase2.getClass();
            switch (lowerCase2) {
                case "apr":
                    ect ectVar9 = gct.c;
                    fctVar = Integer.valueOf(Month.APRIL.getValue());
                    break;
                case "aug":
                    ect ectVar10 = gct.c;
                    fctVar = Integer.valueOf(Month.AUGUST.getValue());
                    break;
                case "dec":
                    ect ectVar11 = gct.c;
                    fctVar = Integer.valueOf(Month.DECEMBER.getValue());
                    break;
                case "feb":
                    ect ectVar12 = gct.c;
                    fctVar = Integer.valueOf(Month.FEBRUARY.getValue());
                    break;
                case "jan":
                    ect ectVar13 = gct.c;
                    fctVar = Integer.valueOf(Month.JANUARY.getValue());
                    break;
                case "jul":
                    ect ectVar14 = gct.c;
                    fctVar = Integer.valueOf(Month.JULY.getValue());
                    break;
                case "jun":
                    ect ectVar15 = gct.c;
                    fctVar = Integer.valueOf(Month.JUNE.getValue());
                    break;
                case "mar":
                    ect ectVar16 = gct.c;
                    fctVar = Integer.valueOf(Month.MARCH.getValue());
                    break;
                case "may":
                    ect ectVar17 = gct.c;
                    fctVar = Integer.valueOf(Month.MAY.getValue());
                    break;
                case "nov":
                    ect ectVar18 = gct.c;
                    fctVar = Integer.valueOf(Month.NOVEMBER.getValue());
                    break;
                case "oct":
                    ect ectVar19 = gct.c;
                    fctVar = Integer.valueOf(Month.OCTOBER.getValue());
                    break;
                case "sep":
                    ect ectVar20 = gct.c;
                    fctVar = Integer.valueOf(Month.SEPTEMBER.getValue());
                    break;
                default:
                    ect ectVar21 = gct.c;
                    fctVar = new fct(new IllegalArgumentException("Visitations.Monthly.Month - invalid token: ".concat(token3)));
                    break;
            }
            Throwable thB2 = gct.b(fctVar);
            if (thB2 != null) {
                throw thB2;
            }
            int iIntValue2 = ((Number) fctVar).intValue();
            Double value2 = wVar2.getValue();
            double dDoubleValue3 = value2 != null ? value2.doubleValue() : 0.0d;
            Integer busynessLabelIndex2 = wVar2.getBusynessLabelIndex();
            arrayList3.add(new fb8(j, iIntValue2, dDoubleValue3, busynessLabelIndex2 != null ? busynessLabelIndex2.intValue() : 0));
        }
        List busynessLabels = visitations.getBusynessLabels();
        if (busynessLabels == null) {
            busynessLabels = y9a.b;
        }
        String strB0 = CollectionsKt.b0(busynessLabels, "\u0001", null, null, null, 62);
        int iIntValue3 = (daily == null || (totalActivities2 = daily.getTotalActivities()) == null) ? 0 : totalActivities2.intValue();
        double dDoubleValue4 = (daily == null || (range4 = daily.getRange()) == null || (min2 = range4.getMin()) == null) ? 0.0d : min2.doubleValue();
        double dDoubleValue5 = 1.0d;
        double dDoubleValue6 = (daily == null || (range3 = daily.getRange()) == null || (max2 = range3.getMax()) == null) ? 1.0d : max2.doubleValue();
        int iIntValue4 = (monthly == null || (totalActivities = monthly.getTotalActivities()) == null) ? 0 : totalActivities.intValue();
        if (monthly != null && (range2 = monthly.getRange()) != null && (min = range2.getMin()) != null) {
            dDoubleValue2 = min.doubleValue();
        }
        double d = dDoubleValue2;
        if (monthly != null && (range = monthly.getRange()) != null && (max = range.getMax()) != null) {
            dDoubleValue5 = max.doubleValue();
        }
        double d2 = dDoubleValue5;
        String footer = visitations.getFooter();
        if (footer == null) {
            footer = "";
        }
        cb8 cb8Var = new cb8(j, iIntValue3, dDoubleValue4, dDoubleValue6, iIntValue4, d, d2, footer);
        db8 db8Var = new db8(0L, strB0);
        dc8 dc8Var = this.o;
        dc8Var.getClass();
        khg.x0(dc8Var.a, false, true, new gk(dc8Var, cb8Var, db8Var, arrayList, arrayList3, (byte) 4));
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0067 A[Catch: Exception -> 0x0064, TryCatch #0 {Exception -> 0x0064, blocks: (B:15:0x003d, B:17:0x004a, B:19:0x0050, B:22:0x005b, B:27:0x0067, B:29:0x0072, B:31:0x0078, B:32:0x00a9), top: B:40:0x003d }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0072 A[Catch: Exception -> 0x0064, TryCatch #0 {Exception -> 0x0064, blocks: (B:15:0x003d, B:17:0x004a, B:19:0x0050, B:22:0x005b, B:27:0x0067, B:29:0x0072, B:31:0x0078, B:32:0x00a9), top: B:40:0x003d }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0077  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    @Override // defpackage.ki00
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public final Object a(jc00 jc00Var, Continuation continuation) throws Exception {
        gc00 gc00Var;
        ec00.h defaultMap;
        Long id;
        if (continuation instanceof gc00) {
            gc00Var = (gc00) continuation;
            int i = gc00Var.j;
            if ((i & Level.ALL_INT) != 0) {
                gc00Var.j = i - Level.ALL_INT;
            } else {
                gc00Var = new gc00(this, (yk6) continuation);
            }
        } else {
            gc00Var = new gc00(this, (yk6) continuation);
        }
        Object obj = gc00Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = gc00Var.j;
        byte b = 1;
        Continuation continuation2 = null;
        if (i2 == 0) {
            hzg.W(obj);
            ofy ofyVar = this.l;
            caz cazVar = this.p;
            ofyVar.f(cazVar);
            try {
                laz lazVar = new laz(ofyVar, cazVar);
                ec00 ec00Var = jc00Var.a;
                if (ec00Var.getDefaultMap() != null) {
                    ec00.h defaultMap2 = ec00Var.getDefaultMap();
                    if (defaultMap2 != null) {
                        Long id2 = defaultMap2.getId();
                        long verifiedMapId = ec00Var.getVerifiedMapId();
                        if (id2 == null || id2.longValue() != verifiedMapId) {
                            kvw kvwVar = lazVar.d;
                            defaultMap = ec00Var.getDefaultMap();
                            if (defaultMap != null) {
                                id = defaultMap.getId();
                            } else {
                                id = null;
                            }
                            tfj.h(kvwVar, "TrailPageApiModelToDatabaseContentWriter", "Default Map Id (" + id + ") does not match Verified Map Id (" + ec00Var.getVerifiedMapId() + ") for Trail (" + ec00Var.getCanonicalId() + ")", null, null, null, 28);
                        }
                    } else {
                        kvw kvwVar2 = lazVar.d;
                        defaultMap = ec00Var.getDefaultMap();
                        if (defaultMap != null) {
                            id = defaultMap.getId();
                        } else {
                            id = null;
                        }
                        tfj.h(kvwVar2, "TrailPageApiModelToDatabaseContentWriter", "Default Map Id (" + id + ") does not match Verified Map Id (" + ec00Var.getVerifiedMapId() + ") for Trail (" + ec00Var.getCanonicalId() + ")", null, null, null, 28);
                    }
                }
                ofyVar.c(cazVar);
                hc00 hc00Var = new hc00(jc00Var, this, null);
                gc00Var.j = 1;
                DatabaseContent databaseContent = this.k;
                if (cvt.G(databaseContent, new ax7(b, databaseContent, continuation2, hc00Var), gc00Var) == vo6Var) {
                    return vo6Var;
                }
            } catch (Exception e) {
                ofyVar.e(cazVar);
                throw e;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        return Unit.a;
    }

    @Override // defpackage.ki00
    public final String getName() {
        return "TrailPageApiModelToDatabaseContentWriter";
    }
}
