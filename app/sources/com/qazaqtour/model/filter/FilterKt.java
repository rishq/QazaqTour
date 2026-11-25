package com.qazaqtour.model.filter;

import android.location.Location;
import com.google.gson.Gson;
import defpackage.act;
import defpackage.an;
import defpackage.dpb;
import defpackage.iz4;
import defpackage.k8j;
import defpackage.lcw;
import defpackage.n3l;
import defpackage.olv;
import defpackage.pf8;
import defpackage.plv;
import defpackage.qbw;
import defpackage.slv;
import defpackage.veb;
import defpackage.vie;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0011\u0010\n\u001a\u00020\t*\u00020\b¢\u0006\u0004\b\n\u0010\u000b\u001a\u0011\u0010\f\u001a\u00020\t*\u00020\b¢\u0006\u0004\b\f\u0010\u000b\u001a\u0011\u0010\r\u001a\u00020\t*\u00020\b¢\u0006\u0004\b\r\u0010\u000b\u001a\u0011\u0010\u000e\u001a\u00020\t*\u00020\b¢\u0006\u0004\b\u000e\u0010\u000b\u001a\u0011\u0010\u000f\u001a\u00020\t*\u00020\b¢\u0006\u0004\b\u000f\u0010\u000b\u001a\u0011\u0010\u0011\u001a\u00020\u0010*\u00020\b¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0011\u0010\u0013\u001a\u00020\u0010*\u00020\b¢\u0006\u0004\b\u0013\u0010\u0012\u001a\u0019\u0010\u0016\u001a\u00020\b*\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0011\u0010\u0018\u001a\u00020\t*\u00020\b¢\u0006\u0004\b\u0018\u0010\u000b\u001a\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0019*\u00020\b¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0011\u0010\u001c\u001a\u00020\u0019*\u00020\b¢\u0006\u0004\b\u001c\u0010\u001b\u001a\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u001d¢\u0006\u0004\b\u0006\u0010\u001e\u001a\u0011\u0010 \u001a\u00020\t*\u00020\u001f¢\u0006\u0004\b \u0010!\u001a\u0013\u0010\"\u001a\u00020\t*\u0004\u0018\u00010\b¢\u0006\u0004\b\"\u0010\u000b\u001a\u0019\u0010%\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010#*\u00020\b¢\u0006\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lcom/qazaqtour/model/filter/AroundPointFilter;", "Llcw;", "toSimpleLocation", "(Lcom/qazaqtour/model/filter/AroundPointFilter;)Llcw;", "Lcom/qazaqtour/model/filter/BoundingBoxFilter;", "Lqbw;", "toSimpleBounds", "(Lcom/qazaqtour/model/filter/BoundingBoxFilter;)Lqbw;", "Lcom/qazaqtour/model/filter/Filter;", "", "hasDistanceAway", "(Lcom/qazaqtour/model/filter/Filter;)Z", "isDistanceAwayApplied", "isParkActive", "hasLocation", "doesFilterContainAttributes", "", "appliedFilterCountByGroup", "(Lcom/qazaqtour/model/filter/Filter;)I", "appliedFilterCount", "Landroid/location/Location;", "location", "filterWithLocation", "(Lcom/qazaqtour/model/filter/Filter;Landroid/location/Location;)Lcom/qazaqtour/model/filter/Filter;", "isUsingCurrentLocation", "", "toFilterAttributeDescription", "(Lcom/qazaqtour/model/filter/Filter;)Ljava/lang/String;", "toJson", "Lcom/qazaqtour/model/filter/ExploreBounds;", "(Lcom/qazaqtour/model/filter/ExploreBounds;)Lqbw;", "Lcom/qazaqtour/model/filter/LocationFilter;", "hasNoBoundingBox", "(Lcom/qazaqtour/model/filter/LocationFilter;)Z", "isSystemListDependent", "", "Lvie;", "getNullableMapCenter", "(Lcom/qazaqtour/model/filter/Filter;)Ljava/util/List;", "base"}, k = 2, mv = {2, 4, 0}, xi = 48)
public final class FilterKt {

