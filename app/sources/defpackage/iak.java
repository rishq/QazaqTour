package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class iak {
    public static final bak Companion = new bak();
    public final hak a;
    public final hak b;
    public final String c;
    public final double d;
    public final double e;
    public final String f;

    public /* synthetic */ iak(int i, hak hakVar, hak hakVar2, String str, double d, double d2, String str2) {
        if (63 != (i & 63)) {
            waj.j0(i, 63, aak.a.getDescriptor());
            throw null;
        }
        this.a = hakVar;
        this.b = hakVar2;
        this.c = str;
        this.d = d;
        this.e = d2;
        this.f = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iak)) {
            return false;
        }
        iak iakVar = (iak) obj;
        return Intrinsics.f(this.a, iakVar.a) && Intrinsics.f(this.b, iakVar.b) && Intrinsics.f(this.c, iakVar.c) && Double.compare(this.d, iakVar.d) == 0 && Double.compare(this.e, iakVar.e) == 0 && Intrinsics.f(this.f, iakVar.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + jg3.a(this.e, jg3.a(this.d, fbu.a((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MapSectionApiModel(startLocation=");
        sb.append(this.a);
        sb.append(", endLocation=");
        sb.append(this.b);
        sb.append(", difficulty=");
        sb.append(this.c);
        sb.append(", distanceMeters=");
        sb.append(this.d);
        jg3.o(sb, ", gainMeters=", this.e, ", sectionType=");
        return u.p(sb, this.f, ")");
    }
}
