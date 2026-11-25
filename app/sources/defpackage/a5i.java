package defpackage;

import com.qazaqtour.invalid.localmunity.service.privacy.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a5i {
    public static final k40 a(k8j k8jVar) {
        return new k40(new j40(k8jVar.getCityId(), k8jVar.getCity(), k8jVar.getCountryName(), k8jVar.getCountry(), k8jVar.getRegion(), k8jVar.getRegionName(), k8jVar.getPostalCode(), k8jVar.getAddress1(), k8jVar.getAddress2()), new vie(k8jVar.getLat(), k8jVar.getLng(), (n3l) null));
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00dd  */
    public static final h50 b(zq20 zq20Var, int i) {
        g50 g50Var;
        a aVar;
        Object obj;
        a aVarFrom;
        Object next;
        zq20Var.getClass();
        k8j location = zq20Var.getLocation();
        if (location == null) {
            return null;
        }
        k40 k40VarA = a(location);
        long localId = zq20Var.getLocalId();
        long remoteId = zq20Var.getRemoteId();
        long mapLocalId = zq20Var.getMapLocalId();
        String name = zq20Var.getName();
        if (name == null) {
            name = String.valueOf(i + 1);
        }
        String str = name;
        str.getClass();
        String nameLocale = zq20Var.getNameLocale();
        String str2 = nameLocale != null ? nameLocale : null;
        String nameOriginal = zq20Var.getNameOriginal();
        String str3 = nameOriginal != null ? nameOriginal : null;
        String description = zq20Var.getDescription();
        String str4 = description != null ? description : null;
        String descriptionLocale = zq20Var.getDescriptionLocale();
        String str5 = descriptionLocale != null ? descriptionLocale : null;
        String descriptionOriginal = zq20Var.getDescriptionOriginal();
        String str6 = descriptionOriginal != null ? descriptionOriginal : null;
        int order = zq20Var.getOrder();
        Long waypointCategoryId = zq20Var.getWaypointCategoryId();
        if (waypointCategoryId != null) {
            long jLongValue = waypointCategoryId.longValue();
            g50.Companion.getClass();
            Iterator<E> it = g50.getEntries().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((g50) next).m423getCanonicalId8pZCcOg() != jLongValue);
            g50Var = (g50) next;
        } else {
            g50Var = null;
        }
        String contentPrivacy = zq20Var.getContentPrivacy();
        if (contentPrivacy != null) {
            Iterator<E> it2 = u7r.getEntries().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj = null;
                    break;
                }
                Object next2 = it2.next();
                if (Intrinsics.f(((u7r) next2).getApiValue(), contentPrivacy)) {
                    obj = next2;
                    break;
                }
            }
            u7r u7rVar = (u7r) obj;
            if (u7rVar != null) {
                aVarFrom = a.Companion.from(u7rVar);
            } else {
                Boolean boolO0 = StringsKt.o0(contentPrivacy);
                if (boolO0 != null) {
                    aVarFrom = a.Companion.from(boolO0.booleanValue());
                    if (aVarFrom == null) {
                        aVarFrom = a.d.INSTANCE;
                    }
                } else {
                    aVarFrom = a.d.INSTANCE;
                }
            }
            aVar = aVarFrom;
        } else {
            aVar = null;
        }
        return new h50(localId, remoteId, mapLocalId, str, str2, str3, str4, str5, str6, order, k40VarA, g50Var, aVar, zq20Var.isGlobal(), null, zq20Var.isMarkedForSync(), zq20Var.isMarkedForDeletion(), 16384);
    }

    public static final e40 c(x9i x9iVar) {
        return new e40(x9iVar.getDistanceTotal(), x9iVar.getLocalId(), x9iVar.getElevationGain(), x9iVar.getElevationLoss(), x9iVar.getElevationMin(), x9iVar.getElevationMax(), x9iVar.getElevationStart(), x9iVar.getElevationEnd());
    }

    public static final h40 d(b40 b40Var) {
        b40Var.getClass();
        long remoteId = b40Var.getRemoteId();
        long localId = b40Var.getLocalId();
        String dataUid = b40Var.getDataUid();
        String slug = b40Var.getSlug();
        if (slug == null) {
            slug = null;
        }
        Long lValueOf = Long.valueOf(b40Var.getTrailId());
        if (!(lValueOf.longValue() != 0)) {
            lValueOf = null;
        }
        return new h40(remoteId, localId, dataUid, slug, lValueOf != null ? new g40(lValueOf.longValue()) : null);
    }

    public static final d40 e(b40 b40Var) {
        wu9 wu9Var;
        Long duration;
        v40 v40Var;
        c50 c50Var;
        b50 b50Var;
        Long timeTotal;
        Long timeMoving;
        Double speedAverage;
        Double paceAverage;
        Long timeMoving2;
        Double elevationLoss;
        Double elevationGain;
        Long duration2;
        Double distanceTotal;
        Double calories;
        String color;
        b40Var.getClass();
        String description = b40Var.getDescription();
        String str = description != null ? description : null;
        String name = b40Var.getName();
        String str2 = "";
        c40 c40Var = new c40(b40Var.getProfilePhotoId(), str, name == null ? "" : name, b40Var.getPhotoCount());
        h40 h40VarD = d(b40Var);
        k8j location = b40Var.getLocation();
        k40 k40VarA = location != null ? a(location) : null;
        String createdAt = b40Var.getMetadata().getCreatedAt();
        if (createdAt == null) {
            createdAt = null;
        }
        String updatedAt = b40Var.getMetadata().getUpdatedAt();
        if (updatedAt == null) {
            updatedAt = null;
        }
        k40 k40Var = k40VarA;
        n40 n40Var = new n40(createdAt, updatedAt, b40Var.getMetadata().getTimezone());
        List<a8k> mapPhotos = b40Var.getMapPhotos();
        ArrayList arrayList = new ArrayList(jz4.q(10, mapPhotos));
        for (a8k a8kVar : mapPhotos) {
            long localId = a8kVar.getLocalId();
            long remoteId = a8kVar.getRemoteId();
            String str3 = str2;
            l40 l40Var = new l40(a8kVar.getMapLocalId());
            m40 m40Var = new m40(a8kVar.getRemoteId());
            k8j location2 = b40Var.getLocation();
            arrayList.add(new o40(localId, remoteId, l40Var, m40Var, location2 != null ? a(location2) : null));
            str2 = str3;
        }
        String str4 = str2;
        a privacyLevel = b40Var.getPrivacyLevel();
        List<xwt> routes = b40Var.getRoutes();
        ArrayList arrayList2 = new ArrayList(jz4.q(10, routes));
        for (xwt xwtVar : routes) {
            String description2 = xwtVar.getDescription();
            String str5 = description2 != null ? description2 : null;
            boolean zIsDescriptionAiGenerated = xwtVar.isDescriptionAiGenerated();
            boolean zIsLinkedToNextSegment = xwtVar.isLinkedToNextSegment();
            v9i lineDisplayProperty = xwtVar.getLineDisplayProperty();
            String str6 = (lineDisplayProperty == null || (color = lineDisplayProperty.getColor()) == null) ? null : color;
            List<bci> lineSegments = xwtVar.getLineSegments();
            lineSegments.getClass();
            List<bci> list = lineSegments;
            ArrayList arrayList3 = new ArrayList(jz4.q(10, list));
            for (bci bciVar : list) {
                x9i lineGeoStats = bciVar.getLineGeoStats();
                arrayList3.add(new i40(lineGeoStats != null ? c(lineGeoStats) : null, bciVar.getLocalId(), bciVar.getPolyline(), bciVar.getRemoteId(), bciVar.getSequenceNum(), bciVar.getIsFreeDrawSegment()));
            }
            x9i lineGeoStats2 = xwtVar.getLineGeoStats();
            e40 e40VarC = lineGeoStats2 != null ? c(lineGeoStats2) : null;
            long localId2 = xwtVar.getLocalId();
            String name2 = xwtVar.getName();
            arrayList2.add(new p40(str5, zIsDescriptionAiGenerated, zIsLinkedToNextSegment, str6, e40VarC, arrayList3, localId2, name2 != null ? name2 : null, xwtVar.getRemoteId(), xwtVar.getSequenceNum()));
        }
        cck mapSummaryStats = b40Var.getMapSummaryStats();
        q40 q40Var = (mapSummaryStats == null || (calories = mapSummaryStats.getCalories()) == null) ? null : new q40(calories.doubleValue());
        cck mapSummaryStats2 = b40Var.getMapSummaryStats();
        r40 r40Var = (mapSummaryStats2 == null || (distanceTotal = mapSummaryStats2.getDistanceTotal()) == null) ? null : new r40(distanceTotal.doubleValue());
        cck mapSummaryStats3 = b40Var.getMapSummaryStats();
        s40 s40Var = (mapSummaryStats3 == null || (duration2 = mapSummaryStats3.getDuration()) == null) ? null : new s40(duration2.longValue());
        cck mapSummaryStats4 = b40Var.getMapSummaryStats();
        t40 t40Var = (mapSummaryStats4 == null || (elevationGain = mapSummaryStats4.getElevationGain()) == null) ? null : new t40(elevationGain.doubleValue());
        cck mapSummaryStats5 = b40Var.getMapSummaryStats();
        u40 u40Var = (mapSummaryStats5 == null || (elevationLoss = mapSummaryStats5.getElevationLoss()) == null) ? null : new u40(elevationLoss.doubleValue());
        cck mapSummaryStats6 = b40Var.getMapSummaryStats();
        if (mapSummaryStats6 == null || (timeMoving2 = mapSummaryStats6.getTimeMoving()) == null) {
            cck mapSummaryStats7 = b40Var.getMapSummaryStats();
            if (mapSummaryStats7 == null || (duration = mapSummaryStats7.getDuration()) == null) {
                wu9Var = null;
            } else {
                vu9 vu9Var = wu9.c;
                wu9Var = new wu9(bb20.H0(duration.longValue(), cv9.MINUTES));
            }
        } else {
            vu9 vu9Var2 = wu9.c;
            wu9Var = new wu9(bb20.H0(timeMoving2.longValue(), cv9.SECONDS));
        }
        if (wu9Var != null) {
            long j = wu9Var.b;
            cv9 cv9Var = cv9.HOURS;
            long jQ = wu9.q(j, cv9Var);
            long jQ2 = wu9.q(wu9.m(j, bb20.H0(jQ, cv9Var)), cv9.MINUTES);
            Long lValueOf = Long.valueOf(jQ);
            if (jQ <= 0) {
                lValueOf = null;
            }
            String strValueOf = lValueOf != null ? String.valueOf(lValueOf.longValue()) : null;
            Long lValueOf2 = Long.valueOf(jQ2);
            if (jQ2 <= 0) {
                lValueOf2 = null;
            }
            v40Var = new v40(strValueOf, lValueOf2 != null ? String.valueOf(lValueOf2.longValue()) : null);
        } else {
            v40Var = null;
        }
        cck mapSummaryStats8 = b40Var.getMapSummaryStats();
        w40 w40Var = (mapSummaryStats8 == null || (paceAverage = mapSummaryStats8.getPaceAverage()) == null) ? null : new w40(paceAverage.doubleValue());
        cck mapSummaryStats9 = b40Var.getMapSummaryStats();
        x40 x40Var = (mapSummaryStats9 == null || (speedAverage = mapSummaryStats9.getSpeedAverage()) == null) ? null : new x40(speedAverage.doubleValue());
        cck mapSummaryStats10 = b40Var.getMapSummaryStats();
        y40 y40Var = (mapSummaryStats10 == null || (timeMoving = mapSummaryStats10.getTimeMoving()) == null) ? null : new y40(timeMoving.longValue());
        cck mapSummaryStats11 = b40Var.getMapSummaryStats();
        a50 a50Var = new a50(q40Var, r40Var, s40Var, t40Var, u40Var, v40Var, w40Var, x40Var, y40Var, (mapSummaryStats11 == null || (timeTotal = mapSummaryStats11.getTimeTotal()) == null) ? null : new z40(timeTotal.longValue()));
        wq10 user = b40Var.getUser();
        if (user != null) {
            long localId3 = user.getLocalId();
            long remoteId2 = user.getRemoteId();
            String firstName = user.getFirstName();
            String str7 = firstName == null ? str4 : firstName;
            String lastName = user.getLastName();
            String str8 = lastName == null ? str4 : lastName;
            String slug = user.getSlug();
            String str9 = slug == null ? str4 : slug;
            odr profilePhoto = user.getProfilePhoto();
            if (profilePhoto != null) {
                long localId4 = profilePhoto.getLocalId();
                long remoteId3 = profilePhoto.getRemoteId();
                String localPath = profilePhoto.getLocalPath();
                String str10 = localPath != null ? localPath : null;
                String str11 = profilePhoto.remotePath;
                b50Var = new b50(localId4, remoteId3, str10, str11 != null ? str11 : null);
            } else {
                b50Var = null;
            }
            c50Var = new c50(localId3, b50Var, remoteId2, str7, str8, str9);
        } else {
            c50Var = null;
        }
        return new d40(c40Var, h40VarD, k40Var, n40Var, arrayList, privacyLevel, arrayList2, a50Var, c50Var, f(b40Var));
    }

    public static final ArrayList f(b40 b40Var) {
        b40Var.getClass();
        List<zq20> waypoints = b40Var.getWaypoints();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : waypoints) {
            int i2 = i + 1;
            if (i < 0) {
                iz4.p();
                throw null;
            }
            h50 h50VarB = b((zq20) obj, i);
            if (h50VarB != null) {
                arrayList.add(h50VarB);
            }
            i = i2;
        }
        return arrayList;
    }
}
