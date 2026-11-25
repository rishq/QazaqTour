package defpackage;

import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.CoordinateBounds;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class hxj {
    public final boolean a;
    public final i43 b;
    public final n4k c;
    public final CameraOptions d;
    public final CoordinateBounds e;
    public final List f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final Integer j;

    public hxj(boolean z, i43 i43Var, n4k n4kVar, CameraOptions cameraOptions, CoordinateBounds coordinateBounds, List list, boolean z2, boolean z3, boolean z4, Integer num) {
        i43Var.getClass();
        n4kVar.getClass();
        this.a = z;
        this.b = i43Var;
        this.c = n4kVar;
        this.d = cameraOptions;
        this.e = coordinateBounds;
        this.f = list;
        this.g = z2;
        this.h = z3;
        this.i = z4;
        this.j = num;
    }

    public static hxj a(hxj hxjVar, boolean z, i43 i43Var, n4k n4kVar, CameraOptions cameraOptions, CoordinateBounds coordinateBounds, List list, boolean z2, boolean z3, Integer num, int i) {
        if ((i & 1) != 0) {
            z = hxjVar.a;
        }
        boolean z4 = z;
        if ((i & 2) != 0) {
            i43Var = hxjVar.b;
        }
        i43 i43Var2 = i43Var;
        if ((i & 4) != 0) {
            n4kVar = hxjVar.c;
        }
        n4k n4kVar2 = n4kVar;
        if ((i & 8) != 0) {
            cameraOptions = hxjVar.d;
        }
        CameraOptions cameraOptions2 = cameraOptions;
        CoordinateBounds coordinateBounds2 = (i & 16) != 0 ? hxjVar.e : coordinateBounds;
        List list2 = (i & 32) != 0 ? hxjVar.f : list;
        boolean z5 = (i & 64) != 0 ? hxjVar.g : z2;
        boolean z6 = (i & 128) != 0 ? hxjVar.h : z3;
        boolean z7 = (i & 256) != 0 ? hxjVar.i : true;
        hxjVar.getClass();
        Integer num2 = (i & 1024) != 0 ? hxjVar.j : num;
        hxjVar.getClass();
        i43Var2.getClass();
        n4kVar2.getClass();
        return new hxj(z4, i43Var2, n4kVar2, cameraOptions2, coordinateBounds2, list2, z5, z6, z7, num2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hxj)) {
            return false;
        }
        hxj hxjVar = (hxj) obj;
        return this.a == hxjVar.a && this.b == hxjVar.b && this.c == hxjVar.c && Intrinsics.f(this.d, hxjVar.d) && Intrinsics.f(this.e, hxjVar.e) && Intrinsics.f(this.f, hxjVar.f) && this.g == hxjVar.g && this.h == hxjVar.h && this.i == hxjVar.i && Intrinsics.f(this.j, hxjVar.j);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ((this.b.hashCode() + (Boolean.hashCode(this.a) * 31)) * 31)) * 31;
        CameraOptions cameraOptions = this.d;
        int iHashCode2 = (iHashCode + (cameraOptions == null ? 0 : cameraOptions.hashCode())) * 31;
        CoordinateBounds coordinateBounds = this.e;
        int iHashCode3 = (iHashCode2 + (coordinateBounds == null ? 0 : coordinateBounds.hashCode())) * 31;
        List list = this.f;
        int iB = jg3.b(jg3.b(jg3.b((iHashCode3 + (list == null ? 0 : list.hashCode())) * 31, 31, this.g), 31, this.h), 961, this.i);
        Integer num = this.j;
        return iB + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MapDisplayFragmentViewState(isMetric=");
        sb.append(this.a);
        sb.append(", baseLayerStyle=");
        sb.append(this.b);
        sb.append(", lifecycleState=");
        sb.append(this.c);
        sb.append(", cameraOptions=");
        sb.append(this.d);
        sb.append(", cameraBounds=");
        sb.append(this.e);
        sb.append(", overlayTypes=");
        sb.append(this.f);
        sb.append(", scaleBarEnabled=");
        cy3.r(", isBoundsChangeUserInitiated=", ", isLocationEnabled=", sb, this.g, this.h);
        sb.append(this.i);
        sb.append(", startLocationFor3dPitch=null, puckDrawableRes=");
        sb.append(this.j);
        sb.append(")");
        return sb.toString();
    }
}
