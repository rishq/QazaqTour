package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class rkn {
    public static final qkn Companion = new qkn();
    public final lln a;
    public final dkn b;
    public final Double c;
    public final long d;

    public /* synthetic */ rkn(int i, lln llnVar, dkn dknVar, Double d, long j) {
        if (8 != (i & 8)) {
            waj.j0(i, 8, pkn.a.getDescriptor());
            throw null;
        }
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = llnVar;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = dknVar;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = d;
        }
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rkn)) {
            return false;
        }
        rkn rknVar = (rkn) obj;
        return Intrinsics.f(this.a, rknVar.a) && Intrinsics.f(this.b, rknVar.b) && Intrinsics.f(this.c, rknVar.c) && this.d == rknVar.d;
    }

    public final int hashCode() {
        lln llnVar = this.a;
        int iHashCode = (llnVar == null ? 0 : llnVar.hashCode()) * 31;
        dkn dknVar = this.b;
        int iHashCode2 = (iHashCode + (dknVar == null ? 0 : dknVar.hashCode())) * 31;
        Double d = this.c;
        return Long.hashCode(this.d) + ((iHashCode2 + (d != null ? d.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "Details(trail=" + this.a + ", location=" + this.b + ", elevation=" + this.c + ", datetimeSecs=" + this.d + ")";
    }
}
