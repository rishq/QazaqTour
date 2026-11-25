package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class hu1 {
    public static final gu1 Companion = new gu1();
    public final Double a;
    public final Double b;

    public /* synthetic */ hu1(int i, Double d, Double d2) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, fu1.a.getDescriptor());
            throw null;
        }
        this.a = d;
        this.b = d2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hu1)) {
            return false;
        }
        hu1 hu1Var = (hu1) obj;
        return Intrinsics.f(this.a, hu1Var.a) && Intrinsics.f(this.b, hu1Var.b);
    }

    public final int hashCode() {
        Double d = this.a;
        int iHashCode = (d == null ? 0 : d.hashCode()) * 31;
        Double d2 = this.b;
        return iHashCode + (d2 != null ? d2.hashCode() : 0);
    }

    public final String toString() {
        return "Location(lat=" + this.a + ", lng=" + this.b + ")";
    }
}
