package defpackage;

import com.mapbox.geojson.Point;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class n5o {
    public final obk a;
    public final Point b;
    public final tfg c;
    public final oqe d;

    public n5o(obk obkVar, Point point, tfg tfgVar, oqe oqeVar) {
        obkVar.getClass();
        point.getClass();
        oqeVar.getClass();
        this.a = obkVar;
        this.b = point;
        this.c = tfgVar;
        this.d = oqeVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n5o)) {
            return false;
        }
        n5o n5oVar = (n5o) obj;
        return Intrinsics.f(this.a, n5oVar.a) && Intrinsics.f(this.b, n5oVar.b) && Intrinsics.f(this.c, n5oVar.c) && Intrinsics.f(this.d, n5oVar.d);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        tfg tfgVar = this.c;
        return this.d.hashCode() + ((iHashCode + (tfgVar == null ? 0 : tfgVar.b.hashCode())) * 31);
    }

    public final String toString() {
        return "OnMapClickContext(mapState=" + this.a + ", point=" + this.b + ", clickableLayerIds=" + this.c + ", getMapCameraStateMapboxUseCase=" + this.d + ")";
    }
}
