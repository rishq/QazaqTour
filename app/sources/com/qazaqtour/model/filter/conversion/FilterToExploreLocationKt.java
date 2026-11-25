package com.qazaqtour.model.filter.conversion;

import com.qazaqtour.model.filter.AroundPointFilter;
import com.qazaqtour.model.filter.BoundingBoxFilter;
import com.qazaqtour.model.filter.Filter;
import com.qazaqtour.model.filter.FilterKt;
import com.qazaqtour.model.filter.LocationFilter;
import defpackage.apb;
import defpackage.dpb;
import defpackage.ect;
import defpackage.fct;
import defpackage.fje;
import defpackage.gct;
import defpackage.hzg;
import defpackage.jqb;
import defpackage.jz4;
import defpackage.k530;
import defpackage.kqb;
import defpackage.lqb;
import defpackage.mqb;
import defpackage.nqb;
import defpackage.oqb;
import defpackage.pqb;
import defpackage.qqb;
import defpackage.qt8;
import defpackage.rje;
import defpackage.rqb;
import defpackage.sqb;
import defpackage.tqb;
import defpackage.veb;
import defpackage.vie;
import defpackage.y;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0005\u0010\u0004\u001a\u0013\u0010\n\u001a\u00020\u0007*\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u0019\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u000bH\u0002¢\u0006\u0004\b\u0003\u0010\f\u001a\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u000e*\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0013\u0010\u0013\u001a\u00020\u0012*\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0015*\u00020\rH\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0017\u0010\u0019\u001a\u0004\u0018\u00010\u0015*\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0013\u0010\u001d\u001a\u00020\u001c*\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001e\"\u0014\u0010 \u001a\u00020\u001f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/qazaqtour/model/filter/Filter;", "Lgct;", "Lsqb;", "toExploreSearchRequestLocation", "(Lcom/qazaqtour/model/filter/Filter;)Ljava/lang/Object;", "toExploreSearchDistanceAwayPolygon", "Lfje;", "Ltqb;", "toPolygon--pyMRBw", "(Ljava/util/List;)Ltqb;", "toPolygon", "Lcom/qazaqtour/model/filter/LocationFilter;", "(Lcom/qazaqtour/model/filter/LocationFilter;)Ljava/lang/Object;", "Lveb;", "Loqb;", "toExploreSearchRequestPlace", "(Lveb;)Loqb;", "Lcom/qazaqtour/model/filter/BoundingBoxFilter;", "Lkqb;", "toBoundingBox", "(Lcom/qazaqtour/model/filter/BoundingBoxFilter;)Lkqb;", "Lnqb;", "toExploreSearchRequestPlaceType", "(Lveb;)Lnqb;", "Lapb;", "toFilterPlaceType", "(Lapb;)Lnqb;", "Lcom/qazaqtour/model/filter/AroundPointFilter;", "Llqb;", "toLocationCenterFilter", "(Lcom/qazaqtour/model/filter/AroundPointFilter;)Llqb;", "", "Tag", "Ljava/lang/String;", "base"}, k = 2, mv = {2, 4, 0}, xi = 48)
public final class FilterToExploreLocationKt {
    private static final String Tag = "FilterToExploreLocation";

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[dpb.values().length];
            try {
                iArr[dpb.PARK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[dpb.PLACE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[dpb.POI.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[dpb.TRAIL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[dpb.PAGE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[dpb.FILTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[dpb.GUIDE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[dpb.SPONSORED_LIST.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[dpb.EXPLORE_COLLECTION.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[dpb.NLS_QUERY.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[apb.values().length];
            try {
                iArr2[apb.CITY.ordinal()] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[apb.STATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[apb.COUNTRY.ordinal()] = 3;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[apb.AREA.ordinal()] = 4;
            } catch (NoSuchFieldError unused14) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    private static final kqb toBoundingBox(BoundingBoxFilter boundingBoxFilter) {
        pqb pqbVar;
        pqb pqbVar2 = null;
        if (boundingBoxFilter.getSouthEastLatitude() == null || boundingBoxFilter.getSouthEastLongitude() == null) {
            y.a(Tag, "Bottom right bounding box coordinates are null");
            pqbVar = null;
        } else {
            pqbVar = new pqb(boundingBoxFilter.getSouthEastLatitude().doubleValue(), boundingBoxFilter.getSouthEastLongitude().doubleValue());
        }
        if (boundingBoxFilter.getNorthWestLatitude() == null || boundingBoxFilter.getNorthWestLongitude() == null) {
            y.a(Tag, "Top left bounding box coordinates are null");
        } else {
            pqbVar2 = new pqb(boundingBoxFilter.getNorthWestLatitude().doubleValue(), boundingBoxFilter.getNorthWestLongitude().doubleValue());
        }
        pqb pqbVar3 = pqbVar2;
        return new kqb(new pqb(boundingBoxFilter.getNorthEastLatitude(), boundingBoxFilter.getNorthEastLongitude()), pqbVar3, new pqb(boundingBoxFilter.getSouthWestLatitude(), boundingBoxFilter.getSouthWestLongitude()), pqbVar, new qt8(boundingBoxFilter.m60getBearing6mh3BeE()), boundingBoxFilter.getShouldAnimateToBounds(), boundingBoxFilter.getShouldIncludeViewportContext());
    }

    private static final Object toExploreSearchDistanceAwayPolygon(Filter filter) {
        List list;
        BoundingBoxFilter boundingBox;
        try {
            ect ectVar = gct.c;
            rje distanceAwayIsochrone = filter.getDistanceAwayIsochrone();
            if (distanceAwayIsochrone == null || (list = distanceAwayIsochrone.b) == null) {
                return mqb.b;
            }
            List list2 = list;
            ArrayList arrayList = new ArrayList(jz4.q(10, list2));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(m61toPolygonpyMRBw(((fje) it.next()).f()));
            }
            LocationFilter location = filter.getLocation();
            kqb boundingBox2 = (location == null || (boundingBox = location.getBoundingBox()) == null) ? null : toBoundingBox(boundingBox);
            return boundingBox2 != null ? new rqb(arrayList, boundingBox2.b, boundingBox2.c, boundingBox2.d, boundingBox2.e, boundingBox2.f) : new qqb(arrayList);
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    private static final Object toExploreSearchRequestLocation(LocationFilter locationFilter) {
        try {
            ect ectVar = gct.c;
            veb exploreLocation = locationFilter.getExploreLocation();
            oqb exploreSearchRequestPlace = exploreLocation != null ? toExploreSearchRequestPlace(exploreLocation) : null;
            if (locationFilter.getBoundingBox() != null && exploreSearchRequestPlace != null) {
                return new jqb(exploreSearchRequestPlace, toBoundingBox(locationFilter.getBoundingBox()));
            }
            if (locationFilter.getBoundingBox() != null) {
                return toBoundingBox(locationFilter.getBoundingBox());
            }
            if (exploreSearchRequestPlace != null) {
                return exploreSearchRequestPlace;
            }
            return locationFilter.getCenterPoint() != null ? toLocationCenterFilter(locationFilter.getCenterPoint()) : mqb.b;
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    private static final oqb toExploreSearchRequestPlace(veb vebVar) {
        nqb exploreSearchRequestPlaceType = toExploreSearchRequestPlaceType(vebVar);
        Long l = vebVar.a;
        if (l == null || exploreSearchRequestPlaceType == null) {
            return null;
        }
        return new oqb(l.longValue(), exploreSearchRequestPlaceType);
    }

    private static final nqb toExploreSearchRequestPlaceType(veb vebVar) {
        dpb dpbVar = vebVar.i;
        switch (dpbVar == null ? -1 : WhenMappings.$EnumSwitchMapping$0[dpbVar.ordinal()]) {
            case -1:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                return null;
            case 0:
            default:
                k530.a();
                return null;
            case 1:
                return nqb.Area;
            case 2:
                return toFilterPlaceType(vebVar.j);
            case 3:
                return nqb.Poi;
        }
    }

    private static final nqb toFilterPlaceType(apb apbVar) {
        int i = apbVar == null ? -1 : WhenMappings.$EnumSwitchMapping$1[apbVar.ordinal()];
        if (i != -1) {
            if (i == 1) {
                return nqb.City;
            }
            if (i == 2) {
                return nqb.State;
            }
            if (i == 3) {
                return nqb.Country;
            }
            if (i != 4) {
                k530.a();
                return null;
            }
        }
        return null;
    }

    private static final lqb toLocationCenterFilter(AroundPointFilter aroundPointFilter) {
        return new lqb(new pqb(aroundPointFilter.getLatitude(), aroundPointFilter.getLongitude()));
    }

    /* JADX INFO: renamed from: toPolygon--pyMRBw, reason: not valid java name */
    private static final tqb m61toPolygonpyMRBw(List<? extends vie> list) {
        fje<vie> fjeVarD = fje.d(list);
        ArrayList arrayList = new ArrayList(jz4.q(10, fjeVarD));
        for (vie vieVar : fjeVarD) {
            arrayList.add(new pqb(vieVar.b, vieVar.c));
        }
        return new tqb(arrayList);
    }

    public static final Object toExploreSearchRequestLocation(Filter filter) {
        filter.getClass();
        try {
            ect ectVar = gct.c;
            if (FilterKt.isDistanceAwayApplied(filter)) {
                Object exploreSearchDistanceAwayPolygon = toExploreSearchDistanceAwayPolygon(filter);
                hzg.W(exploreSearchDistanceAwayPolygon);
                return (sqb) exploreSearchDistanceAwayPolygon;
            }
            LocationFilter location = filter.getLocation();
            if (location != null) {
                Object exploreSearchRequestLocation = toExploreSearchRequestLocation(location);
                hzg.W(exploreSearchRequestLocation);
                sqb sqbVar = (sqb) exploreSearchRequestLocation;
                if (sqbVar != null) {
                    return sqbVar;
                }
            }
            return mqb.b;
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }
}
