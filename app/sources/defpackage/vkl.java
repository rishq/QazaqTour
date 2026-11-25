package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vkl {
    public final String a;
    public final long b;
    public final String c;
    public final String d;
    public final n6p e;

    public vkl(String str, long j, String str2, String str3, n6p n6pVar) {
        d6e.y(str, str2, str3);
        this.a = str;
        this.b = j;
        this.c = str2;
        this.d = str3;
        this.e = n6pVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vkl)) {
            return false;
        }
        vkl vklVar = (vkl) obj;
        return Intrinsics.f(this.a, vklVar.a) && s30.a(this.b, vklVar.b) && Intrinsics.f(this.c, vklVar.c) && Intrinsics.f(this.d, vklVar.d) && Intrinsics.f(this.e, vklVar.e);
    }

    public final int hashCode() {
        int iA = fbu.a(fbu.a(u.b(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
        n6p n6pVar = this.e;
        return iA + (n6pVar == null ? 0 : n6pVar.hashCode());
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("NationalParkVisit(name=", this.a, ", parkId=", s30.b(this.b), ", welcomeTitle=");
        rr4.B(sbW, this.c, ", welcomeSubtitle=", this.d, ", parkAssetIdentifier=");
        sbW.append(this.e);
        sbW.append(")");
        return sbW.toString();
    }
}
