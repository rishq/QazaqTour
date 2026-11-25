package defpackage;

import kotlin.text.b;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class dlc {
    public static final t60 toTrailCore(noc nocVar, ofy ofyVar) {
        k60 k60Var;
        Double longitude;
        Double latitude;
        Long id;
        String str;
        Double dF;
        tfj tfjVarA;
        Double longitude2;
        Double latitude2;
        nocVar.getClass();
        ec00.b area = nocVar.getArea();
        if (area != null) {
            Integer trailsCount = area.getTrailsCount();
            j60 j60Var = new j60(0, 0, 0, trailsCount != null ? trailsCount.intValue() : 0);
            long id2 = area.getId();
            h70 h70Var = new h70(null, area.getCity(), area.getCom.appsflyer.AdRevenueScheme.COUNTRY java.lang.String(), area.getCountryName(), area.getState(), area.getStateName(), null, null, null);
            ec00.b.a location = area.getLocation();
            double dDoubleValue = (location == null || (latitude2 = location.getLatitude()) == null) ? 0.0d : latitude2.doubleValue();
            ec00.b.a location2 = area.getLocation();
            i70 i70Var = new i70(h70Var, new vie(dDoubleValue, (location2 == null || (longitude2 = location2.getLongitude()) == null) ? 0.0d : longitude2.doubleValue(), (n3l) null));
            String mapUrl = area.getMapUrl();
            String name = area.getName();
            if (name == null) {
                if (ofyVar != null && (tfjVarA = ofyVar.a()) != null) {
                    long id3 = area.getId();
                    String name2 = nocVar.getName();
                    long id4 = nocVar.getId();
                    StringBuilder sbS = rr4.s(id3, "Area Name null for ", " in ", name2);
                    sbS.append(" - id: ");
                    sbS.append(id4);
                    tfj.h(tfjVarA, "FeedTrailToTrailCore", sbS.toString(), null, null, null, 28);
                }
                str = "";
            } else {
                str = name;
            }
            String popularity = area.getPopularity();
            double dDoubleValue2 = (popularity == null || (dF = b.f(popularity)) == null) ? 0.0d : dF.doubleValue();
            String str2 = area.getIo.ktor.http.LinkHeader.Parameters.Type java.lang.String();
            String displayName = area.getDisplayName();
            k60Var = new k60(j60Var, id2, i70Var, mapUrl, str, dDoubleValue2, -1L, displayName != null ? displayName : null, "", str2);
        } else {
            k60Var = null;
        }
        y9a y9aVar = y9a.b;
        String name3 = nocVar.getName();
        name3.getClass();
        String nameWithoutTags = nocVar.getNameWithoutTags();
        String str3 = nameWithoutTags == null ? "" : nameWithoutTags;
        String slug = nocVar.getSlug();
        slug.getClass();
        s60 s60Var = new s60("", "", name3, str3, "", null, q60.b, slug);
        w60 w60Var = new w60("", "", "", "", "", false, "", false);
        v60 v60Var = new v60(hyg.c(hyg.a()), hyg.c(hyg.a()), null);
        long id5 = nocVar.getId();
        x60 x60Var = new x60(null, null);
        ec00.h defaultMap = nocVar.getDefaultMap();
        y60 y60Var = new y60(-1L, id5, x60Var, (defaultMap == null || (id = defaultMap.getId()) == null) ? 0L : id.longValue());
        ec00.k location3 = nocVar.getLocation();
        Long cityId = location3 != null ? location3.getCityId() : null;
        ec00.k location4 = nocVar.getLocation();
        String cityName = location4 != null ? location4.getCityName() : null;
        ec00.k location5 = nocVar.getLocation();
        String countryId = location5 != null ? location5.getCountryId() : null;
        ec00.k location6 = nocVar.getLocation();
        String countryName = location6 != null ? location6.getCountryName() : null;
        ec00.k location7 = nocVar.getLocation();
        String postalCode = location7 != null ? location7.getPostalCode() : null;
        ec00.k location8 = nocVar.getLocation();
        String region = location8 != null ? location8.getRegion() : null;
        ec00.k location9 = nocVar.getLocation();
        h70 h70Var2 = new h70(cityId, cityName, countryId, countryName, region, location9 != null ? location9.getRegionName() : null, postalCode, null, null);
        ec00.k location10 = nocVar.getLocation();
        double dDoubleValue3 = (location10 == null || (latitude = location10.getLatitude()) == null) ? 0.0d : latitude.doubleValue();
        ec00.k location11 = nocVar.getLocation();
        i70 i70Var2 = new i70(h70Var2, new vie(dDoubleValue3, (location11 == null || (longitude = location11.getLongitude()) == null) ? 0.0d : longitude.doubleValue(), (n3l) null));
        j70 j70Var = new j70(0, false, hyg.a(), "");
        l70 l70Var = new l70(0.0d, 0L, 0L, 0L, 0L, 0L);
        Integer reviewCount = nocVar.getTrailCounts().getReviewCount();
        int iIntValue = reviewCount != null ? reviewCount.intValue() : 0;
        Integer photoCount = nocVar.getTrailCounts().getPhotoCount();
        int iIntValue2 = photoCount != null ? photoCount.intValue() : 0;
        Integer trackCount = nocVar.getTrailCounts().getTrackCount();
        int iIntValue3 = trackCount != null ? trackCount.intValue() : 0;
        Integer completedCount = nocVar.getTrailCounts().getCompletedCount();
        z70 z70Var = new z70(iIntValue, iIntValue2, iIntValue3, completedCount != null ? completedCount.intValue() : 0);
        Integer seasonStart = nocVar.getDefaultActivityStats().getSeasonStart();
        int iIntValue4 = seasonStart != null ? seasonStart.intValue() : 0;
        Integer seasonEnd = nocVar.getDefaultActivityStats().getSeasonEnd();
        c80 c80Var = new c80(iIntValue4, seasonEnd != null ? seasonEnd.intValue() : 0);
        Integer difficulty = nocVar.getDefaultActivityStats().getDifficulty();
        h80 activityDifficulty = i600.toActivityDifficulty(Integer.valueOf(difficulty != null ? difficulty.intValue() : 0));
        vu9 vu9Var = wu9.c;
        Integer duration = nocVar.getDefaultActivityStats().getDuration();
        int iIntValue5 = duration != null ? duration.intValue() : 0;
        cv9 cv9Var = cv9.MINUTES;
        long jG0 = bb20.G0(iIntValue5, cv9Var);
        Double rating = nocVar.getDefaultActivityStats().getRating();
        double dDoubleValue4 = rating != null ? rating.doubleValue() : 0.0d;
        Integer visitorUsage = nocVar.getDefaultActivityStats().getVisitorUsage();
        i80 i80Var = new i80(c80Var, 0L, activityDifficulty, jG0, dDoubleValue4, visitorUsage != null ? visitorUsage.intValue() : 0);
        Double length = nocVar.getTrailGeoStats().getLength();
        double dDoubleValue5 = length != null ? length.doubleValue() : 0.0d;
        k80 k80Var = new k80(0.0d, 0.0d, 0.0d);
        Double durationMinutes = nocVar.getTrailGeoStats().getDurationMinutes();
        return new t60(y9aVar, k60Var, s60Var, w60Var, v60Var, y60Var, i70Var2, j70Var, l70Var, y9aVar, z70Var, new m80(i80Var, new l80(dDoubleValue5, k80Var, bb20.F0(durationMinutes != null ? durationMinutes.doubleValue() : 0.0d, cv9Var), null)), jaa.b);
    }

    public static /* synthetic */ t60 toTrailCore$default(noc nocVar, ofy ofyVar, int i, Object obj) {
        if ((i & 1) != 0) {
            ofyVar = null;
        }
        return toTrailCore(nocVar, ofyVar);
    }
}
