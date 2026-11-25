package defpackage;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nyr implements p73 {
    public final Integer b;
    public final Map c;
    public final List d;
    public final List e;
    public final Map f;
    public final int g;
    public final boolean h;
    public final long i;

    public nyr(Integer num, Map map, List list, List list2, Map map2, int i, boolean z, long j) {
        map.getClass();
        list.getClass();
        list2.getClass();
        this.b = num;
        this.c = map;
        this.d = list;
        this.e = list2;
        this.f = map2;
        this.g = i;
        this.h = z;
        this.i = j;
    }

    public static nyr c(nyr nyrVar, Integer num, Map map, List list, List list2, int i, long j, int i2) {
        if ((i2 & 1) != 0) {
            num = nyrVar.b;
        }
        Integer num2 = num;
        if ((i2 & 2) != 0) {
            map = nyrVar.c;
        }
        Map map2 = map;
        List list3 = (i2 & 4) != 0 ? nyrVar.d : list;
        List list4 = (i2 & 8) != 0 ? nyrVar.e : list2;
        Map map3 = nyrVar.f;
        int i3 = (i2 & 32) != 0 ? nyrVar.g : i;
        boolean z = (i2 & 64) != 0 ? nyrVar.h : true;
        long j2 = (i2 & 128) != 0 ? nyrVar.i : j;
        map2.getClass();
        list3.getClass();
        list4.getClass();
        return new nyr(num2, map2, list3, list4, map3, i3, z, j2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nyr)) {
            return false;
        }
        nyr nyrVar = (nyr) obj;
        return Intrinsics.f(this.b, nyrVar.b) && Intrinsics.f(this.c, nyrVar.c) && Intrinsics.f(this.d, nyrVar.d) && Intrinsics.f(this.e, nyrVar.e) && this.f.equals(nyrVar.f) && this.g == nyrVar.g && this.h == nyrVar.h && this.i == nyrVar.i;
    }

    public final int hashCode() {
        Integer num = this.b;
        return Long.hashCode(this.i) + jg3.b(d6e.a(this.g, yjx.a(fbu.b(fbu.b(yjx.a((num == null ? 0 : num.hashCode()) * 31, 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31), 31, this.h);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RatingViewState(rating=");
        sb.append(this.b);
        sb.append(", allReasons=");
        sb.append(this.c);
        sb.append(", currentItems=");
        rr4.C(sb, this.d, ", selectedItems=", this.e, ", reasonTitles=");
        sb.append(this.f);
        sb.append(", currentReasonTitle=");
        sb.append(this.g);
        sb.append(", shouldShowInitialAnimation=");
        sb.append(this.h);
        sb.append(", trailId=");
        sb.append(this.i);
        sb.append(")");
        return sb.toString();
    }
}
