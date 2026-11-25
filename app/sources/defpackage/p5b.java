package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class p5b {
    public final String a;
    public final boolean b;
    public final String c;
    public final bah d;
    public final boolean e;
    public final boolean f;

    public /* synthetic */ p5b(String str, boolean z, String str2, bah bahVar, boolean z2, int i) {
        this(str, z, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : bahVar, (i & 16) != 0 ? false : z2, (i & 32) == 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p5b)) {
            return false;
        }
        p5b p5bVar = (p5b) obj;
        return Intrinsics.f(this.a, p5bVar.a) && this.b == p5bVar.b && Intrinsics.f(this.c, p5bVar.c) && Intrinsics.f(this.d, p5bVar.d) && this.e == p5bVar.e && this.f == p5bVar.f;
    }

    public final int hashCode() {
        int iB = jg3.b(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        bah bahVar = this.d;
        return Boolean.hashCode(this.f) + jg3.b((iHashCode + (bahVar != null ? bahVar.b.hashCode() : 0)) * 31, 31, this.e);
    }

    public final String toString() {
        StringBuilder sbR = sh5.r(this.b, "Option(name=", this.a, ", selected=", ", remoteValue=");
        sbR.append(this.c);
        sbR.append(", payloadJson=");
        sbR.append(this.d);
        sbR.append(", isBadPayload=");
        return rr4.m(", isCustom=", ")", sbR, this.e, this.f);
    }

    public p5b(String str, boolean z, String str2, bah bahVar, boolean z2, boolean z3) {
        str.getClass();
        this.a = str;
        this.b = z;
        this.c = str2;
        this.d = bahVar;
        this.e = z2;
        this.f = z3;
    }
}
