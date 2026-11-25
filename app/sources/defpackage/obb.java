package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class obb {
    public static final obb d = new obb(isg.H(new kab[0]), null, false);
    public final tfg a;
    public final Integer b;
    public final boolean c;

    public obb(tfg tfgVar, Integer num, boolean z) {
        this.a = tfgVar;
        this.b = num;
        this.c = z;
    }

    public static obb a(obb obbVar, tfg tfgVar, Integer num, boolean z, int i) {
        if ((i & 1) != 0) {
            tfgVar = obbVar.a;
        }
        if ((i & 2) != 0) {
            num = obbVar.b;
        }
        if ((i & 4) != 0) {
            z = obbVar.c;
        }
        obbVar.getClass();
        return new obb(tfgVar, num, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof obb)) {
            return false;
        }
        obb obbVar = (obb) obj;
        return this.a.equals(obbVar.a) && Intrinsics.f(this.b, obbVar.b) && this.c == obbVar.c;
    }

    public final int hashCode() {
        int iHashCode = this.a.b.hashCode() * 31;
        Integer num = this.b;
        return Boolean.hashCode(this.c) + ((iHashCode + (num == null ? 0 : num.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ExploreFilterSheetViewState(filters=");
        sb.append(this.a);
        sb.append(", trailCount=");
        sb.append(this.b);
        sb.append(", hasActiveFilters=");
        return u.m(")", sb, this.c);
    }
}
