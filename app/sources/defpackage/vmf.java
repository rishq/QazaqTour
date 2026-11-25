package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class vmf {
    public final umf a;
    public final double b;
    public final double c;
    public final double d;
    public final List e;
    public final List f;
    public final List g;

    public vmf(umf umfVar, double d, double d2, double d3, List list, List list2, List list3) {
        list.getClass();
        list2.getClass();
        list3.getClass();
        this.a = umfVar;
        this.b = d;
        this.c = d2;
        this.d = d3;
        this.e = list;
        this.f = list2;
        this.g = list3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vmf)) {
            return false;
        }
        vmf vmfVar = (vmf) obj;
        return this.a.equals(vmfVar.a) && Double.compare(this.b, vmfVar.b) == 0 && Double.compare(this.c, vmfVar.c) == 0 && Double.compare(this.d, vmfVar.d) == 0 && Intrinsics.f(this.e, vmfVar.e) && Intrinsics.f(this.f, vmfVar.f) && Intrinsics.f(this.g, vmfVar.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + fbu.b(fbu.b(jg3.a(this.d, jg3.a(this.c, jg3.a(this.b, this.a.hashCode() * 31, 31), 31), 31), 31, this.e), 31, this.f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Layer(color=");
        sb.append(this.a);
        sb.append(", widthBase=");
        sb.append(this.b);
        jg3.o(sb, ", blurBase=", this.c, ", opacityBase=");
        sb.append(this.d);
        sb.append(", widthZoomStops=");
        sb.append(this.e);
        sb.append(", blurZoomStops=");
        sb.append(this.f);
        sb.append(", opacityZoomStops=");
        sb.append(this.g);
        sb.append(")");
        return sb.toString();
    }
}
