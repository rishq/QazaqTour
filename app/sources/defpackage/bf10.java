package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class bf10 {
    public static final af10 Companion = new af10();
    public static final xvh[] g = {myh.a(f2i.PUBLICATION, new ux00(17)), null, null, null, null, null};
    public final List a;
    public final se10 b;
    public final String c;
    public final String d;
    public final int e;
    public final boolean f;

    public /* synthetic */ bf10(int i, List list, se10 se10Var, String str, String str2, int i2, boolean z) {
        if (29 != (i & 29)) {
            waj.j0(i, 29, ze10.a.getDescriptor());
            throw null;
        }
        this.a = list;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = se10Var;
        }
        this.c = str;
        this.d = str2;
        this.e = i2;
        if ((i & 32) == 0) {
            this.f = false;
        } else {
            this.f = z;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bf10)) {
            return false;
        }
        bf10 bf10Var = (bf10) obj;
        return Intrinsics.f(this.a, bf10Var.a) && Intrinsics.f(this.b, bf10Var.b) && Intrinsics.f(this.c, bf10Var.c) && Intrinsics.f(this.d, bf10Var.d) && this.e == bf10Var.e && this.f == bf10Var.f;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        se10 se10Var = this.b;
        return Boolean.hashCode(this.f) + d6e.a(this.e, fbu.a(fbu.a((iHashCode + (se10Var == null ? 0 : se10Var.hashCode())) * 31, 31, this.c), 31, this.d), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Route(lineSegments=");
        sb.append(this.a);
        sb.append(", lineDisplayProperty=");
        sb.append(this.b);
        sb.append(", name=");
        rr4.B(sb, this.c, ", description=", this.d, ", sequenceNum=");
        sb.append(this.e);
        sb.append(", isLinkedToNextSegment=");
        sb.append(this.f);
        sb.append(")");
        return sb.toString();
    }

    public bf10(ArrayList arrayList, se10 se10Var, String str, String str2, int i, boolean z) {
        this.a = arrayList;
        this.b = se10Var;
        this.c = str;
        this.d = str2;
        this.e = i;
        this.f = z;
    }
}
