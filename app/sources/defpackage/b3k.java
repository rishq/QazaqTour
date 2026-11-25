package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class b3k {
    public final n5y a;
    public final boolean b;
    public final List c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final List g;
    public final Set h;
    public final yfg i;
    public final tfg j;

    public b3k(n5y n5yVar, boolean z, List list, boolean z2, boolean z3, boolean z4, List list2, Set set, yfg yfgVar) {
        n5yVar.getClass();
        list.getClass();
        list2.getClass();
        yfgVar.getClass();
        this.a = n5yVar;
        this.b = z;
        this.c = list;
        this.d = z2;
        this.e = z3;
        this.f = z4;
        this.g = list2;
        this.h = set;
        this.i = yfgVar;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : yfgVar.entrySet()) {
            if (entry.getValue() instanceof fth) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add((r2k) ((Map.Entry) it.next()).getKey());
        }
        this.j = isg.c0(arrayList);
    }

    public static b3k a(b3k b3kVar, yfg yfgVar) {
        n5y n5yVar = b3kVar.a;
        boolean z = b3kVar.b;
        List list = b3kVar.c;
        boolean z2 = b3kVar.d;
        boolean z3 = b3kVar.e;
        boolean z4 = b3kVar.f;
        List list2 = b3kVar.g;
        Set set = b3kVar.h;
        n5yVar.getClass();
        list.getClass();
        list2.getClass();
        return new b3k(n5yVar, z, list, z2, z3, z4, list2, set, yfgVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b3k)) {
            return false;
        }
        b3k b3kVar = (b3k) obj;
        return this.a == b3kVar.a && this.b == b3kVar.b && Intrinsics.f(this.c, b3kVar.c) && this.d == b3kVar.d && this.e == b3kVar.e && this.f == b3kVar.f && Intrinsics.f(this.g, b3kVar.g) && Intrinsics.f(this.h, b3kVar.h) && Intrinsics.f(this.i, b3kVar.i);
    }

    public final int hashCode() {
        int iB = fbu.b(jg3.b(jg3.b(jg3.b(fbu.b(jg3.b(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g);
        Set set = this.h;
        return this.i.b.hashCode() + ((iB + (set == null ? 0 : set.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MapLayerMenuTabViewState(tabType=");
        sb.append(this.a);
        sb.append(", isOnline=");
        sb.append(this.b);
        sb.append(", selectedOverlayTypes=");
        sb.append(this.c);
        sb.append(", isExploreMap=");
        sb.append(this.d);
        sb.append(", shouldShowGroundConditionsAndSurfaceTypeOverlay=");
        cy3.r(", shouldShowLastSavedRouteOverlay=", ", overlayOptions=", sb, this.e, this.f);
        sb.append(this.g);
        sb.append(", extrasOptionsFilter=");
        sb.append(this.h);
        sb.append(", optionsMap=");
        sb.append(this.i);
        sb.append(")");
        return sb.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public b3k(n5y n5yVar, boolean z, List list, boolean z2, boolean z3, boolean z4, ArrayList arrayList, Set set, int i) {
        List list2 = (i & 64) != 0 ? y9a.b : arrayList;
        Set set2 = (i & 128) != 0 ? null : set;
        this(n5yVar, z, list, z2, z3, z4, list2, set2, n5yVar.toOptionsMap(z, list, z3, z4, list2, set2));
    }
}
