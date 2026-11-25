package com.alltrails.model.filter;

import com.google.gson.annotations.SerializedName;
import com.mapbox.maps.MapboxMap;
import defpackage.d6e;
import defpackage.fbu;
import defpackage.ggz;
import defpackage.iz4;
import defpackage.jg3;
import defpackage.ln1;
import defpackage.rje;
import defpackage.rr4;
import defpackage.u;
import defpackage.vc5;
import defpackage.wc5;
import defpackage.wra;
import defpackage.y9a;
import defpackage.zac;
import io.ktor.sse.ServerSentEventKt;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\bZ\b\u0086\b\u0018\u00002\u00020\u0001:\u0007yz{|}~\u007fBÏ\u0002\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0010\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0010\u0012\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0010\u0012\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0010\u0012\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0010\u0012\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0010\u0012\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0010\u0012\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00020\u0010\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!\u0012\b\b\u0002\u0010$\u001a\u00020#\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010&\u0012\b\b\u0002\u0010(\u001a\u00020\u0006\u0012\b\b\u0002\u0010)\u001a\u00020\u0006¢\u0006\u0004\b*\u0010+J\u0012\u0010,\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b,\u0010-J\u0012\u0010.\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b.\u0010/J\u0010\u00100\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b0\u00101J\u0012\u00102\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b2\u00103J\u0012\u00104\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b4\u00105J\u0012\u00106\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b6\u00105J\u0012\u00107\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b7\u00105J\u0012\u00108\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b8\u00109J\u0016\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010HÆ\u0003¢\u0006\u0004\b:\u0010;J\u0016\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00040\u0010HÆ\u0003¢\u0006\u0004\b<\u0010;J\u0016\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00040\u0010HÆ\u0003¢\u0006\u0004\b=\u0010;J\u0016\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00040\u0010HÆ\u0003¢\u0006\u0004\b>\u0010;J\u0016\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00160\u0010HÆ\u0003¢\u0006\u0004\b?\u0010;J\u0016\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00180\u0010HÆ\u0003¢\u0006\u0004\b@\u0010;J\u0016\u0010A\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0010HÆ\u0003¢\u0006\u0004\bA\u0010;J\u0016\u0010B\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0010HÆ\u0003¢\u0006\u0004\bB\u0010;J\u0016\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00020\u0010HÆ\u0003¢\u0006\u0004\bC\u0010;J\u0012\u0010D\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\bD\u0010EJ\u0012\u0010F\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\bF\u0010EJ\u0012\u0010G\u001a\u0004\u0018\u00010!HÆ\u0003¢\u0006\u0004\bG\u0010HJ\u0010\u0010I\u001a\u00020#HÆ\u0003¢\u0006\u0004\bI\u0010JJ\u0012\u0010K\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bK\u0010-J\u0012\u0010L\u001a\u0004\u0018\u00010&HÆ\u0003¢\u0006\u0004\bL\u0010MJ\u0010\u0010N\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\bN\u00101J\u0010\u0010O\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\bO\u00101JØ\u0002\u0010P\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u00102\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u00102\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u00102\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00102\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00102\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00102\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00102\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00020\u00102\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!2\b\b\u0002\u0010$\u001a\u00020#2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010'\u001a\u0004\u0018\u00010&2\b\b\u0002\u0010(\u001a\u00020\u00062\b\b\u0002\u0010)\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\bP\u0010QJ\u0010\u0010R\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\bR\u0010/J\u0010\u0010S\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\bS\u0010TJ\u001a\u0010V\u001a\u00020\u00062\b\u0010U\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\bV\u0010WR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010X\u001a\u0004\bY\u0010-R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010Z\u001a\u0004\b[\u0010/R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\\\u001a\u0004\b\u0007\u00101R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010]\u001a\u0004\b^\u00103R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010_\u001a\u0004\b`\u00105R\u0019\u0010\f\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\f\u0010_\u001a\u0004\ba\u00105R\u0019\u0010\r\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\r\u0010_\u001a\u0004\bb\u00105R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010c\u001a\u0004\bd\u00109R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0006¢\u0006\f\n\u0004\b\u0012\u0010e\u001a\u0004\bf\u0010;R \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010e\u001a\u0004\bg\u0010;R \u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010e\u001a\u0004\bh\u0010;R \u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010e\u001a\u0004\bi\u0010;R\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00108\u0006¢\u0006\f\n\u0004\b\u0017\u0010e\u001a\u0004\bj\u0010;R\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00108\u0006¢\u0006\f\n\u0004\b\u0019\u0010e\u001a\u0004\bk\u0010;R\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00108\u0006¢\u0006\f\n\u0004\b\u001b\u0010e\u001a\u0004\bl\u0010;R\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00108\u0006¢\u0006\f\n\u0004\b\u001d\u0010e\u001a\u0004\bm\u0010;R\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u001e\u0010e\u001a\u0004\bn\u0010;R\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010o\u001a\u0004\b\u001f\u0010ER\u0019\u0010 \u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b \u0010o\u001a\u0004\b \u0010ER\u0019\u0010\"\u001a\u0004\u0018\u00010!8\u0006¢\u0006\f\n\u0004\b\"\u0010p\u001a\u0004\bq\u0010HR\u0017\u0010$\u001a\u00020#8\u0006¢\u0006\f\n\u0004\b$\u0010r\u001a\u0004\bs\u0010JR\u0019\u0010%\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b%\u0010X\u001a\u0004\bt\u0010-R\u0019\u0010'\u001a\u0004\u0018\u00010&8\u0006¢\u0006\f\n\u0004\b'\u0010u\u001a\u0004\bv\u0010MR\u0017\u0010(\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b(\u0010\\\u001a\u0004\bw\u00101R\u0017\u0010)\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b)\u0010\\\u001a\u0004\bx\u00101¨\u0006\u0080\u0001"}, d2 = {"Lcom/alltrails/model/filter/Filter;", "", "", MapboxMap.QFE_LIMIT, "", "nlsQuery", "", "isNls", "Lcom/alltrails/model/filter/LocationFilter;", "location", "Lcom/alltrails/model/filter/RangeFilter;", "elevationGain", "highestPoint", "length", "", "minimumRating", "", "Lcom/alltrails/model/filter/Filter$Difficulty;", "difficulties", "activityUids", "featureUids", "suitabilityUids", "Lcom/alltrails/model/filter/Filter$RouteType;", "routeTypes", "Lcom/alltrails/model/filter/Filter$Traffic;", "trailTraffic", "Lcom/alltrails/model/filter/Filter$TrailCompletionTypes;", "trailCompletion", "Lcom/alltrails/model/filter/Filter$TrailSavedAndCompleted;", "trailSavedAndCompleted", "trailIds", "isClosed", "isPrivateProperty", "Lcom/alltrails/model/filter/PrecisionAndRadiusConfig;", "precisionAndRadiusConfig", "Lwc5;", "systemLists", "distanceAway", "Lrje;", "distanceAwayIsochrone", "expandSearch", "onlyPoisWithTrails", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;ZLcom/alltrails/model/filter/LocationFilter;Lcom/alltrails/model/filter/RangeFilter;Lcom/alltrails/model/filter/RangeFilter;Lcom/alltrails/model/filter/RangeFilter;Ljava/lang/Double;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/alltrails/model/filter/PrecisionAndRadiusConfig;Lwc5;Ljava/lang/Integer;Lrje;ZZ)V", "component1", "()Ljava/lang/Integer;", "component2", "()Ljava/lang/String;", "component3", "()Z", "component4", "()Lcom/alltrails/model/filter/LocationFilter;", "component5", "()Lcom/alltrails/model/filter/RangeFilter;", "component6", "component7", "component8", "()Ljava/lang/Double;", "component9", "()Ljava/util/List;", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "()Ljava/lang/Boolean;", "component19", "component20", "()Lcom/alltrails/model/filter/PrecisionAndRadiusConfig;", "component21", "()Lwc5;", "component22", "component23", "()Lrje;", "component24", "component25", "copy", "(Ljava/lang/Integer;Ljava/lang/String;ZLcom/alltrails/model/filter/LocationFilter;Lcom/alltrails/model/filter/RangeFilter;Lcom/alltrails/model/filter/RangeFilter;Lcom/alltrails/model/filter/RangeFilter;Ljava/lang/Double;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/alltrails/model/filter/PrecisionAndRadiusConfig;Lwc5;Ljava/lang/Integer;Lrje;ZZ)Lcom/alltrails/model/filter/Filter;", "toString", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "getLimit", "Ljava/lang/String;", "getNlsQuery", "Z", "Lcom/alltrails/model/filter/LocationFilter;", "getLocation", "Lcom/alltrails/model/filter/RangeFilter;", "getElevationGain", "getHighestPoint", "getLength", "Ljava/lang/Double;", "getMinimumRating", "Ljava/util/List;", "getDifficulties", "getActivityUids", "getFeatureUids", "getSuitabilityUids", "getRouteTypes", "getTrailTraffic", "getTrailCompletion", "getTrailSavedAndCompleted", "getTrailIds", "Ljava/lang/Boolean;", "Lcom/alltrails/model/filter/PrecisionAndRadiusConfig;", "getPrecisionAndRadiusConfig", "Lwc5;", "getSystemLists", "getDistanceAway", "Lrje;", "getDistanceAwayIsochrone", "getExpandSearch", "getOnlyPoisWithTrails", "Difficulty", "RouteType", "Traffic", "TrailCompletionTypes", "TrailSavedAndCompleted", "SuitabilityType", "AttractionType", "base"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class Filter {

    @SerializedName(ggz.ACTIVITY)
    private final List<String> activityUids;
    private final List<Difficulty> difficulties;
    private final Integer distanceAway;
    private final transient rje distanceAwayIsochrone;
    private final RangeFilter elevationGain;
    private final boolean expandSearch;

    @SerializedName(ggz.FEATURE)
    private final List<String> featureUids;
    private final RangeFilter highestPoint;
    private final Boolean isClosed;
    private final boolean isNls;
    private final Boolean isPrivateProperty;
    private final RangeFilter length;
    private final Integer limit;
    private final LocationFilter location;
    private final Double minimumRating;
    private final String nlsQuery;
    private final boolean onlyPoisWithTrails;
    private final PrecisionAndRadiusConfig precisionAndRadiusConfig;
    private final List<RouteType> routeTypes;

    @SerializedName("suitability")
    private final List<String> suitabilityUids;
    private final transient wc5 systemLists;
    private final List<TrailCompletionTypes> trailCompletion;
    private final List<Integer> trailIds;
    private final List<TrailSavedAndCompleted> trailSavedAndCompleted;
    private final List<Traffic> trailTraffic;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\b\u0002\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u0010"}, d2 = {"Lcom/alltrails/model/filter/Filter$Difficulty;", "", "difficultyValues", "", "", "<init>", "(Ljava/lang/String;ILjava/util/List;)V", "getDifficultyValues", "()Ljava/util/List;", "Easy", "Moderate", "Hard", "Strenuous", "toString", "", "id", "base"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public enum Difficulty {
        Easy(iz4.j(1, 2)),
        Moderate(iz4.j(3, 4)),
        Hard(iz4.j(5, 6)),
        Strenuous(iz4.j(7, 8, 9));

        private static final /* synthetic */ wra $ENTRIES = ln1.O(values());
        private final List<Integer> difficultyValues;

        Difficulty(List list) {
            this.difficultyValues = list;
        }

        public static wra getEntries() {
            return $ENTRIES;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence toString$lambda$0(String str, int i) {
            return str + ServerSentEventKt.COLON + i;
        }

        public final List<Integer> getDifficultyValues() {
            return this.difficultyValues;
        }

        public final String toString(String id) {
            id.getClass();
            return CollectionsKt.b0(this.difficultyValues, " OR ", "(", ")", new zac(id, (byte) 2), 24);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\r"}, d2 = {"Lcom/alltrails/model/filter/Filter$RouteType;", "", "routeType", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getRouteType", "()Ljava/lang/String;", "OutAndBack", "Loop", "PointToPoint", "toString", "id", "base"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public enum RouteType {
        OutAndBack("O"),
        Loop("L"),
        PointToPoint("P");

        private static final /* synthetic */ wra $ENTRIES = ln1.O(values());
        private final String routeType;

        RouteType(String str) {
            this.routeType = str;
        }

        public static wra getEntries() {
            return $ENTRIES;
        }

        public final String getRouteType() {
            return this.routeType;
        }

        public final String toString(String id) {
            id.getClass();
            return d6e.o(id, ServerSentEventKt.COLON, this.routeType);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000e"}, d2 = {"Lcom/alltrails/model/filter/Filter$Traffic;", "", "trafficValue", "", "<init>", "(Ljava/lang/String;II)V", "getTrafficValue", "()I", "Light", "Moderate", "Heavy", "toString", "", "id", "base"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public enum Traffic {
        Light(1),
        Moderate(2),
        Heavy(3);

        private static final /* synthetic */ wra $ENTRIES = ln1.O(values());
        private final int trafficValue;

        Traffic(int i) {
            this.trafficValue = i;
        }

        public static wra getEntries() {
            return $ENTRIES;
        }

        public final int getTrafficValue() {
            return this.trafficValue;
        }

        public final String toString(String id) {
            id.getClass();
            return id + ServerSentEventKt.COLON + this.trafficValue;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\r"}, d2 = {"Lcom/alltrails/model/filter/Filter$TrailCompletionTypes;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "NotCompleted", "Completed", "VerifiedCompleted", "toString", "id", "base"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public enum TrailCompletionTypes {
        NotCompleted("not_completed"),
        Completed("completed"),
        VerifiedCompleted("verified_completed");

        private static final /* synthetic */ wra $ENTRIES = ln1.O(values());
        private final String value;

        TrailCompletionTypes(String str) {
            this.value = str;
        }

        public static wra getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public final String toString(String id) {
            id.getClass();
            return d6e.o(id, ServerSentEventKt.COLON, this.value);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\u000e"}, d2 = {"Lcom/alltrails/model/filter/Filter$TrailSavedAndCompleted;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "Saved", "NotSaved", "Completed", "NotCompleted", "toString", "id", "base"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public enum TrailSavedAndCompleted {
        Saved("saved_and_completed_filter_saved"),
        NotSaved("saved_and_completed_filter_not_saved"),
        Completed("saved_and_completed_filter_completed"),
        NotCompleted("saved_and_completed_filter_not_completed");

        private static final /* synthetic */ wra $ENTRIES = ln1.O(values());
        private final String value;

        TrailSavedAndCompleted(String str) {
            this.value = str;
        }

        public static wra getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public final String toString(String id) {
            id.getClass();
            return d6e.o(id, ServerSentEventKt.COLON, this.value);
        }
    }

    public Filter(Integer num, String str, boolean z, LocationFilter locationFilter, RangeFilter rangeFilter, RangeFilter rangeFilter2, RangeFilter rangeFilter3, Double d, List list, List list2, List list3, List list4, List list5, List list6, List list7, List list8, List list9, Boolean bool, Boolean bool2, PrecisionAndRadiusConfig precisionAndRadiusConfig, wc5 wc5Var, Integer num2, rje rjeVar, boolean z2, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : str, (i & 4) != 0 ? false : z, (i & 8) != 0 ? null : locationFilter, (i & 16) != 0 ? null : rangeFilter, (i & 32) != 0 ? null : rangeFilter2, (i & 64) != 0 ? null : rangeFilter3, (i & 128) != 0 ? null : d, (i & 256) != 0 ? y9a.b : list, (i & 512) != 0 ? y9a.b : list2, (i & 1024) != 0 ? y9a.b : list3, (i & 2048) != 0 ? y9a.b : list4, (i & 4096) != 0 ? y9a.b : list5, (i & 8192) != 0 ? y9a.b : list6, (i & 16384) != 0 ? y9a.b : list7, (i & 32768) != 0 ? y9a.b : list8, (i & AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) != 0 ? y9a.b : list9, (i & 131072) != 0 ? null : bool, (i & 262144) != 0 ? null : bool2, (i & 524288) != 0 ? null : precisionAndRadiusConfig, (i & ByteChannelKt.CHANNEL_MAX_SIZE) != 0 ? vc5.a : wc5Var, (i & 2097152) != 0 ? null : num2, (i & 4194304) != 0 ? null : rjeVar, (i & 8388608) != 0 ? false : z2, (i & 16777216) != 0 ? true : z3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Filter copy$default(Filter filter, Integer num, String str, boolean z, LocationFilter locationFilter, RangeFilter rangeFilter, RangeFilter rangeFilter2, RangeFilter rangeFilter3, Double d, List list, List list2, List list3, List list4, List list5, List list6, List list7, List list8, List list9, Boolean bool, Boolean bool2, PrecisionAndRadiusConfig precisionAndRadiusConfig, wc5 wc5Var, Integer num2, rje rjeVar, boolean z2, boolean z3, int i, Object obj) {
        boolean z4;
        boolean z5;
        Integer num3 = (i & 1) != 0 ? filter.limit : num;
        String str2 = (i & 2) != 0 ? filter.nlsQuery : str;
        boolean z6 = (i & 4) != 0 ? filter.isNls : z;
        LocationFilter locationFilter2 = (i & 8) != 0 ? filter.location : locationFilter;
        RangeFilter rangeFilter4 = (i & 16) != 0 ? filter.elevationGain : rangeFilter;
        RangeFilter rangeFilter5 = (i & 32) != 0 ? filter.highestPoint : rangeFilter2;
        RangeFilter rangeFilter6 = (i & 64) != 0 ? filter.length : rangeFilter3;
        Double d2 = (i & 128) != 0 ? filter.minimumRating : d;
        List list10 = (i & 256) != 0 ? filter.difficulties : list;
        List list11 = (i & 512) != 0 ? filter.activityUids : list2;
        List list12 = (i & 1024) != 0 ? filter.featureUids : list3;
        List list13 = (i & 2048) != 0 ? filter.suitabilityUids : list4;
        List list14 = (i & 4096) != 0 ? filter.routeTypes : list5;
        List list15 = (i & 8192) != 0 ? filter.trailTraffic : list6;
        Integer num4 = num3;
        List list16 = (i & 16384) != 0 ? filter.trailCompletion : list7;
        List list17 = (i & 32768) != 0 ? filter.trailSavedAndCompleted : list8;
        List list18 = (i & AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) != 0 ? filter.trailIds : list9;
        Boolean bool3 = (i & 131072) != 0 ? filter.isClosed : bool;
        Boolean bool4 = (i & 262144) != 0 ? filter.isPrivateProperty : bool2;
        PrecisionAndRadiusConfig precisionAndRadiusConfig2 = (i & 524288) != 0 ? filter.precisionAndRadiusConfig : precisionAndRadiusConfig;
        wc5 wc5Var2 = (i & ByteChannelKt.CHANNEL_MAX_SIZE) != 0 ? filter.systemLists : wc5Var;
        Integer num5 = (i & 2097152) != 0 ? filter.distanceAway : num2;
        rje rjeVar2 = (i & 4194304) != 0 ? filter.distanceAwayIsochrone : rjeVar;
        boolean z7 = (i & 8388608) != 0 ? filter.expandSearch : z2;
        if ((i & 16777216) != 0) {
            z5 = z7;
            z4 = filter.onlyPoisWithTrails;
        } else {
            z4 = z3;
            z5 = z7;
        }
        return filter.copy(num4, str2, z6, locationFilter2, rangeFilter4, rangeFilter5, rangeFilter6, d2, list10, list11, list12, list13, list14, list15, list16, list17, list18, bool3, bool4, precisionAndRadiusConfig2, wc5Var2, num5, rjeVar2, z5, z4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getLimit() {
        return this.limit;
    }

    public final List<String> component10() {
        return this.activityUids;
    }

    public final List<String> component11() {
        return this.featureUids;
    }

    public final List<String> component12() {
        return this.suitabilityUids;
    }

    public final List<RouteType> component13() {
        return this.routeTypes;
    }

    public final List<Traffic> component14() {
        return this.trailTraffic;
    }

    public final List<TrailCompletionTypes> component15() {
        return this.trailCompletion;
    }

    public final List<TrailSavedAndCompleted> component16() {
        return this.trailSavedAndCompleted;
    }

    public final List<Integer> component17() {
        return this.trailIds;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final Boolean getIsClosed() {
        return this.isClosed;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final Boolean getIsPrivateProperty() {
        return this.isPrivateProperty;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNlsQuery() {
        return this.nlsQuery;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final PrecisionAndRadiusConfig getPrecisionAndRadiusConfig() {
        return this.precisionAndRadiusConfig;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final wc5 getSystemLists() {
        return this.systemLists;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final Integer getDistanceAway() {
        return this.distanceAway;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final rje getDistanceAwayIsochrone() {
        return this.distanceAwayIsochrone;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final boolean getExpandSearch() {
        return this.expandSearch;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final boolean getOnlyPoisWithTrails() {
        return this.onlyPoisWithTrails;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsNls() {
        return this.isNls;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final LocationFilter getLocation() {
        return this.location;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final RangeFilter getElevationGain() {
        return this.elevationGain;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final RangeFilter getHighestPoint() {
        return this.highestPoint;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final RangeFilter getLength() {
        return this.length;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Double getMinimumRating() {
        return this.minimumRating;
    }

    public final List<Difficulty> component9() {
        return this.difficulties;
    }

    public final Filter copy(Integer limit, String nlsQuery, boolean isNls, LocationFilter location, RangeFilter elevationGain, RangeFilter highestPoint, RangeFilter length, Double minimumRating, List<? extends Difficulty> difficulties, List<String> activityUids, List<String> featureUids, List<String> suitabilityUids, List<? extends RouteType> routeTypes, List<? extends Traffic> trailTraffic, List<? extends TrailCompletionTypes> trailCompletion, List<? extends TrailSavedAndCompleted> trailSavedAndCompleted, List<Integer> trailIds, Boolean isClosed, Boolean isPrivateProperty, PrecisionAndRadiusConfig precisionAndRadiusConfig, wc5 systemLists, Integer distanceAway, rje distanceAwayIsochrone, boolean expandSearch, boolean onlyPoisWithTrails) {
        difficulties.getClass();
        activityUids.getClass();
        featureUids.getClass();
        suitabilityUids.getClass();
        routeTypes.getClass();
        trailTraffic.getClass();
        trailCompletion.getClass();
        trailSavedAndCompleted.getClass();
        trailIds.getClass();
        systemLists.getClass();
        return new Filter(limit, nlsQuery, isNls, location, elevationGain, highestPoint, length, minimumRating, difficulties, activityUids, featureUids, suitabilityUids, routeTypes, trailTraffic, trailCompletion, trailSavedAndCompleted, trailIds, isClosed, isPrivateProperty, precisionAndRadiusConfig, systemLists, distanceAway, distanceAwayIsochrone, expandSearch, onlyPoisWithTrails);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Filter)) {
            return false;
        }
        Filter filter = (Filter) other;
        return Intrinsics.f(this.limit, filter.limit) && Intrinsics.f(this.nlsQuery, filter.nlsQuery) && this.isNls == filter.isNls && Intrinsics.f(this.location, filter.location) && Intrinsics.f(this.elevationGain, filter.elevationGain) && Intrinsics.f(this.highestPoint, filter.highestPoint) && Intrinsics.f(this.length, filter.length) && Intrinsics.f(this.minimumRating, filter.minimumRating) && Intrinsics.f(this.difficulties, filter.difficulties) && Intrinsics.f(this.activityUids, filter.activityUids) && Intrinsics.f(this.featureUids, filter.featureUids) && Intrinsics.f(this.suitabilityUids, filter.suitabilityUids) && Intrinsics.f(this.routeTypes, filter.routeTypes) && Intrinsics.f(this.trailTraffic, filter.trailTraffic) && Intrinsics.f(this.trailCompletion, filter.trailCompletion) && Intrinsics.f(this.trailSavedAndCompleted, filter.trailSavedAndCompleted) && Intrinsics.f(this.trailIds, filter.trailIds) && Intrinsics.f(this.isClosed, filter.isClosed) && Intrinsics.f(this.isPrivateProperty, filter.isPrivateProperty) && Intrinsics.f(this.precisionAndRadiusConfig, filter.precisionAndRadiusConfig) && Intrinsics.f(this.systemLists, filter.systemLists) && Intrinsics.f(this.distanceAway, filter.distanceAway) && Intrinsics.f(this.distanceAwayIsochrone, filter.distanceAwayIsochrone) && this.expandSearch == filter.expandSearch && this.onlyPoisWithTrails == filter.onlyPoisWithTrails;
    }

    public final List<String> getActivityUids() {
        return this.activityUids;
    }

    public final List<Difficulty> getDifficulties() {
        return this.difficulties;
    }

    public final Integer getDistanceAway() {
        return this.distanceAway;
    }

    public final rje getDistanceAwayIsochrone() {
        return this.distanceAwayIsochrone;
    }

    public final RangeFilter getElevationGain() {
        return this.elevationGain;
    }

    public final boolean getExpandSearch() {
        return this.expandSearch;
    }

    public final List<String> getFeatureUids() {
        return this.featureUids;
    }

    public final RangeFilter getHighestPoint() {
        return this.highestPoint;
    }

    public final RangeFilter getLength() {
        return this.length;
    }

    public final Integer getLimit() {
        return this.limit;
    }

    public final LocationFilter getLocation() {
        return this.location;
    }

    public final Double getMinimumRating() {
        return this.minimumRating;
    }

    public final String getNlsQuery() {
        return this.nlsQuery;
    }

    public final boolean getOnlyPoisWithTrails() {
        return this.onlyPoisWithTrails;
    }

    public final PrecisionAndRadiusConfig getPrecisionAndRadiusConfig() {
        return this.precisionAndRadiusConfig;
    }

    public final List<RouteType> getRouteTypes() {
        return this.routeTypes;
    }

    public final List<String> getSuitabilityUids() {
        return this.suitabilityUids;
    }

    public final wc5 getSystemLists() {
        return this.systemLists;
    }

    public final List<TrailCompletionTypes> getTrailCompletion() {
        return this.trailCompletion;
    }

    public final List<Integer> getTrailIds() {
        return this.trailIds;
    }

    public final List<TrailSavedAndCompleted> getTrailSavedAndCompleted() {
        return this.trailSavedAndCompleted;
    }

    public final List<Traffic> getTrailTraffic() {
        return this.trailTraffic;
    }

    public int hashCode() {
        Integer num = this.limit;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.nlsQuery;
        int iB = jg3.b((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.isNls);
        LocationFilter locationFilter = this.location;
        int iHashCode2 = (iB + (locationFilter == null ? 0 : locationFilter.hashCode())) * 31;
        RangeFilter rangeFilter = this.elevationGain;
        int iHashCode3 = (iHashCode2 + (rangeFilter == null ? 0 : rangeFilter.hashCode())) * 31;
        RangeFilter rangeFilter2 = this.highestPoint;
        int iHashCode4 = (iHashCode3 + (rangeFilter2 == null ? 0 : rangeFilter2.hashCode())) * 31;
        RangeFilter rangeFilter3 = this.length;
        int iHashCode5 = (iHashCode4 + (rangeFilter3 == null ? 0 : rangeFilter3.hashCode())) * 31;
        Double d = this.minimumRating;
        int iB2 = fbu.b(fbu.b(fbu.b(fbu.b(fbu.b(fbu.b(fbu.b(fbu.b(fbu.b((iHashCode5 + (d == null ? 0 : d.hashCode())) * 31, 31, this.difficulties), 31, this.activityUids), 31, this.featureUids), 31, this.suitabilityUids), 31, this.routeTypes), 31, this.trailTraffic), 31, this.trailCompletion), 31, this.trailSavedAndCompleted), 31, this.trailIds);
        Boolean bool = this.isClosed;
        int iHashCode6 = (iB2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.isPrivateProperty;
        int iHashCode7 = (iHashCode6 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        PrecisionAndRadiusConfig precisionAndRadiusConfig = this.precisionAndRadiusConfig;
        int iHashCode8 = (this.systemLists.hashCode() + ((iHashCode7 + (precisionAndRadiusConfig == null ? 0 : precisionAndRadiusConfig.hashCode())) * 31)) * 31;
        Integer num2 = this.distanceAway;
        int iHashCode9 = (iHashCode8 + (num2 == null ? 0 : num2.hashCode())) * 31;
        rje rjeVar = this.distanceAwayIsochrone;
        return Boolean.hashCode(this.onlyPoisWithTrails) + jg3.b((iHashCode9 + (rjeVar != null ? rjeVar.hashCode() : 0)) * 31, 31, this.expandSearch);
    }

    public final Boolean isClosed() {
        return this.isClosed;
    }

    public final boolean isNls() {
        return this.isNls;
    }

    public final Boolean isPrivateProperty() {
        return this.isPrivateProperty;
    }

    public String toString() {
        Integer num = this.limit;
        String str = this.nlsQuery;
        boolean z = this.isNls;
        LocationFilter locationFilter = this.location;
        RangeFilter rangeFilter = this.elevationGain;
        RangeFilter rangeFilter2 = this.highestPoint;
        RangeFilter rangeFilter3 = this.length;
        Double d = this.minimumRating;
        List<Difficulty> list = this.difficulties;
        List<String> list2 = this.activityUids;
        List<String> list3 = this.featureUids;
        List<String> list4 = this.suitabilityUids;
        List<RouteType> list5 = this.routeTypes;
        List<Traffic> list6 = this.trailTraffic;
        List<TrailCompletionTypes> list7 = this.trailCompletion;
        List<TrailSavedAndCompleted> list8 = this.trailSavedAndCompleted;
        List<Integer> list9 = this.trailIds;
        Boolean bool = this.isClosed;
        Boolean bool2 = this.isPrivateProperty;
        PrecisionAndRadiusConfig precisionAndRadiusConfig = this.precisionAndRadiusConfig;
        wc5 wc5Var = this.systemLists;
        Integer num2 = this.distanceAway;
        rje rjeVar = this.distanceAwayIsochrone;
        boolean z2 = this.expandSearch;
        boolean z3 = this.onlyPoisWithTrails;
        StringBuilder sb = new StringBuilder("Filter(limit=");
        sb.append(num);
        sb.append(", nlsQuery=");
        sb.append(str);
        sb.append(", isNls=");
        sb.append(z);
        sb.append(", location=");
        sb.append(locationFilter);
        sb.append(", elevationGain=");
        sb.append(rangeFilter);
        sb.append(", highestPoint=");
        sb.append(rangeFilter2);
        sb.append(", length=");
        sb.append(rangeFilter3);
        sb.append(", minimumRating=");
        sb.append(d);
        sb.append(", difficulties=");
        rr4.C(sb, list, ", activityUids=", list2, ", featureUids=");
        rr4.C(sb, list3, ", suitabilityUids=", list4, ", routeTypes=");
        rr4.C(sb, list5, ", trailTraffic=", list6, ", trailCompletion=");
        rr4.C(sb, list7, ", trailSavedAndCompleted=", list8, ", trailIds=");
        sb.append(list9);
        sb.append(", isClosed=");
        sb.append(bool);
        sb.append(", isPrivateProperty=");
        sb.append(bool2);
        sb.append(", precisionAndRadiusConfig=");
        sb.append(precisionAndRadiusConfig);
        sb.append(", systemLists=");
        sb.append(wc5Var);
        sb.append(", distanceAway=");
        sb.append(num2);
        sb.append(", distanceAwayIsochrone=");
        sb.append(rjeVar);
        sb.append(", expandSearch=");
        sb.append(z2);
        sb.append(", onlyPoisWithTrails=");
        return u.m(")", sb, z3);
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0086\u0081\u0002\u0018\u0000 \u00172\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0017B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0018"}, d2 = {"Lcom/alltrails/model/filter/Filter$AttractionType;", "", "id", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getId", "()Ljava/lang/String;", "Waterfall", "Views", "Lake", "River", "Forest", "HotSprings", "Beach", "WildFlowers", "Wildlife", "Cave", "HistoricSite", "RailsTrails", "CityWalk", "PubCrawl", "Event", "Companion", "base"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public enum AttractionType {
        Waterfall("waterfall"),
        Views("views"),
        Lake("lake"),
        River("river"),
        Forest("forest"),
        HotSprings("hot-springs"),
        Beach("beach"),
        WildFlowers("wild-flowers"),
        Wildlife("wildlife"),
        Cave("cave"),
        HistoricSite("historic-site"),
        RailsTrails("rails-trails"),
        CityWalk("city-walk"),
        PubCrawl("pub-crawl"),
        Event("event");

        private final String id;
        private static final /* synthetic */ wra $ENTRIES = ln1.O(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        AttractionType(String str) {
            this.id = str;
        }

        public static wra getEntries() {
            return $ENTRIES;
        }

        public final String getId() {
            return this.id;
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/alltrails/model/filter/Filter$AttractionType$Companion;", "", "<init>", "()V", "valueById", "Lcom/alltrails/model/filter/Filter$AttractionType;", "id", "", "base"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final AttractionType valueById(String id) {
                for (AttractionType attractionType : AttractionType.values()) {
                    if (Intrinsics.f(attractionType.getId(), id)) {
                        return attractionType;
                    }
                }
                return null;
            }

            private Companion() {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000f"}, d2 = {"Lcom/alltrails/model/filter/Filter$SuitabilityType;", "", "id", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getId", "()Ljava/lang/String;", "Dogs", "Kids", "Ada", "Strollers", "Paved", "PartiallyPaved", "Companion", "base"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public enum SuitabilityType {
        Dogs(ggz.DOGS),
        Kids(ggz.KIDS),
        Ada(ggz.ADA),
        Strollers(ggz.STROLLERS),
        Paved(ggz.PAVED),
        PartiallyPaved(ggz.PARTIALLY_PAVED);

        private final String id;
        private static final /* synthetic */ wra $ENTRIES = ln1.O(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        SuitabilityType(String str) {
            this.id = str;
        }

        public static wra getEntries() {
            return $ENTRIES;
        }

        public final String getId() {
            return this.id;
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/alltrails/model/filter/Filter$SuitabilityType$Companion;", "", "<init>", "()V", "valueById", "Lcom/alltrails/model/filter/Filter$SuitabilityType;", "id", "", "base"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final SuitabilityType valueById(String id) {
                for (SuitabilityType suitabilityType : SuitabilityType.values()) {
                    if (Intrinsics.f(suitabilityType.getId(), id)) {
                        return suitabilityType;
                    }
                }
                return null;
            }

            private Companion() {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Filter(Integer num, String str, boolean z, LocationFilter locationFilter, RangeFilter rangeFilter, RangeFilter rangeFilter2, RangeFilter rangeFilter3, Double d, List<? extends Difficulty> list, List<String> list2, List<String> list3, List<String> list4, List<? extends RouteType> list5, List<? extends Traffic> list6, List<? extends TrailCompletionTypes> list7, List<? extends TrailSavedAndCompleted> list8, List<Integer> list9, Boolean bool, Boolean bool2, PrecisionAndRadiusConfig precisionAndRadiusConfig, wc5 wc5Var, Integer num2, rje rjeVar, boolean z2, boolean z3) {
        list.getClass();
        list2.getClass();
        list3.getClass();
        list4.getClass();
        list5.getClass();
        list6.getClass();
        list7.getClass();
        list8.getClass();
        list9.getClass();
        wc5Var.getClass();
        this.limit = num;
        this.nlsQuery = str;
        this.isNls = z;
        this.location = locationFilter;
        this.elevationGain = rangeFilter;
        this.highestPoint = rangeFilter2;
        this.length = rangeFilter3;
        this.minimumRating = d;
        this.difficulties = list;
        this.activityUids = list2;
        this.featureUids = list3;
        this.suitabilityUids = list4;
        this.routeTypes = list5;
        this.trailTraffic = list6;
        this.trailCompletion = list7;
        this.trailSavedAndCompleted = list8;
        this.trailIds = list9;
        this.isClosed = bool;
        this.isPrivateProperty = bool2;
        this.precisionAndRadiusConfig = precisionAndRadiusConfig;
        this.systemLists = wc5Var;
        this.distanceAway = num2;
        this.distanceAwayIsochrone = rjeVar;
        this.expandSearch = z2;
        this.onlyPoisWithTrails = z3;
    }

    public Filter() {
        this(null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, 33554431, null);
    }
}
