package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class i40 {
    public final e40 a;
    public final long b;
    public final vtq c;
    public final long d;
    public final long e;
    public final boolean f;

    public i40(e40 e40Var, long j, vtq vtqVar, long j2, long j3, boolean z) {
        this.a = e40Var;
        this.b = j;
        this.c = vtqVar;
        this.d = j2;
        this.e = j3;
        this.f = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof i40) {
            i40 i40Var = (i40) obj;
            if (Intrinsics.f(this.a, i40Var.a) && this.b == i40Var.b && Intrinsics.f(this.c, i40Var.c) && this.d == i40Var.d && this.e == i40Var.e && this.f == i40Var.f) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        e40 e40Var = this.a;
        int iB = u.b((e40Var == null ? 0 : e40Var.hashCode()) * 31, 31, this.b);
        vtq vtqVar = this.c;
        return Boolean.hashCode(this.f) + u.b(u.b((iB + (vtqVar != null ? vtqVar.hashCode() : 0)) * 31, 31, this.d), 31, this.e);
    }

    public final String toString() {
        return "LineSegment(lineGeoStats=" + this.a + ", localId=" + d6e.j(this.b, "LineSegmentRowId(id=", ")") + ", polyline=" + this.c + ", remoteId=" + d6e.j(this.d, "LineSegmentRemoteId(id=", ")") + ", sequenceNum=" + d6e.j(this.e, "SequenceNum(value=", ")") + ", isFreeDrawSegment=" + this.f + ")";
    }
}
