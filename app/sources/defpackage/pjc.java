package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class pjc extends rjc {
    public final long b;
    public final String c;
    public final String d;
    public final String e;
    public final boolean f;
    public final boolean g;
    public final int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pjc(int i, long j, String str, String str2, String str3, boolean z, boolean z2) {
        super(j);
        d6e.y(str, str2, str3);
        this.b = j;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = z;
        this.g = z2;
        this.h = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pjc)) {
            return false;
        }
        pjc pjcVar = (pjc) obj;
        return this.b == pjcVar.b && Intrinsics.f(this.c, pjcVar.c) && Intrinsics.f(this.d, pjcVar.d) && Intrinsics.f(this.e, pjcVar.e) && this.f == pjcVar.f && this.g == pjcVar.g && this.h == pjcVar.h;
    }

    public final int hashCode() {
        return Integer.hashCode(this.h) + jg3.b(jg3.b(fbu.a(fbu.a(fbu.a(Long.hashCode(this.b) * 31, 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.b, "FeedConnectModel(connectItemId=", ", name=", this.c);
        rr4.B(sbS, ", subtext=", this.d, ", buttonText=", this.e);
        hza.k(", buttonEnabled=", ", isLoading=", sbS, this.f, this.g);
        sbS.append(", drawableId=");
        sbS.append(this.h);
        sbS.append(")");
        return sbS.toString();
    }
}
