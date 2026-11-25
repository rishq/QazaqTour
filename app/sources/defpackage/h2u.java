package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class h2u {
    public static final g2u Companion = new g2u();
    public final double a;
    public final double b;
    public final double c;
    public final k2u d;

    public /* synthetic */ h2u(int i, double d, double d2, double d3, k2u k2uVar) {
        if (15 != (i & 15)) {
            waj.j0(i, 15, f2u.a.getDescriptor());
            throw null;
        }
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = k2uVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h2u)) {
            return false;
        }
        h2u h2uVar = (h2u) obj;
        return Double.compare(this.a, h2uVar.a) == 0 && Double.compare(this.b, h2uVar.b) == 0 && Double.compare(this.c, h2uVar.c) == 0 && Intrinsics.f(this.d, h2uVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + jg3.a(this.c, jg3.a(this.b, Double.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbT = rr4.t("LocationResponseApiModel(distanceTo=", this.a, ", latitude=");
        sbT.append(this.b);
        jg3.o(sbT, ", longitude=", this.c, ", photo=");
        sbT.append(this.d);
        sbT.append(")");
        return sbT.toString();
    }
}
