package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class a7y {
    public final String a;
    public final String b;
    public final String c;
    public final boolean d;
    public final boolean e;
    public final long f;
    public final int g;

    public a7y(int i, long j, String str, String str2, String str3, boolean z, boolean z2) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = z;
        this.e = z2;
        this.f = j;
        this.g = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a7y)) {
            return false;
        }
        a7y a7yVar = (a7y) obj;
        return Intrinsics.f(this.a, a7yVar.a) && this.b.equals(a7yVar.b) && this.c.equals(a7yVar.c) && this.d == a7yVar.d && this.e == a7yVar.e && this.f == a7yVar.f && this.g == a7yVar.g;
    }

    public final int hashCode() {
        return Integer.hashCode(this.g) + u.b(jg3.b(jg3.b(fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("RowState(profilePhotoUrl=", this.a, ", firstName=", this.b, ", displayName=");
        hza.j(this.c, ", isActivityOwner=", ", showCta=", sbW, this.d);
        sbW.append(this.e);
        sbW.append(", userId=");
        sbW.append(this.f);
        sbW.append(", ctaText=");
        sbW.append(this.g);
        sbW.append(")");
        return sbW.toString();
    }
}
