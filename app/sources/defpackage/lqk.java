package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lqk implements oqk {
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final boolean e;
    public final boolean f;
    public final ape g;

    public lqk(String str, String str2, String str3, long j, boolean z, boolean z2, ape apeVar) {
        d6e.y(str, str2, str3);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
        this.e = z;
        this.f = z2;
        this.g = apeVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lqk)) {
            return false;
        }
        lqk lqkVar = (lqk) obj;
        return Intrinsics.f(this.a, lqkVar.a) && Intrinsics.f(this.b, lqkVar.b) && Intrinsics.f(this.c, lqkVar.c) && this.d == lqkVar.d && this.e == lqkVar.e && this.f == lqkVar.f && Intrinsics.f(this.g, lqkVar.g);
    }

    public final int hashCode() {
        int iB = jg3.b(jg3.b(u.b(fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f);
        ape apeVar = this.g;
        return iB + (apeVar == null ? 0 : apeVar.hashCode());
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("Image(uri=", this.a, ", clientUid=", this.b, ", copiedTo=");
        sh5.t(this.d, this.c, ", copiedBytes=", sbW);
        hza.k(", requestedOriginal=", ", mediaLocationGranted=", sbW, this.e, this.f);
        sbW.append(", exif=");
        sbW.append(this.g);
        sbW.append(")");
        return sbW.toString();
    }
}
