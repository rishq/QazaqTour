package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class w100 {
    public final boolean a;
    public final boolean b;
    public final hel c;
    public final boolean d;
    public final boolean e;
    public final v30 f;
    public final boolean g;
    public final boolean h;

    public w100(boolean z, boolean z2, hel helVar, boolean z3, boolean z4, v30 v30Var, boolean z5, boolean z6) {
        helVar.getClass();
        this.a = z;
        this.b = z2;
        this.c = helVar;
        this.d = z3;
        this.e = z4;
        this.f = v30Var;
        this.g = z5;
        this.h = z6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w100)) {
            return false;
        }
        w100 w100Var = (w100) obj;
        return this.a == w100Var.a && this.b == w100Var.b && Intrinsics.f(this.c, w100Var.c) && this.d == w100Var.d && this.e == w100Var.e && Intrinsics.f(this.f, w100Var.f) && this.g == w100Var.g && this.h == w100Var.h;
    }

    public final int hashCode() {
        int iB = jg3.b(jg3.b((this.c.hashCode() + jg3.b(Boolean.hashCode(this.a) * 31, 31, this.b)) * 31, 31, this.d), 31, this.e);
        v30 v30Var = this.f;
        return Boolean.hashCode(this.h) + jg3.b((iB + (v30Var == null ? 0 : Long.hashCode(v30Var.a))) * 31, 31, this.g);
    }

    public final String toString() {
        StringBuilder sbE = phd.e("TrailDetailsSectionsParams(showHeroImage=", this.a, ", isInOfflineMode=", this.b, ", multiDayViewState=");
        sbE.append(this.c);
        sbE.append(", isHighlightsOnTdpEnabled=");
        sbE.append(this.d);
        sbE.append(", showBackpackingCta=");
        sbE.append(this.e);
        sbE.append(", permitTrailId=");
        sbE.append(this.f);
        sbE.append(", isPermitRequired=");
        return rr4.m(", hasOnTrailDirections=", ")", sbE, this.g, this.h);
    }
}
