package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class r0u {
    public final long a;
    public final String b;
    public final String c;
    public final List d;
    public final wbv e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final List i;

    public r0u(long j, String str, String str2, List list, wbv wbvVar, boolean z, boolean z2, int i) {
        this(j, str, (i & 4) != 0 ? null : str2, list, wbvVar, false, (i & 64) != 0 ? false : z, (i & 128) != 0 ? false : z2, y9a.b);
    }

    public static r0u a(r0u r0uVar, String str, String str2, List list, wbv wbvVar, boolean z, boolean z2, List list2, int i) {
        long j = r0uVar.a;
        if ((i & 2) != 0) {
            str = r0uVar.b;
        }
        String str3 = str;
        if ((i & 4) != 0) {
            str2 = r0uVar.c;
        }
        String str4 = str2;
        if ((i & 8) != 0) {
            list = r0uVar.d;
        }
        List list3 = list;
        wbv wbvVar2 = (i & 16) != 0 ? r0uVar.e : wbvVar;
        boolean z3 = (i & 32) != 0 ? r0uVar.f : true;
        boolean z4 = (i & 64) != 0 ? r0uVar.g : z;
        boolean z5 = (i & 128) != 0 ? r0uVar.h : z2;
        List list4 = (i & 256) != 0 ? r0uVar.i : list2;
        r0uVar.getClass();
        list3.getClass();
        wbvVar2.getClass();
        list4.getClass();
        return new r0u(j, str3, str4, list3, wbvVar2, z3, z4, z5, list4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r0u)) {
            return false;
        }
        r0u r0uVar = (r0u) obj;
        return q0u.b(this.a, r0uVar.a) && Intrinsics.f(this.b, r0uVar.b) && Intrinsics.f(this.c, r0uVar.c) && Intrinsics.f(this.d, r0uVar.d) && this.e == r0uVar.e && this.f == r0uVar.f && this.g == r0uVar.g && this.h == r0uVar.h && Intrinsics.f(this.i, r0uVar.i);
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        return this.i.hashCode() + jg3.b(jg3.b(jg3.b((this.e.hashCode() + fbu.b((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.d)) * 31, 31, this.f), 31, this.g), 31, this.h);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("RouteDomain(canonicalId=", q0u.c(this.a), ", name=", this.b, ", description=");
        yjx.w(sbW, this.c, ", segments=", this.d, ", color=");
        sbW.append(this.e);
        sbW.append(", markedForDelete=");
        sbW.append(this.f);
        sbW.append(", isLinkedToNextSegment=");
        cy3.r(", descriptionIsAiGenerated=", ", alerts=", sbW, this.g, this.h);
        return u.l(")", sbW, this.i);
    }

    public r0u(long j, String str, String str2, List list, wbv wbvVar, boolean z, boolean z2, boolean z3, List list2) {
        list.getClass();
        wbvVar.getClass();
        list2.getClass();
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = list;
        this.e = wbvVar;
        this.f = z;
        this.g = z2;
        this.h = z3;
        this.i = list2;
    }
}
