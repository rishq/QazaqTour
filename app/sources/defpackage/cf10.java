package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class cf10 {
    public static final pe10 Companion = new pe10();
    public final bf10 a;
    public final boolean b;

    public /* synthetic */ cf10(int i, bf10 bf10Var, boolean z) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, oe10.a.getDescriptor());
            throw null;
        }
        this.a = bf10Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cf10)) {
            return false;
        }
        cf10 cf10Var = (cf10) obj;
        return Intrinsics.f(this.a, cf10Var.a) && this.b == cf10Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "UpdateMapRouteRequestApiModel(route=" + this.a + ", combineSegments=" + this.b + ")";
    }

    public cf10(bf10 bf10Var) {
        this.a = bf10Var;
        this.b = false;
    }
}
