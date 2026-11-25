package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class db {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r13v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v16, types: [y9a] */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v23, types: [y9a] */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v30, types: [y9a] */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v32, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v37, types: [y9a] */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r1v39, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v9, types: [y9a] */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.util.List] */
    public static final va a(bb.a aVar) {
        ?? arrayList;
        ?? arrayList2;
        ?? arrayList3;
        ?? arrayList4;
        ?? arrayList5;
        wa achievementType = aVar != null ? aVar.getAchievementType() : null;
        switch (achievementType == null ? -1 : cb.a[achievementType.ordinal()]) {
            case 1:
                String str = aVar.getIo.ktor.http.LinkHeader.Parameters.Title java.lang.String();
                String str2 = str == null ? "" : str;
                String backgroundColor = aVar.getBackgroundColor();
                String str3 = backgroundColor == null ? "" : backgroundColor;
                String imageUri = aVar.getImageUri();
                String strM580constructorimpl = odg.m580constructorimpl(imageUri != null ? imageUri : "");
                Double value = aVar.getValue();
                if (value == null) {
                    k530.f("value is a required field");
                    return null;
                }
                double dDoubleValue = value.doubleValue();
                List statsAtMaps = aVar.getStatsAtMaps();
                if (statsAtMaps != null) {
                    List list = statsAtMaps;
                    arrayList = new ArrayList(jz4.q(10, list));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(b((r7x) it.next()));
                    }
                } else {
                    arrayList = y9a.b;
                }
                ?? r13 = arrayList;
                Boolean inverseText = aVar.getInverseText();
                return new pa(str2, str3, strM580constructorimpl, inverseText != null ? inverseText.booleanValue() : false, dDoubleValue, r13);
            case 2:
                String str4 = aVar.getIo.ktor.http.LinkHeader.Parameters.Title java.lang.String();
                String str5 = str4 == null ? "" : str4;
                String backgroundColor2 = aVar.getBackgroundColor();
                String str6 = backgroundColor2 == null ? "" : backgroundColor2;
                String imageUri2 = aVar.getImageUri();
                String strM580constructorimpl2 = odg.m580constructorimpl(imageUri2 != null ? imageUri2 : "");
                Double value2 = aVar.getValue();
                if (value2 == null) {
                    k530.f("value is a required field");
                    return null;
                }
                int iDoubleValue = (int) value2.doubleValue();
                List statsAtMaps2 = aVar.getStatsAtMaps();
                if (statsAtMaps2 != null) {
                    List list2 = statsAtMaps2;
                    arrayList2 = new ArrayList(jz4.q(10, list2));
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(b((r7x) it2.next()));
                    }
                } else {
                    arrayList2 = y9a.b;
                }
                ?? r7 = arrayList2;
                Boolean inverseText2 = aVar.getInverseText();
                return new ra(r7, iDoubleValue, str5, str6, strM580constructorimpl2, inverseText2 != null ? inverseText2.booleanValue() : false);
            case 3:
                String str7 = aVar.getIo.ktor.http.LinkHeader.Parameters.Title java.lang.String();
                String str8 = str7 == null ? "" : str7;
                String backgroundColor3 = aVar.getBackgroundColor();
                String str9 = backgroundColor3 == null ? "" : backgroundColor3;
                String imageUri3 = aVar.getImageUri();
                String strM580constructorimpl3 = odg.m580constructorimpl(imageUri3 != null ? imageUri3 : "");
                Double value3 = aVar.getValue();
                if (value3 == null) {
                    k530.f("value is a required field");
                    return null;
                }
                vu9 vu9Var = wu9.c;
                long jF0 = bb20.F0(value3.doubleValue(), cv9.SECONDS);
                List statsAtMaps3 = aVar.getStatsAtMaps();
                if (statsAtMaps3 != null) {
                    List list3 = statsAtMaps3;
                    arrayList3 = new ArrayList(jz4.q(10, list3));
                    Iterator it3 = list3.iterator();
                    while (it3.hasNext()) {
                        arrayList3.add(b((r7x) it3.next()));
                    }
                } else {
                    arrayList3 = y9a.b;
                }
                ?? r14 = arrayList3;
                Boolean inverseText3 = aVar.getInverseText();
                return new ta(str8, str9, strM580constructorimpl3, inverseText3 != null ? inverseText3.booleanValue() : false, jF0, r14);
            case 4:
                String str10 = aVar.getIo.ktor.http.LinkHeader.Parameters.Title java.lang.String();
                String str11 = str10 == null ? "" : str10;
                String backgroundColor4 = aVar.getBackgroundColor();
                String str12 = backgroundColor4 == null ? "" : backgroundColor4;
                String imageUri4 = aVar.getImageUri();
                String strM580constructorimpl4 = odg.m580constructorimpl(imageUri4 != null ? imageUri4 : "");
                Double value4 = aVar.getValue();
                if (value4 == null) {
                    k530.f("value is a required field");
                    return null;
                }
                double dDoubleValue2 = value4.doubleValue();
                List statsAtMaps4 = aVar.getStatsAtMaps();
                if (statsAtMaps4 != null) {
                    List list4 = statsAtMaps4;
                    arrayList4 = new ArrayList(jz4.q(10, list4));
                    Iterator it4 = list4.iterator();
                    while (it4.hasNext()) {
                        arrayList4.add(b((r7x) it4.next()));
                    }
                } else {
                    arrayList4 = y9a.b;
                }
                ?? r15 = arrayList4;
                Boolean inverseText4 = aVar.getInverseText();
                return new qa(str11, str12, strM580constructorimpl4, inverseText4 != null ? inverseText4.booleanValue() : false, dDoubleValue2, r15);
            case 5:
                String str13 = aVar.getIo.ktor.http.LinkHeader.Parameters.Title java.lang.String();
                String str14 = str13 == null ? "" : str13;
                String backgroundColor5 = aVar.getBackgroundColor();
                String str15 = backgroundColor5 == null ? "" : backgroundColor5;
                String imageUri5 = aVar.getImageUri();
                String strM580constructorimpl5 = odg.m580constructorimpl(imageUri5 != null ? imageUri5 : "");
                Double value5 = aVar.getValue();
                if (value5 == null) {
                    k530.f("value is a required field");
                    return null;
                }
                double dDoubleValue3 = value5.doubleValue();
                List statsAtMaps5 = aVar.getStatsAtMaps();
                if (statsAtMaps5 != null) {
                    List list5 = statsAtMaps5;
                    arrayList5 = new ArrayList(jz4.q(10, list5));
                    Iterator it5 = list5.iterator();
                    while (it5.hasNext()) {
                        arrayList5.add(b((r7x) it5.next()));
                    }
                } else {
                    arrayList5 = y9a.b;
                }
                ?? r16 = arrayList5;
                Boolean inverseText5 = aVar.getInverseText();
                return new sa(str14, str15, strM580constructorimpl5, inverseText5 != null ? inverseText5.booleanValue() : false, dDoubleValue3, r16);
            case 6:
                String str16 = aVar.getIo.ktor.http.LinkHeader.Parameters.Title java.lang.String();
                String str17 = str16 == null ? "" : str16;
                String backgroundColor6 = aVar.getBackgroundColor();
                String str18 = backgroundColor6 == null ? "" : backgroundColor6;
                String imageUri6 = aVar.getImageUri();
                if (imageUri6 == null) {
                    imageUri6 = "";
                }
                String strM580constructorimpl6 = odg.m580constructorimpl(imageUri6);
                String valueString = aVar.getValueString();
                String str19 = valueString == null ? "" : valueString;
                y9a y9aVar = y9a.b;
                Boolean inverseText6 = aVar.getInverseText();
                return new ua(str17, str18, strM580constructorimpl6, inverseText6 != null ? inverseText6.booleanValue() : false, str19, y9aVar);
            default:
                k530.f("unsupported achievement type returned from response");
                return null;
        }
    }

    public static final n720 b(r7x r7xVar) {
        String createdAt;
        r7xVar.getClass();
        String str = r7xVar.getGgz.ACTIVITY java.lang.String();
        if (str == null) {
            str = "";
        }
        Boolean hasPhotos = r7xVar.getHasPhotos();
        if (hasPhotos == null) {
            k530.f("hasPhotos is a required field");
            return null;
        }
        boolean zBooleanValue = hasPhotos.booleanValue();
        Integer id = r7xVar.getId();
        if (id == null) {
            k530.f("id is a required field");
            return null;
        }
        int iIntValue = id.intValue();
        r7x.a metadata = r7xVar.getMetadata();
        if (metadata == null || (createdAt = metadata.getCreatedAt()) == null) {
            k530.f("date is a required field");
            return null;
        }
        String name = r7xVar.getName();
        if (name == null) {
            k530.f("name is a required field");
            return null;
        }
        r7x.b summaryStats = r7xVar.getSummaryStats();
        if (summaryStats == null) {
            k530.f("summaryStats is a required field");
            return null;
        }
        Integer calories = summaryStats.getCalories();
        int iIntValue2 = calories != null ? calories.intValue() : 0;
        Double distanceTotal = summaryStats.getDistanceTotal();
        double dDoubleValue = distanceTotal != null ? distanceTotal.doubleValue() : 0.0d;
        Integer duration = summaryStats.getDuration();
        int iIntValue3 = duration != null ? duration.intValue() : 0;
        Integer elevationGain = summaryStats.getElevationGain();
        double dIntValue = elevationGain != null ? elevationGain.intValue() : 0;
        Integer elevationLoss = summaryStats.getElevationLoss();
        String str2 = str;
        double dIntValue2 = elevationLoss != null ? elevationLoss.intValue() : 0;
        Double paceAverage = summaryStats.getPaceAverage();
        double dDoubleValue2 = paceAverage != null ? paceAverage.doubleValue() : 0.0d;
        Double speedAverage = summaryStats.getSpeedAverage();
        double dDoubleValue3 = speedAverage != null ? speedAverage.doubleValue() : 0.0d;
        Integer timeMoving = summaryStats.getTimeMoving();
        int iIntValue4 = timeMoving != null ? timeMoving.intValue() : 0;
        Integer timeTotal = summaryStats.getTimeTotal();
        int iIntValue5 = timeTotal != null ? timeTotal.intValue() : 0;
        String updatedAt = summaryStats.getUpdatedAt();
        return new n720(str2, zBooleanValue, iIntValue, createdAt, name, new m720(iIntValue2, dDoubleValue, iIntValue3, dIntValue, dIntValue2, dDoubleValue2, dDoubleValue3, iIntValue4, iIntValue5, updatedAt == null ? "" : updatedAt));
    }
}
