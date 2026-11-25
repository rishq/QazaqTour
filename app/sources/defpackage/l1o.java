package defpackage;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class l1o {
    public final Map a;
    public final Map b;
    public final Map c;
    public final Map d;

    static {
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        aaaVar.getClass();
        aaaVar.getClass();
        aaaVar.getClass();
        new l1o(aaaVar, aaaVar, aaaVar, aaaVar);
    }

    public l1o(Map map, Map map2, Map map3, Map map4) {
        map.getClass();
        map2.getClass();
        map3.getClass();
        map4.getClass();
        this.a = map;
        this.b = map2;
        this.c = map3;
        this.d = map4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l1o)) {
            return false;
        }
        l1o l1oVar = (l1o) obj;
        return Intrinsics.f(this.a, l1oVar.a) && Intrinsics.f(this.b, l1oVar.b) && Intrinsics.f(this.c, l1oVar.c) && Intrinsics.f(this.d, l1oVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + yjx.a(yjx.a(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        return "OfflineNameLookups(bundlesByRegionKey=" + this.a + ", areaNamesByRegionKey=" + this.b + ", parkSlugsByCanonicalId=" + this.c + ", mapsByLocalId=" + this.d + ")";
    }
}
