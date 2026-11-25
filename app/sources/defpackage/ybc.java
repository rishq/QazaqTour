package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ybc {
    public final cpy a;
    public final cpy b;
    public final boolean c;
    public final Long d;
    public final i1r e;

    public ybc(cpy cpyVar, cpy cpyVar2, boolean z, Long l, i1r i1rVar) {
        cpyVar.getClass();
        i1rVar.getClass();
        this.a = cpyVar;
        this.b = cpyVar2;
        this.c = z;
        this.d = l;
        this.e = i1rVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ybc)) {
            return false;
        }
        ybc ybcVar = (ybc) obj;
        return Intrinsics.f(this.a, ybcVar.a) && Intrinsics.f(this.b, ybcVar.b) && this.c == ybcVar.c && Intrinsics.f(this.d, ybcVar.d) && this.e == ybcVar.e;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        cpy cpyVar = this.b;
        int iB = jg3.b((iHashCode + (cpyVar == null ? 0 : cpyVar.hashCode())) * 31, 31, this.c);
        Long l = this.d;
        return this.e.hashCode() + ((iB + (l != null ? l.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "FeatureBenefitsBanner(bodyText=" + this.a + ", timeLeftText=" + this.b + ", isVisible=" + this.c + ", hoursLeftInSub=" + this.d + ", premiumBadge=" + this.e + ")";
    }

    public /* synthetic */ ybc(bpy bpyVar, cpy cpyVar, Long l, int i) {
        this(bpyVar, cpyVar, true, (i & 8) != 0 ? null : l, chj.Z(mnx.INSTANCE));
    }
}
