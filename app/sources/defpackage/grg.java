package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class grg implements irg {
    public final long a;
    public final String b;
    public final String c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final int g;
    public final int h;
    public final jd4 i;
    public final String j;

    public grg(long j, String str, String str2, boolean z, boolean z2, boolean z3, int i, int i2, jd4 jd4Var, String str3) {
        str.getClass();
        str2.getClass();
        jd4Var.getClass();
        str3.getClass();
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = z;
        this.e = z2;
        this.f = z3;
        this.g = i;
        this.h = i2;
        this.i = jd4Var;
        this.j = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof grg)) {
            return false;
        }
        grg grgVar = (grg) obj;
        return q30.a(this.a, grgVar.a) && Intrinsics.f(this.b, grgVar.b) && Intrinsics.f(this.c, grgVar.c) && this.d == grgVar.d && this.e == grgVar.e && this.f == grgVar.f && this.g == grgVar.g && this.h == grgVar.h && this.i == grgVar.i && Intrinsics.f(this.j, grgVar.j);
    }

    public final int hashCode() {
        return this.j.hashCode() + ((this.i.hashCode() + d6e.a(this.h, d6e.a(this.g, jg3.b(jg3.b(jg3.b(fbu.a(fbu.a(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31), 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("Available(challengeId=", q30.b(this.a), ", challengeUid=", uf30.I(this.b), ", title=");
        hza.j(this.c, ", hasJoined=", ", hasCompleted=", sbW, this.d);
        cy3.r(", canJoin=", ", currentProgress=", sbW, this.e, this.f);
        h18.o(this.g, this.h, ", targetProgress=", ", participantStatus=", sbW);
        sbW.append(this.i);
        sbW.append(", badgeImageUrl=");
        sbW.append(this.j);
        sbW.append(")");
        return sbW.toString();
    }
}
