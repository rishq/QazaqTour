package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class i4b {
    public final String a;
    public final String b;
    public final int c;
    public final boolean d;
    public final String e;

    public i4b(int i, String str, String str2, String str3, boolean z) {
        d6e.y(str, str2, str3);
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = z;
        this.e = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i4b)) {
            return false;
        }
        i4b i4bVar = (i4b) obj;
        return Intrinsics.f(this.a, i4bVar.a) && Intrinsics.f(this.b, i4bVar.b) && this.c == i4bVar.c && this.d == i4bVar.d && Intrinsics.f(this.e, i4bVar.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + jg3.b(d6e.a(this.c, fbu.a(this.a.hashCode() * 31, 31, this.b), 31), 31, this.d);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("AmplitudeDetails(name=", this.a, ", description=", this.b, ", rolloutPercentage=");
        sbW.append(this.c);
        sbW.append(", enabled=");
        sbW.append(this.d);
        sbW.append(", experimentState=");
        return u.p(sbW, this.e, ")");
    }
}
