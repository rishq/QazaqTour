package com.qazaqtour.qazaqtour.track.util;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0006HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/qazaqtour/qazaqtour/track/util/RouteLoaded;", "Lcom/qazaqtour/qazaqtour/track/util/SimpleRecorderContent;", "routeLength", "", "verifiedRoutePolylines", "", "", "<init>", "(DLjava/util/List;)V", "getRouteLength", "()D", "getVerifiedRoutePolylines", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "base"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class RouteLoaded implements SimpleRecorderContent {
    private final double routeLength;
    private final List<String> verifiedRoutePolylines;

    public RouteLoaded(double d, List<String> list) {
        this.routeLength = d;
        this.verifiedRoutePolylines = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RouteLoaded copy$default(RouteLoaded routeLoaded, double d, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            d = routeLoaded.routeLength;
        }
        if ((i & 2) != 0) {
            list = routeLoaded.verifiedRoutePolylines;
        }
        return routeLoaded.copy(d, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getRouteLength() {
        return this.routeLength;
    }

    public final List<String> component2() {
        return this.verifiedRoutePolylines;
    }

    public final RouteLoaded copy(double routeLength, List<String> verifiedRoutePolylines) {
        return new RouteLoaded(routeLength, verifiedRoutePolylines);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RouteLoaded)) {
            return false;
        }
        RouteLoaded routeLoaded = (RouteLoaded) other;
        return Double.compare(this.routeLength, routeLoaded.routeLength) == 0 && Intrinsics.f(this.verifiedRoutePolylines, routeLoaded.verifiedRoutePolylines);
    }

    public final double getRouteLength() {
        return this.routeLength;
    }

    public final List<String> getVerifiedRoutePolylines() {
        return this.verifiedRoutePolylines;
    }

    public int hashCode() {
        int iHashCode = Double.hashCode(this.routeLength) * 31;
        List<String> list = this.verifiedRoutePolylines;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        return "RouteLoaded(routeLength=" + this.routeLength + ", verifiedRoutePolylines=" + this.verifiedRoutePolylines + ")";
    }
}
