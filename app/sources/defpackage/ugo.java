package defpackage;

import android.text.format.DateFormat;
import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.R;
import java.time.DayOfWeek;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ugo {
    public static final njj d = new njj(0, 6);
    public final t7k a;
    public final wy20 b;
    public final nlo c;

    public ugo(t7k t7kVar, wy20 wy20Var, nlo nloVar) {
        wy20Var.getClass();
        nloVar.getClass();
        this.a = t7kVar;
        this.b = wy20Var;
        this.c = nloVar;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0401  */
    /* JADX WARN: Code duplicated, block: B:101:0x0404  */
    /* JADX WARN: Code duplicated, block: B:106:0x0441  */
    /* JADX WARN: Code duplicated, block: B:107:0x0446  */
    /* JADX WARN: Code duplicated, block: B:112:0x0455  */
    /* JADX WARN: Code duplicated, block: B:116:0x0101 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:129:0x0239 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x0074  */
    /* JADX WARN: Code duplicated, block: B:34:0x0079  */
    /* JADX WARN: Code duplicated, block: B:37:0x009f  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:51:0x0105  */
    /* JADX WARN: Code duplicated, block: B:52:0x0116  */
    /* JADX WARN: Code duplicated, block: B:53:0x0126  */
    /* JADX WARN: Code duplicated, block: B:54:0x0139  */
    /* JADX WARN: Code duplicated, block: B:55:0x014f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0165  */
    /* JADX WARN: Code duplicated, block: B:57:0x017b  */
    /* JADX WARN: Code duplicated, block: B:60:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:63:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:65:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:66:0x0202  */
    /* JADX WARN: Code duplicated, block: B:69:0x0222  */
    /* JADX WARN: Code duplicated, block: B:74:0x023d  */
    /* JADX WARN: Code duplicated, block: B:76:0x025d  */
    /* JADX WARN: Code duplicated, block: B:77:0x0279  */
    /* JADX WARN: Code duplicated, block: B:78:0x0298  */
    /* JADX WARN: Code duplicated, block: B:79:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:81:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:82:0x0307  */
    /* JADX WARN: Code duplicated, block: B:88:0x0376 A[LOOP:1: B:86:0x0370->B:88:0x0376, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:91:0x0397  */
    /* JADX WARN: Code duplicated, block: B:95:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:98:0x03cd  */
    public final Object a(fa00 fa00Var, ZonedDateTime zonedDateTime, yk6 yk6Var) {
        tgo tgoVar;
        ZonedDateTime zonedDateTime2;
        qy20 qy20Var;
        ZoneId zoneIdOfOffset;
        int i;
        int i2;
        int i3;
        int i4;
        ZonedDateTime zonedDateTimeNow;
        ArrayList arrayList;
        Iterator it;
        Integer numValueOf;
        Pair pair;
        long jNextLong;
        DayOfWeek dayOfWeek;
        DayOfWeek dayOfWeek2;
        String lowerCase;
        String lowerCase2;
        String strValueOf;
        char c;
        ovp ovpVar;
        Integer num;
        List list;
        ArrayList arrayListA;
        ArrayList arrayList2;
        Iterator it2;
        LinkedHashMap linkedHashMap;
        int iA;
        int iIntValue;
        Object obj;
        ArrayList arrayList3;
        nlo nloVar;
        DateTimeFormatter dateTimeFormatter;
        ArrayList arrayList4;
        Integer numValueOf2;
        DayOfWeek dayOfWeek3;
        String lowerCase3;
        int i5;
        String lowerCase4;
        ovp ovpVar2;
        ugo ugoVar = this;
        if (yk6Var instanceof tgo) {
            tgoVar = (tgo) yk6Var;
            int i6 = tgoVar.k;
            if ((i6 & Level.ALL_INT) != 0) {
                tgoVar.k = i6 - Level.ALL_INT;
            } else {
                tgoVar = new tgo(ugoVar, yk6Var);
            }
        } else {
            tgoVar = new tgo(ugoVar, yk6Var);
        }
        Object objB = tgoVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i7 = tgoVar.k;
        if (i7 == 0) {
            hzg.W(objB);
            if (fa00Var != null) {
                long j = fa00Var.a;
                tgoVar.h = zonedDateTime;
                tgoVar.k = 1;
                objB = ugoVar.b.b(j, null, tgoVar);
                if (objB == vo6Var) {
                    return vo6Var;
                }
                zonedDateTime2 = zonedDateTime;
            } else {
                zonedDateTime2 = zonedDateTime;
                qy20Var = null;
            }
            if (qy20Var == null) {
                zoneIdOfOffset = ZoneId.systemDefault();
            } else {
                zoneIdOfOffset = ZoneId.ofOffset("UTC", ZoneOffset.ofTotalSeconds((int) qy20Var.l));
            }
            i = R.string.trail_advanced_conditions_overlay_day_selector_friday;
            i2 = R.string.trail_advanced_conditions_overlay_day_selector_saturday;
            i3 = R.string.trail_advanced_conditions_week_calendar_sunday;
            i4 = R.string.trail_advanced_conditions_overlay_day_selector_sunday;
            if (qy20Var != null) {
                ArrayList<b58> arrayList5 = qy20Var.b;
                arrayList4 = new ArrayList(jz4.q(10, arrayList5));
                numValueOf2 = null;
                for (b58 b58Var : arrayList5) {
                    if (zonedDateTime2 != null) {
                        dayOfWeek3 = zonedDateTime2.getDayOfWeek();
                    } else {
                        dayOfWeek3 = null;
                    }
                    String strValueOf2 = String.valueOf(dayOfWeek3);
                    Locale locale = Locale.ROOT;
                    lowerCase3 = strValueOf2.toLowerCase(locale);
                    lowerCase3.getClass();
                    a58 a58Var = b58Var.a;
                    i5 = b58Var.c;
                    lowerCase4 = a58Var.toString().toLowerCase(locale);
                    lowerCase4.getClass();
                    if (lowerCase3.equals(lowerCase4)) {
                        numValueOf2 = Integer.valueOf(i5);
                    }
                    String strValueOf3 = String.valueOf(i5);
                    strValueOf3.getClass();
                    switch (sgo.a[b58Var.a.ordinal()]) {
                        case 1:
                            ovpVar2 = new ovp(new bpy(R.string.trail_advanced_conditions_overlay_day_selector_monday), new bpy(R.string.trail_advanced_conditions_week_calendar_monday));
                            break;
                        case 2:
                            ovpVar2 = new ovp(new bpy(R.string.trail_advanced_conditions_overlay_day_selector_tuesday), new bpy(R.string.trail_advanced_conditions_week_calendar_tuesday));
                            break;
                        case 3:
                            ovpVar2 = new ovp(new bpy(R.string.trail_advanced_conditions_overlay_day_selector_wednesday), new bpy(R.string.trail_advanced_conditions_week_calendar_wednesday));
                            break;
                        case 4:
                            ovpVar2 = new ovp(new bpy(R.string.trail_advanced_conditions_overlay_day_selector_thursday), new bpy(R.string.trail_advanced_conditions_week_calendar_thursday));
                            break;
                        case 5:
                            ovpVar2 = new ovp(new bpy(i), new bpy(R.string.trail_advanced_conditions_week_calendar_friday));
                            break;
                        case 6:
                            ovpVar2 = new ovp(new bpy(R.string.trail_advanced_conditions_overlay_day_selector_saturday), new bpy(R.string.trail_advanced_conditions_week_calendar_saturday));
                            break;
                        case 7:
                            ovpVar2 = new ovp(new bpy(R.string.trail_advanced_conditions_overlay_day_selector_sunday), new bpy(R.string.trail_advanced_conditions_week_calendar_sunday));
                            break;
                        default:
                            k530.a();
                            return null;
                    }
                    arrayList4.add(new pvp(strValueOf3, ly20.a(b58Var.b), ovpVar2, dpy.e(R.string.day_picker_high_and_low_temperature_format, dpy.f(String.valueOf(b58Var.e)), dpy.f(String.valueOf(b58Var.d)))));
                    i = R.string.trail_advanced_conditions_overlay_day_selector_friday;
                }
                pair = new Pair(numValueOf2, arrayList4);
            } else {
                zonedDateTimeNow = ZonedDateTime.now();
                njj njjVar = d;
                arrayList = new ArrayList(jz4.q(10, njjVar));
                it = njjVar.iterator();
                numValueOf = null;
                while (((ljj) it).c) {
                    jNextLong = ((yij) it).nextLong();
                    dayOfWeek = zonedDateTimeNow.plusDays(jNextLong).getDayOfWeek();
                    if (zonedDateTime2 != null) {
                        dayOfWeek2 = zonedDateTime2.getDayOfWeek();
                    } else {
                        dayOfWeek2 = null;
                    }
                    String strValueOf4 = String.valueOf(dayOfWeek2);
                    Locale locale2 = Locale.ROOT;
                    lowerCase = strValueOf4.toLowerCase(locale2);
                    lowerCase.getClass();
                    lowerCase2 = dayOfWeek.toString().toLowerCase(locale2);
                    lowerCase2.getClass();
                    if (lowerCase.equals(lowerCase2)) {
                        numValueOf = Integer.valueOf((int) jNextLong);
                    }
                    strValueOf = String.valueOf(jNextLong);
                    strValueOf.getClass();
                    switch (sgo.b[dayOfWeek.ordinal()]) {
                        case 1:
                            c = 4641;
                            ovpVar = new ovp(new bpy(R.string.trail_advanced_conditions_overlay_day_selector_monday), new bpy(R.string.trail_advanced_conditions_week_calendar_monday));
                            arrayList.add(new pvp(strValueOf, null, ovpVar, new apy("")));
                            i3 = R.string.trail_advanced_conditions_week_calendar_sunday;
                            i2 = R.string.trail_advanced_conditions_overlay_day_selector_saturday;
                            i4 = R.string.trail_advanced_conditions_overlay_day_selector_sunday;
                            break;
                        case 2:
                            c = 4641;
                            ovpVar = new ovp(new bpy(R.string.trail_advanced_conditions_overlay_day_selector_tuesday), new bpy(R.string.trail_advanced_conditions_week_calendar_tuesday));
                            arrayList.add(new pvp(strValueOf, null, ovpVar, new apy("")));
                            i3 = R.string.trail_advanced_conditions_week_calendar_sunday;
                            i2 = R.string.trail_advanced_conditions_overlay_day_selector_saturday;
                            i4 = R.string.trail_advanced_conditions_overlay_day_selector_sunday;
                            break;
                        case 3:
                            c = 4641;
                            ovpVar = new ovp(new bpy(R.string.trail_advanced_conditions_overlay_day_selector_wednesday), new bpy(R.string.trail_advanced_conditions_week_calendar_wednesday));
                            arrayList.add(new pvp(strValueOf, null, ovpVar, new apy("")));
                            i3 = R.string.trail_advanced_conditions_week_calendar_sunday;
                            i2 = R.string.trail_advanced_conditions_overlay_day_selector_saturday;
                            i4 = R.string.trail_advanced_conditions_overlay_day_selector_sunday;
                            break;
                        case 4:
                            c = 4641;
                            ovpVar = new ovp(new bpy(R.string.trail_advanced_conditions_overlay_day_selector_thursday), new bpy(R.string.trail_advanced_conditions_week_calendar_thursday));
                            arrayList.add(new pvp(strValueOf, null, ovpVar, new apy("")));
                            i3 = R.string.trail_advanced_conditions_week_calendar_sunday;
                            i2 = R.string.trail_advanced_conditions_overlay_day_selector_saturday;
                            i4 = R.string.trail_advanced_conditions_overlay_day_selector_sunday;
                            break;
                        case 5:
                            c = 4641;
                            ovpVar = new ovp(new bpy(R.string.trail_advanced_conditions_overlay_day_selector_friday), new bpy(R.string.trail_advanced_conditions_week_calendar_friday));
                            arrayList.add(new pvp(strValueOf, null, ovpVar, new apy("")));
                            i3 = R.string.trail_advanced_conditions_week_calendar_sunday;
                            i2 = R.string.trail_advanced_conditions_overlay_day_selector_saturday;
                            i4 = R.string.trail_advanced_conditions_overlay_day_selector_sunday;
                            break;
                        case 6:
                            c = 4641;
                            ovpVar = new ovp(new bpy(i2), new bpy(R.string.trail_advanced_conditions_week_calendar_saturday));
                            arrayList.add(new pvp(strValueOf, null, ovpVar, new apy("")));
                            i3 = R.string.trail_advanced_conditions_week_calendar_sunday;
                            i2 = R.string.trail_advanced_conditions_overlay_day_selector_saturday;
                            i4 = R.string.trail_advanced_conditions_overlay_day_selector_sunday;
                            break;
                        case 7:
                            ovpVar = new ovp(new bpy(i4), new bpy(i3));
                            c = 4641;
                            arrayList.add(new pvp(strValueOf, null, ovpVar, new apy("")));
                            i3 = R.string.trail_advanced_conditions_week_calendar_sunday;
                            i2 = R.string.trail_advanced_conditions_overlay_day_selector_saturday;
                            i4 = R.string.trail_advanced_conditions_overlay_day_selector_sunday;
                            break;
                        default:
                            k530.a();
                            return null;
                    }
                }
                pair = new Pair(numValueOf, arrayList);
            }
            num = (Integer) pair.b;
            list = (List) pair.c;
            zoneIdOfOffset.getClass();
            arrayListA = ugoVar.a.a(zoneIdOfOffset);
            List list2 = list;
            arrayList2 = new ArrayList(jz4.q(10, list2));
            it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(new nvp(((pvp) it2.next()).a));
            }
            iA = rjk.a(jz4.q(10, arrayList2));
            if (iA < 16) {
                iA = 16;
            }
            linkedHashMap = new LinkedHashMap(iA);
            for (Object obj2 : arrayList2) {
                Iterable<ZonedDateTime> iterable = (Iterable) arrayListA.get(Integer.parseInt(((nvp) obj2).a));
                arrayList3 = new ArrayList(jz4.q(10, iterable));
                for (ZonedDateTime zonedDateTime3 : iterable) {
                    vu9 vu9Var = wu9.c;
                    long jH0 = bb20.H0(zonedDateTime3.toEpochSecond(), cv9.SECONDS);
                    String strB = xty.b(jH0);
                    nloVar = ugoVar.c;
                    nloVar.getClass();
                    ZonedDateTime zonedDateTimeOfInstant = ZonedDateTime.ofInstant(Instant.ofEpochMilli(wu9.f(jH0)), zoneIdOfOffset);
                    zonedDateTimeOfInstant.getClass();
                    if (DateFormat.is24HourFormat(nloVar.a)) {
                        dateTimeFormatter = nlo.d;
                    } else {
                        dateTimeFormatter = nlo.e;
                    }
                    DateTimeFormatter dateTimeFormatterWithLocale = dateTimeFormatter.withLocale(Locale.getDefault());
                    dateTimeFormatterWithLocale.getClass();
                    String str = zonedDateTimeOfInstant.format(dateTimeFormatterWithLocale);
                    str.getClass();
                    String lowerCase5 = str.toLowerCase(Locale.ROOT);
                    arrayList3.add(new yjo(strB, yjx.g(lowerCase5, lowerCase5), jH0));
                    ugoVar = this;
                }
                linkedHashMap.put(obj2, isg.c0(arrayList3));
                ugoVar = this;
            }
            tfg tfgVarC0 = isg.c0(list);
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            if (iIntValue >= 0 || iIntValue >= list.size()) {
                obj = (pvp) CollectionsKt.U(list);
            } else {
                obj = list.get(iIntValue);
            }
            return new rgo(tfgVarC0, linkedHashMap, zoneIdOfOffset, (pvp) obj);
        }
        if (i7 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        zonedDateTime2 = tgoVar.h;
        hzg.W(objB);
        pyi pyiVar = (pyi) objB;
        if (pyiVar != null) {
            if (pyiVar instanceof oyi) {
                qy20Var = (qy20) ((oyi) pyiVar).a;
                if (qy20Var == null) {
                    zoneIdOfOffset = ZoneId.systemDefault();
                } else {
                    zoneIdOfOffset = ZoneId.ofOffset("UTC", ZoneOffset.ofTotalSeconds((int) qy20Var.l));
                }
                i = R.string.trail_advanced_conditions_overlay_day_selector_friday;
                i2 = R.string.trail_advanced_conditions_overlay_day_selector_saturday;
                i3 = R.string.trail_advanced_conditions_week_calendar_sunday;
                i4 = R.string.trail_advanced_conditions_overlay_day_selector_sunday;
                if (qy20Var != null) {
                    ArrayList<b58> arrayList6 = qy20Var.b;
                    arrayList4 = new ArrayList(jz4.q(10, arrayList6));
                    numValueOf2 = null;
                    while (r2.hasNext()) {
                        if (zonedDateTime2 != null) {
                            dayOfWeek3 = zonedDateTime2.getDayOfWeek();
                        } else {
                            dayOfWeek3 = null;
                        }
                        String strValueOf5 = String.valueOf(dayOfWeek3);
                        Locale locale3 = Locale.ROOT;
                        lowerCase3 = strValueOf5.toLowerCase(locale3);
                        lowerCase3.getClass();
                        a58 a58Var2 = b58Var.a;
                        i5 = b58Var.c;
                        lowerCase4 = a58Var2.toString().toLowerCase(locale3);
                        lowerCase4.getClass();
                        if (lowerCase3.equals(lowerCase4)) {
                            numValueOf2 = Integer.valueOf(i5);
                        }
                        String strValueOf6 = String.valueOf(i5);
                        strValueOf6.getClass();
                        switch (sgo.a[b58Var.a.ordinal()]) {
                            case 1:
                                ovpVar2 = new ovp(new bpy(R.string.trail_advanced_conditions_overlay_day_selector_monday), new bpy(R.string.trail_advanced_conditions_week_calendar_monday));
                                break;
                            case 2:
                                ovpVar2 = new ovp(new bpy(R.string.trail_advanced_conditions_overlay_day_selector_tuesday), new bpy(R.string.trail_advanced_conditions_week_calendar_tuesday));
                                break;
                            case 3:
                                ovpVar2 = new ovp(new bpy(R.string.trail_advanced_conditions_overlay_day_selector_wednesday), new bpy(R.string.trail_advanced_conditions_week_calendar_wednesday));
                                break;
                            case 4:
                                ovpVar2 = new ovp(new bpy(R.string.trail_advanced_conditions_overlay_day_selector_thursday), new bpy(R.string.trail_advanced_conditions_week_calendar_thursday));
                                break;
                            case 5:
                                ovpVar2 = new ovp(new bpy(i), new bpy(R.string.trail_advanced_conditions_week_calendar_friday));
                                break;
                            case 6:
                                ovpVar2 = new ovp(new bpy(R.string.trail_advanced_conditions_overlay_day_selector_saturday), new bpy(R.string.trail_advanced_conditions_week_calendar_saturday));
                                break;
                            case 7:
                                ovpVar2 = new ovp(new bpy(R.string.trail_advanced_conditions_overlay_day_selector_sunday), new bpy(R.string.trail_advanced_conditions_week_calendar_sunday));
                                break;
                            default:
                                k530.a();
                                return null;
                        }
                        arrayList4.add(new pvp(strValueOf6, ly20.a(b58Var.b), ovpVar2, dpy.e(R.string.day_picker_high_and_low_temperature_format, dpy.f(String.valueOf(b58Var.e)), dpy.f(String.valueOf(b58Var.d)))));
                        i = R.string.trail_advanced_conditions_overlay_day_selector_friday;
                    }
                    pair = new Pair(numValueOf2, arrayList4);
                } else {
                    zonedDateTimeNow = ZonedDateTime.now();
                    njj njjVar2 = d;
                    arrayList = new ArrayList(jz4.q(10, njjVar2));
                    it = njjVar2.iterator();
                    numValueOf = null;
                    while (((ljj) it).c) {
                        jNextLong = ((yij) it).nextLong();
                        dayOfWeek = zonedDateTimeNow.plusDays(jNextLong).getDayOfWeek();
                        if (zonedDateTime2 != null) {
                            dayOfWeek2 = zonedDateTime2.getDayOfWeek();
                        } else {
                            dayOfWeek2 = null;
                        }
                        String strValueOf7 = String.valueOf(dayOfWeek2);
                        Locale locale4 = Locale.ROOT;
                        lowerCase = strValueOf7.toLowerCase(locale4);
                        lowerCase.getClass();
                        lowerCase2 = dayOfWeek.toString().toLowerCase(locale4);
                        lowerCase2.getClass();
                        if (lowerCase.equals(lowerCase2)) {
                            numValueOf = Integer.valueOf((int) jNextLong);
                        }
                        strValueOf = String.valueOf(jNextLong);
                        strValueOf.getClass();
                        switch (sgo.b[dayOfWeek.ordinal()]) {
                            case 1:
                                c = 4641;
                                ovpVar = new ovp(new bpy(R.string.trail_advanced_conditions_overlay_day_selector_monday), new bpy(R.string.trail_advanced_conditions_week_calendar_monday));
                                arrayList.add(new pvp(strValueOf, null, ovpVar, new apy("")));
                                i3 = R.string.trail_advanced_conditions_week_calendar_sunday;
                                i2 = R.string.trail_advanced_conditions_overlay_day_selector_saturday;
                                i4 = R.string.trail_advanced_conditions_overlay_day_selector_sunday;
                                break;
                            case 2:
                                c = 4641;
                                ovpVar = new ovp(new bpy(R.string.trail_advanced_conditions_overlay_day_selector_tuesday), new bpy(R.string.trail_advanced_conditions_week_calendar_tuesday));
                                arrayList.add(new pvp(strValueOf, null, ovpVar, new apy("")));
                                i3 = R.string.trail_advanced_conditions_week_calendar_sunday;
                                i2 = R.string.trail_advanced_conditions_overlay_day_selector_saturday;
                                i4 = R.string.trail_advanced_conditions_overlay_day_selector_sunday;
                                break;
                            case 3:
                                c = 4641;
                                ovpVar = new ovp(new bpy(R.string.trail_advanced_conditions_overlay_day_selector_wednesday), new bpy(R.string.trail_advanced_conditions_week_calendar_wednesday));
                                arrayList.add(new pvp(strValueOf, null, ovpVar, new apy("")));
                                i3 = R.string.trail_advanced_conditions_week_calendar_sunday;
                                i2 = R.string.trail_advanced_conditions_overlay_day_selector_saturday;
                                i4 = R.string.trail_advanced_conditions_overlay_day_selector_sunday;
                                break;
                            case 4:
                                c = 4641;
                                ovpVar = new ovp(new bpy(R.string.trail_advanced_conditions_overlay_day_selector_thursday), new bpy(R.string.trail_advanced_conditions_week_calendar_thursday));
                                arrayList.add(new pvp(strValueOf, null, ovpVar, new apy("")));
                                i3 = R.string.trail_advanced_conditions_week_calendar_sunday;
                                i2 = R.string.trail_advanced_conditions_overlay_day_selector_saturday;
                                i4 = R.string.trail_advanced_conditions_overlay_day_selector_sunday;
                                break;
                            case 5:
                                c = 4641;
                                ovpVar = new ovp(new bpy(R.string.trail_advanced_conditions_overlay_day_selector_friday), new bpy(R.string.trail_advanced_conditions_week_calendar_friday));
                                arrayList.add(new pvp(strValueOf, null, ovpVar, new apy("")));
                                i3 = R.string.trail_advanced_conditions_week_calendar_sunday;
                                i2 = R.string.trail_advanced_conditions_overlay_day_selector_saturday;
                                i4 = R.string.trail_advanced_conditions_overlay_day_selector_sunday;
                                break;
                            case 6:
                                c = 4641;
                                ovpVar = new ovp(new bpy(i2), new bpy(R.string.trail_advanced_conditions_week_calendar_saturday));
                                arrayList.add(new pvp(strValueOf, null, ovpVar, new apy("")));
                                i3 = R.string.trail_advanced_conditions_week_calendar_sunday;
                                i2 = R.string.trail_advanced_conditions_overlay_day_selector_saturday;
                                i4 = R.string.trail_advanced_conditions_overlay_day_selector_sunday;
                                break;
                            case 7:
                                ovpVar = new ovp(new bpy(i4), new bpy(i3));
                                c = 4641;
                                arrayList.add(new pvp(strValueOf, null, ovpVar, new apy("")));
                                i3 = R.string.trail_advanced_conditions_week_calendar_sunday;
                                i2 = R.string.trail_advanced_conditions_overlay_day_selector_saturday;
                                i4 = R.string.trail_advanced_conditions_overlay_day_selector_sunday;
                                break;
                            default:
                                k530.a();
                                return null;
                        }
                    }
                    pair = new Pair(numValueOf, arrayList);
                }
                num = (Integer) pair.b;
                list = (List) pair.c;
                zoneIdOfOffset.getClass();
                arrayListA = ugoVar.a.a(zoneIdOfOffset);
                List list3 = list;
                arrayList2 = new ArrayList(jz4.q(10, list3));
                it2 = list3.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(new nvp(((pvp) it2.next()).a));
                }
                iA = rjk.a(jz4.q(10, arrayList2));
                if (iA < 16) {
                    iA = 16;
                }
                linkedHashMap = new LinkedHashMap(iA);
                while (r6.hasNext()) {
                    Iterable<ZonedDateTime> iterable2 = (Iterable) arrayListA.get(Integer.parseInt(((nvp) obj2).a));
                    arrayList3 = new ArrayList(jz4.q(10, iterable2));
                    while (r8.hasNext()) {
                        vu9 vu9Var2 = wu9.c;
                        long jH1 = bb20.H0(zonedDateTime3.toEpochSecond(), cv9.SECONDS);
                        String strB2 = xty.b(jH1);
                        nloVar = ugoVar.c;
                        nloVar.getClass();
                        ZonedDateTime zonedDateTimeOfInstant2 = ZonedDateTime.ofInstant(Instant.ofEpochMilli(wu9.f(jH1)), zoneIdOfOffset);
                        zonedDateTimeOfInstant2.getClass();
                        if (DateFormat.is24HourFormat(nloVar.a)) {
                            dateTimeFormatter = nlo.d;
                        } else {
                            dateTimeFormatter = nlo.e;
                        }
                        DateTimeFormatter dateTimeFormatterWithLocale2 = dateTimeFormatter.withLocale(Locale.getDefault());
                        dateTimeFormatterWithLocale2.getClass();
                        String str2 = zonedDateTimeOfInstant2.format(dateTimeFormatterWithLocale2);
                        str2.getClass();
                        String lowerCase6 = str2.toLowerCase(Locale.ROOT);
                        arrayList3.add(new yjo(strB2, yjx.g(lowerCase6, lowerCase6), jH1));
                        ugoVar = this;
                    }
                    linkedHashMap.put(obj2, isg.c0(arrayList3));
                    ugoVar = this;
                }
                tfg tfgVarC1 = isg.c0(list);
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                if (iIntValue >= 0) {
                    obj = (pvp) CollectionsKt.U(list);
                } else {
                    obj = (pvp) CollectionsKt.U(list);
                }
                return new rgo(tfgVarC1, linkedHashMap, zoneIdOfOffset, (pvp) obj);
            }
            if (pyiVar instanceof lyi) {
                bwm.v(((lyi) pyiVar).a, "Weather overview service failed: ");
                return null;
            }
        }
        k530.a();
        return null;
    }
}
