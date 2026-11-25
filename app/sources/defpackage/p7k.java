package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class p7k {
    public final List a;
    public final boolean b;
    public final Set c;
    public final List d;
    public final boolean e;

    public p7k(List list, boolean z, Set set, List list2, boolean z2) {
        list.getClass();
        set.getClass();
        list2.getClass();
        this.a = list;
        this.b = z;
        this.c = set;
        this.d = list2;
        this.e = z2;
    }

    public static p7k a(p7k p7kVar, ArrayList arrayList, boolean z, LinkedHashSet linkedHashSet, List list, boolean z2, int i) {
        List list2 = arrayList;
        if ((i & 1) != 0) {
            list2 = p7kVar.a;
        }
        List list3 = list2;
        if ((i & 2) != 0) {
            z = p7kVar.b;
        }
        boolean z3 = z;
        Set set = linkedHashSet;
        if ((i & 4) != 0) {
            set = p7kVar.c;
        }
        Set set2 = set;
        if ((i & 8) != 0) {
            list = p7kVar.d;
        }
        List list4 = list;
        if ((i & 16) != 0) {
            z2 = p7kVar.e;
        }
        p7kVar.getClass();
        list3.getClass();
        set2.getClass();
        list4.getClass();
        return new p7k(list3, z3, set2, list4, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p7k)) {
            return false;
        }
        p7k p7kVar = (p7k) obj;
        return Intrinsics.f(this.a, p7kVar.a) && this.b == p7kVar.b && Intrinsics.f(this.c, p7kVar.c) && Intrinsics.f(this.d, p7kVar.d) && this.e == p7kVar.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + fbu.b(fbu.c(this.c, jg3.b(this.a.hashCode() * 31, 31, this.b), 31), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MapOverlayState(overlays=");
        sb.append(this.a);
        sb.append(", isRasterSourceLoading=");
        sb.append(this.b);
        sb.append(", rasterSourceLoadingIds=");
        sb.append(this.c);
        sb.append(", overlayStack=");
        sb.append(this.d);
        sb.append(", isOverlayStackEnabled=");
        return u.m(")", sb, this.e);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public p7k() {
        y9a y9aVar = y9a.b;
        this(y9aVar, false, jaa.b, y9aVar, false);
    }
}
