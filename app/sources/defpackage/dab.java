package defpackage;

import android.location.Location;
import com.qazaqtour.model.filter.BoundingBoxFilter;
import com.qazaqtour.model.filter.Filter;
import com.qazaqtour.model.filter.FilterKt;
import com.qazaqtour.model.filter.LocationFilter;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class dab implements tbb {
    public final rt60 a;
    public final v93 b = v93.r(sbb.e);
    public final v93 c = v93.r(Boolean.FALSE);
    public Location d;

    public dab(haj hajVar, rt60 rt60Var) {
        this.a = rt60Var;
        ln1.E0(hajVar.b("ExploreFilterProvider").h(new au6(new b7a(HttpConstants.CR), (byte) 28)), "ExploreFilterProvider", new m79(1, this, dab.class, "handleCurrentLocation", "handleCurrentLocation(Landroid/location/Location;)V", 0, (byte) 1), 4);
    }

    public static BoundingBoxFilter h(rie rieVar, double d, boolean z) {
        vie vieVar = rieVar.b;
        double d2 = vieVar.b;
        double d3 = vieVar.c;
        vie vieVar2 = rieVar.a;
        double d4 = vieVar2.b;
        double d5 = vieVar2.c;
        vie vieVar3 = rieVar.d;
        double d6 = vieVar3.b;
        double d7 = vieVar3.c;
        vie vieVar4 = rieVar.c;
        return new BoundingBoxFilter(d2, d3, vieVar4.b, vieVar4.c, Double.valueOf(d4), Double.valueOf(d5), Double.valueOf(d6), Double.valueOf(d7), null, d, z, false, 256, null);
    }

    public final vf3 c() {
        v93 v93Var = this.b;
        v93Var.getClass();
        return new vf3(v93Var, (byte) 5);
    }

    public final Filter d() {
        Object objS = this.b.s();
        objS.getClass();
        return ((sbb) objS).a;
    }

    public final void e() {
        Filter filter;
        y.e("ExploreFilterProvider", "Clearing all filters");
        Location location = this.d;
        if (location != null) {
            filter = FilterKt.filterWithLocation(new Filter(null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, 33554431, null), location);
        } else {
            y.h("ExploreFilterProvider", "Fresh filter with no current location");
            filter = new Filter(null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, 33554431, null);
        }
        this.b.g(new sbb(filter, false, false, 12));
    }

    public final void f(veb vebVar) {
        vebVar.getClass();
        y.e("ExploreFilterProvider", "Setting custom location - " + vebVar);
        LocationFilter location = d().getLocation();
        tbb.a(this, Filter.copy$default(d(), null, null, false, new LocationFilter(null, null, vebVar, location != null ? location.getCenterPoint() : null, null, false, 51, null), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, 18874359, null), 6);
    }

    public final void g(boolean z) {
        tbb.a(this, Filter.copy$default(d(), null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, z, false, 25165823, null), 6);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0032  */
    /* JADX WARN: Code duplicated, block: B:12:0x0038  */
    /* JADX WARN: Code duplicated, block: B:13:0x003d  */
    /* JADX WARN: Code duplicated, block: B:16:0x0044 A[RETURN] */
    public final void i(rie rieVar, double d, boolean z, boolean z2, Integer num, rje rjeVar) {
        LocationFilter location;
        BoundingBoxFilter boundingBox;
        LocationFilter location2;
        y.e("ExploreFilterProvider", "Updating filter to bounds - " + rieVar);
        Filter filterD = d();
        BoundingBoxFilter boundingBoxFilterH = h(rieVar, d, false);
        if (z2) {
            location = filterD.getLocation();
            if (location != null) {
                boundingBox = location.getBoundingBox();
            } else {
                boundingBox = null;
            }
            if (Intrinsics.f(boundingBox, boundingBoxFilterH)) {
                return;
            }
        } else {
            LocationFilter location3 = filterD.getLocation();
            if ((location3 != null ? location3.getExploreLocation() : null) == null) {
                location = filterD.getLocation();
                if (location != null) {
                    boundingBox = location.getBoundingBox();
                } else {
                    boundingBox = null;
                }
                if (Intrinsics.f(boundingBox, boundingBoxFilterH)) {
                    return;
                }
            }
        }
        veb exploreLocation = (!z2 || (location2 = filterD.getLocation()) == null) ? null : location2.getExploreLocation();
        LocationFilter location4 = d().getLocation();
        tbb.a(this, Filter.copy$default(filterD, null, null, false, new LocationFilter(null, boundingBoxFilterH, exploreLocation, location4 != null ? location4.getCenterPoint() : null, null, z, 1, null), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, num, rjeVar, false, false, 18874359, null), 6);
    }
}