    /* JADX INFO: renamed from: com.qazaqtour.model.filter.FilterKt$appliedFilterCountByGroup$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lplv;", "", "", "<anonymous>", "(Lplv;)V"}, k = 3, mv = {2, 4, 0})
    @pf8(c = "com.qazaqtour.model.filter.FilterKt$appliedFilterCountByGroup$1", f = "Filter.kt", l = {227, 228, 229, 230, 231, 232, 233, 234, 235, 236, 237, 238}, m = "invokeSuspend", v = 2)
    public static final class AnonymousClass1 extends act implements Function2<plv, Continuation<? super Unit>, Object> {
        final /* synthetic */ Filter $filter;
        final /* synthetic */ Filter $freshFilter;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Filter filter, Filter filter2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$filter = filter;
            this.$freshFilter = filter2;
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$filter, this.$freshFilter, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(plv plvVar, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(plvVar, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code duplicated, block: B:24:0x0090  */
        /* JADX WARN: Code duplicated, block: B:27:0x00b1  */
        /* JADX WARN: Code duplicated, block: B:30:0x00d2  */
        /* JADX WARN: Code duplicated, block: B:33:0x00f3  */
        /* JADX WARN: Code duplicated, block: B:36:0x0114  */
        /* JADX WARN: Code duplicated, block: B:39:0x0135  */
        /* JADX WARN: Code duplicated, block: B:42:0x0157  */
        /* JADX WARN: Code duplicated, block: B:45:0x0178  */
        /* JADX WARN: Code duplicated, block: B:48:0x0199  */
        /* JADX WARN: Code duplicated, block: B:51:0x01ba  */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x01d8, code lost:
        
            if (r0.a(r5, r4) == r1) goto L53;
         */
        @Override // defpackage.x23
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                Method dump skipped, instruction units count: 508
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.qazaqtour.model.filter.FilterKt.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final int appliedFilterCount(Filter filter) {
        int i;
        filter.getClass();
        Filter filter2 = new Filter(null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, 33554431, null);
        List listJ = iz4.j(Boolean.valueOf(!Intrinsics.f(filter.getElevationGain(), filter2.getElevationGain())), Boolean.valueOf(!Intrinsics.f(filter.getLength(), filter2.getLength())), Boolean.valueOf(!Intrinsics.c(filter.getMinimumRating(), filter2.getMinimumRating())), Boolean.valueOf(!Intrinsics.f(filter.getDistanceAway(), filter2.getDistanceAway())), Boolean.valueOf(!Intrinsics.f(filter.getHighestPoint(), filter2.getHighestPoint())));
        int size = 0;
        if ((listJ instanceof Collection) && listJ.isEmpty()) {
            i = 0;
        } else {
            Iterator it = listJ.iterator();
            i = 0;
            while (it.hasNext()) {
                if (((Boolean) it.next()).booleanValue() && (i = i + 1) < 0) {
                    iz4.o();
                    throw null;
                }
            }
        }
        Iterator it2 = iz4.j(filter.getDifficulties(), filter.getActivityUids(), filter.getFeatureUids(), filter.getSuitabilityUids(), filter.getRouteTypes(), filter.getTrailTraffic(), filter.getTrailCompletion(), filter.getTrailSavedAndCompleted()).iterator();
        while (it2.hasNext()) {
            size += ((List) it2.next()).size();
        }
        return size + i;
    }

    public static final int appliedFilterCountByGroup(Filter filter) {
        filter.getClass();
        olv olvVarA = slv.a(new AnonymousClass1(filter, new Filter(null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, 33554431, null), null));
        int i = 0;
        while (olvVarA.hasNext()) {
            if (!((Boolean) olvVarA.next()).booleanValue() && (i = i + 1) < 0) {
                iz4.o();
                throw null;
            }
        }
        return i;
    }

    public static final boolean doesFilterContainAttributes(Filter filter) {
        filter.getClass();
        return appliedFilterCount(filter) != 0;
    }

    public static final Filter filterWithLocation(Filter filter, Location location) {
        AroundPointFilter aroundPoint;
        filter.getClass();
        location.getClass();
        double latitude = location.getLatitude();
        double longitude = location.getLongitude();
        LocationFilter location2 = filter.getLocation();
        AroundPointFilter aroundPointFilter = new AroundPointFilter(latitude, longitude, (location2 == null || (aroundPoint = location2.getAroundPoint()) == null) ? null : aroundPoint.getRadiusMeters(), true, location.getProvider());
        return Filter.copy$default(filter, null, null, false, new LocationFilter(aroundPointFilter, null, null, aroundPointFilter, null, false, 36, null), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, 18874359, null);
    }

    public static final List<vie> getNullableMapCenter(Filter filter) {
        BoundingBoxFilter boundingBox;
        veb exploreLocation;
        k8j k8jVar;
        List<vie> listC;
        filter.getClass();
        LocationFilter location = filter.getLocation();
        if (location != null && (exploreLocation = location.getExploreLocation()) != null && (k8jVar = exploreLocation.d) != null && (listC = a.c(new vie(k8jVar.getLat(), k8jVar.getLng(), (n3l) null))) != null) {
            return listC;
        }
        LocationFilter location2 = filter.getLocation();
        if (location2 == null || (boundingBox = location2.getBoundingBox()) == null) {
            return null;
        }
        return iz4.j(new vie(boundingBox.getNorthEastLatitude(), boundingBox.getNorthEastLongitude(), (n3l) null), new vie(boundingBox.getSouthWestLatitude(), boundingBox.getSouthWestLongitude(), (n3l) null));
    }

    public static final boolean hasDistanceAway(Filter filter) {
        filter.getClass();
        if (filter.getDistanceAway() == null) {
            return false;
        }
        Integer distanceAway = filter.getDistanceAway();
        return distanceAway == null || distanceAway.intValue() != 0;
    }

    public static final boolean hasLocation(Filter filter) {
        filter.getClass();
        return filter.getLocation() != null;
    }

    public static final boolean hasNoBoundingBox(LocationFilter locationFilter) {
        locationFilter.getClass();
        return (locationFilter.getBoundingBox() == null && locationFilter.getExploreBox() == null && locationFilter.getExploreLocation() != null) || locationFilter.getAroundPoint() != null;
    }

    public static final boolean isDistanceAwayApplied(Filter filter) {
        filter.getClass();
        return hasDistanceAway(filter) && filter.getDistanceAwayIsochrone() != null;
    }

    public static final boolean isParkActive(Filter filter) {
        veb exploreLocation;
        filter.getClass();
        LocationFilter location = filter.getLocation();
        return ((location == null || (exploreLocation = location.getExploreLocation()) == null) ? null : exploreLocation.a) != null && filter.getLocation().getExploreLocation().i == dpb.PARK;
    }

    public static final boolean isSystemListDependent(Filter filter) {
        List<Filter.TrailCompletionTypes> trailCompletion;
        if (filter == null || (trailCompletion = filter.getTrailCompletion()) == null) {
            return false;
        }
        return !trailCompletion.isEmpty();
    }

    public static final boolean isUsingCurrentLocation(Filter filter) {
        filter.getClass();
        LocationFilter location = filter.getLocation();
        if ((location != null ? location.getAroundPoint() : null) != null) {
            return false;
        }
        LocationFilter location2 = filter.getLocation();
        if ((location2 != null ? location2.getBoundingBox() : null) != null) {
            return false;
        }
        LocationFilter location3 = filter.getLocation();
        if ((location3 != null ? location3.getExploreLocation() : null) != null) {
            return false;
        }
        LocationFilter location4 = filter.getLocation();
        return (location4 != null ? location4.getExploreBox() : null) == null;
    }

    public static final String toFilterAttributeDescription(Filter filter) {
        filter.getClass();
        String str = (String) CollectionsKt.firstOrNull(filter.getSuitabilityUids());
        String str2 = (String) CollectionsKt.firstOrNull(filter.getFeatureUids());
        String str3 = (String) CollectionsKt.firstOrNull(filter.getActivityUids());
        if (str != null) {
            return Filter.SuitabilityType.Dogs.getId();
        }
        if (str2 != null) {
            return Filter.AttractionType.Waterfall.getId();
        }
        if (str3 != null) {
            return an.Hiking.getId();
        }
        return null;
    }

    public static final String toJson(Filter filter) {
        filter.getClass();
        String json = new Gson().toJson(filter);
        json.getClass();
        return json;
    }

    public static final qbw toSimpleBounds(ExploreBounds exploreBounds) {
        exploreBounds.getClass();
        if (exploreBounds.getLatitudeTopLeft() == null || exploreBounds.getLongitudeTopLeft() == null || exploreBounds.getLatitudeBottomRight() == null || exploreBounds.getLongitudeBottomRight() == null) {
            return null;
        }
        return new qbw(new lcw(exploreBounds.getLatitudeBottomRight().doubleValue(), exploreBounds.getLongitudeTopLeft().doubleValue()), new lcw(exploreBounds.getLatitudeTopLeft().doubleValue(), exploreBounds.getLongitudeBottomRight().doubleValue()));
    }

    public static final lcw toSimpleLocation(AroundPointFilter aroundPointFilter) {
        aroundPointFilter.getClass();
        return new lcw(aroundPointFilter.getLatitude(), aroundPointFilter.getLongitude());
    }

    public static final qbw toSimpleBounds(BoundingBoxFilter boundingBoxFilter) {
        boundingBoxFilter.getClass();
        return new qbw(new lcw(boundingBoxFilter.getSouthWestLatitude(), boundingBoxFilter.getSouthWestLongitude()), new lcw(boundingBoxFilter.getNorthEastLatitude(), boundingBoxFilter.getNorthEastLongitude()));
    }
}
