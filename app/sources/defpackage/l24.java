package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class l24 {
    public final vhl a;
    public final v7k b;
    public final v7k c;
    public final boolean d;
    public final List e;
    public final Integer f;
    public final Double g;

    public l24(v7k v7kVar, v7k v7kVar2, boolean z, List list, Integer num, int i) {
        Double dValueOf = Double.valueOf(14.0d);
        e6x e6xVarO = al6.O(y44.CLASSIC);
        v7kVar2 = (i & 4) != 0 ? null : v7kVar2;
        list = (i & 16) != 0 ? y9a.b : list;
        dValueOf = (i & 128) != 0 ? null : dValueOf;
        list.getClass();
        this.a = e6xVarO;
        this.b = v7kVar;
        this.c = v7kVar2;
        this.d = z;
        this.e = list;
        this.f = num;
        this.g = dValueOf;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l24)) {
            return false;
        }
        l24 l24Var = (l24) obj;
        return this.a.equals(l24Var.a) && this.b.equals(l24Var.b) && Intrinsics.f(this.c, l24Var.c) && this.d == l24Var.d && this.e.equals(l24Var.e) && this.f.equals(l24Var.f) && Intrinsics.f(this.g, l24Var.g);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        v7k v7kVar = this.c;
        int iHashCode2 = (this.f.hashCode() + jg3.b(fbu.b(jg3.b((iHashCode + (v7kVar == null ? 0 : v7kVar.hashCode())) * 31, 31, this.d), 31, this.e), 31, true)) * 31;
        Double d = this.g;
        return iHashCode2 + (d != null ? d.hashCode() : 0);
    }

    public final String toString() {
        return "CameraConfiguration(cameraStateReducerTypeFlow=" + this.a + ", padding=" + this.b + ", attributionPadding=" + this.c + ", is3dFeatureEnabledOnCurrentPage=" + this.d + ", endLoadIdentifiers=" + this.e + ", isCenterButtonEnabledOnCurrentPage=true, scaleBarTopPadding=" + this.f + ", initialZoom=" + this.g + ")";
    }
}
