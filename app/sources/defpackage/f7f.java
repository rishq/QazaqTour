package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class f7f {
    public static final e7f Companion = new e7f();
    public static final xvh[] m;
    public final long a;
    public final j7f b;
    public final Long c;
    public final Long d;
    public final String e;
    public final double f;
    public final double g;
    public final String h;
    public final String i;
    public final Long j;
    public final Long k;
    public final c7f l;

    static {
        f2i f2iVar = f2i.PUBLICATION;
        m = new xvh[]{null, myh.a(f2iVar, new a7f((byte) 1)), null, null, null, null, null, null, null, null, null, myh.a(f2iVar, new a7f((byte) 2))};
    }

    public /* synthetic */ f7f(int i, long j, j7f j7fVar, Long l, Long l2, String str, double d, double d2, String str2, String str3, Long l3, Long l4, c7f c7fVar) {
        if (113 != (i & 113)) {
            waj.j0(i, 113, d7f.a.getDescriptor());
            throw null;
        }
        this.a = j;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = j7fVar;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = l;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = l2;
        }
        this.e = str;
        this.f = d;
        this.g = d2;
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = str2;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = str3;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = l3;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = l4;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = c7fVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f7f)) {
            return false;
        }
        f7f f7fVar = (f7f) obj;
        return this.a == f7fVar.a && this.b == f7fVar.b && Intrinsics.f(this.c, f7fVar.c) && Intrinsics.f(this.d, f7fVar.d) && Intrinsics.f(this.e, f7fVar.e) && Double.compare(this.f, f7fVar.f) == 0 && Double.compare(this.g, f7fVar.g) == 0 && Intrinsics.f(this.h, f7fVar.h) && Intrinsics.f(this.i, f7fVar.i) && Intrinsics.f(this.j, f7fVar.j) && Intrinsics.f(this.k, f7fVar.k) && this.l == f7fVar.l;
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        j7f j7fVar = this.b;
        int iHashCode2 = (iHashCode + (j7fVar == null ? 0 : j7fVar.hashCode())) * 31;
        Long l = this.c;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.d;
        int iA = jg3.a(this.g, jg3.a(this.f, fbu.a((iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31, 31, this.e), 31), 31);
        String str = this.h;
        int iHashCode4 = (iA + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.i;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l3 = this.j;
        int iHashCode6 = (iHashCode5 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.k;
        int iHashCode7 = (iHashCode6 + (l4 == null ? 0 : l4.hashCode())) * 31;
        c7f c7fVar = this.l;
        return iHashCode7 + (c7fVar != null ? c7fVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GroundReportResponse(geoServiceId=");
        sb.append(this.a);
        sb.append(", source=");
        sb.append(this.b);
        sb.append(", sourceId=");
        sb.append(this.c);
        sb.append(", userId=");
        sb.append(this.d);
        cy3.s(sb, ", attributeUid=", this.e, ", latitude=");
        sb.append(this.f);
        jg3.o(sb, ", longitude=", this.g, ", lastReportedAt=");
        rr4.B(sb, this.h, ", expiresAt=", this.i, ", atMapId=");
        coi.t(sb, this.j, ", trailId=", this.k, ", reportedByType=");
        sb.append(this.l);
        sb.append(")");
        return sb.toString();
    }
}
