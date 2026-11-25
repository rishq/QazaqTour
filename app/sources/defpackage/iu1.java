package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class iu1 {
    public static final eu1 Companion = new eu1();
    public final hu1 a;
    public final hu1 b;
    public final hu1 c;
    public final hu1 d;

    public /* synthetic */ iu1(int i, hu1 hu1Var, hu1 hu1Var2, hu1 hu1Var3, hu1 hu1Var4) {
        if (15 != (i & 15)) {
            waj.j0(i, 15, du1.a.getDescriptor());
            throw null;
        }
        this.a = hu1Var;
        this.b = hu1Var2;
        this.c = hu1Var3;
        this.d = hu1Var4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iu1)) {
            return false;
        }
        iu1 iu1Var = (iu1) obj;
        return Intrinsics.f(this.a, iu1Var.a) && Intrinsics.f(this.b, iu1Var.b) && Intrinsics.f(this.c, iu1Var.c) && Intrinsics.f(this.d, iu1Var.d);
    }

    public final int hashCode() {
        hu1 hu1Var = this.a;
        int iHashCode = (hu1Var == null ? 0 : hu1Var.hashCode()) * 31;
        hu1 hu1Var2 = this.b;
        int iHashCode2 = (iHashCode + (hu1Var2 == null ? 0 : hu1Var2.hashCode())) * 31;
        hu1 hu1Var3 = this.c;
        int iHashCode3 = (iHashCode2 + (hu1Var3 == null ? 0 : hu1Var3.hashCode())) * 31;
        hu1 hu1Var4 = this.d;
        return iHashCode3 + (hu1Var4 != null ? hu1Var4.hashCode() : 0);
    }

    public final String toString() {
        return "BoundingBox(northWest=" + this.a + ", southEast=" + this.b + ", northEast=" + this.c + ", southWest=" + this.d + ")";
    }
}
