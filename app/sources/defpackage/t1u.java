package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class t1u {
    public final cuq a;
    public final double b;
    public final double c;
    public final double d;
    public final double e;
    public final double f;
    public final q1u g;
    public final r1u h;
    public final List i;

    public t1u(cuq cuqVar, double d, double d2, double d3, double d4, double d5, q1u q1uVar, r1u r1uVar, List list) {
        this.a = cuqVar;
        this.b = d;
        this.c = d2;
        this.d = d3;
        this.e = d4;
        this.f = d5;
        this.g = q1uVar;
        this.h = r1uVar;
        this.i = list;
    }

    public static t1u a(t1u t1uVar, cuq cuqVar, double d, double d2, double d3, q1u q1uVar, ArrayList arrayList, int i) {
        return new t1u((i & 1) != 0 ? t1uVar.a : cuqVar, (i & 2) != 0 ? t1uVar.b : d, (i & 4) != 0 ? t1uVar.c : d2, t1uVar.d, t1uVar.e, (i & 32) != 0 ? t1uVar.f : d3, (i & 64) != 0 ? t1uVar.g : q1uVar, t1uVar.h, (i & 256) != 0 ? t1uVar.i : arrayList);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t1u)) {
            return false;
        }
        t1u t1uVar = (t1u) obj;
        return this.a.equals(t1uVar.a) && n3l.g(this.b, t1uVar.b) && n3l.g(this.c, t1uVar.c) && n3l.g(this.d, t1uVar.d) && n3l.g(this.e, t1uVar.e) && n3l.g(this.f, t1uVar.f) && Intrinsics.f(this.g, t1uVar.g) && Intrinsics.f(this.h, t1uVar.h) && this.i.equals(t1uVar.i);
    }

    public final int hashCode() {
        int iA = jg3.a(this.f, jg3.a(this.e, jg3.a(this.d, jg3.a(this.c, jg3.a(this.b, this.a.hashCode() * 31, 31), 31), 31), 31), 31);
        q1u q1uVar = this.g;
        int iHashCode = (iA + (q1uVar == null ? 0 : q1uVar.hashCode())) * 31;
        r1u r1uVar = this.h;
        return this.i.hashCode() + ((iHashCode + (r1uVar != null ? r1uVar.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String strK = n3l.k(this.b);
        String strK2 = n3l.k(this.c);
        String strK3 = n3l.k(this.d);
        String strK4 = n3l.k(this.e);
        String strK5 = n3l.k(this.f);
        StringBuilder sb = new StringBuilder("RouteMetadata(smoothedElevation=");
        sb.append(this.a);
        sb.append(", elevationGain=");
        sb.append(strK);
        sb.append(", elevationLoss=");
        rr4.B(sb, strK2, ", elevationMin=", strK3, ", elevationMax=");
        rr4.B(sb, strK4, ", length=", strK5, ", averageTimeToComplete=");
        sb.append(this.g);
        sb.append(", routeLocation=");
        sb.append(this.h);
        sb.append(", routeSegmentMetadata=");
        return u.l(")", sb, this.i);
    }
}
