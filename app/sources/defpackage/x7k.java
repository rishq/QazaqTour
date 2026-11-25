package defpackage;

import com.mapbox.maps.CameraOptions;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class x7k {
    public final CameraOptions a;
    public final soj b;

    public x7k(CameraOptions cameraOptions, soj sojVar) {
        cameraOptions.getClass();
        sojVar.getClass();
        this.a = cameraOptions;
        this.b = sojVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x7k)) {
            return false;
        }
        x7k x7kVar = (x7k) obj;
        return Intrinsics.f(this.a, x7kVar.a) && Intrinsics.f(this.b, x7kVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "MapPanOptions(cameraOptions=" + this.a + ", animationOptions=" + this.b + ")";
    }
}
