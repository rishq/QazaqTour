package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class hcy implements icy {
    public final tev a;
    public final long b;
    public final efv c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;

    public hcy(tev tevVar, long j, efv efvVar, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        tevVar.getClass();
        efvVar.getClass();
        this.a = tevVar;
        this.b = j;
        this.c = efvVar;
        this.d = z;
        this.e = z2;
        this.f = z3;
        this.g = z4;
        this.h = z5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hcy)) {
            return false;
        }
        hcy hcyVar = (hcy) obj;
        return Intrinsics.f(this.a, hcyVar.a) && z1o.d(this.b, hcyVar.b) && Intrinsics.f(this.c, hcyVar.c) && this.d == hcyVar.d && this.e == hcyVar.e && this.f == hcyVar.f && this.g == hcyVar.g && this.h == hcyVar.h;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.h) + jg3.b(jg3.b(jg3.b(jg3.b((this.c.hashCode() + u.b(this.a.hashCode() * 31, 31, this.b)) * 31, 31, this.d), 31, this.e), 31, this.f), 31, this.g);
    }

    public final String toString() {
        String strK = z1o.k(this.b);
        StringBuilder sb = new StringBuilder("Shown(selectedPoint=");
        sb.append(this.a);
        sb.append(", tapOffset=");
        sb.append(strK);
        sb.append(", stats=");
        sb.append(this.c);
        sb.append(", isOnline=");
        sb.append(this.d);
        sb.append(", isLocationKnown=");
        cy3.r(", hasTakeMeThereAccess=", ", canAddWaypoint=", sb, this.e, this.f);
        return rr4.m(", canReportCondition=", ")", sb, this.g, this.h);
    }
}
