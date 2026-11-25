package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class e1u {
    public static final d1u Companion = new d1u();
    public static final xvh[] e = {myh.a(f2i.PUBLICATION, new lws(22)), null, null, null};
    public final j1u a;
    public final double b;
    public final double c;
    public final Double d;

    public /* synthetic */ e1u(int i, j1u j1uVar, double d, double d2, Double d3) {
        if (15 != (i & 15)) {
            waj.j0(i, 15, c1u.a.getDescriptor());
            throw null;
        }
        this.a = j1uVar;
        this.b = d;
        this.c = d2;
        this.d = d3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e1u)) {
            return false;
        }
        e1u e1uVar = (e1u) obj;
        return this.a == e1uVar.a && Double.compare(this.b, e1uVar.b) == 0 && Double.compare(this.c, e1uVar.c) == 0 && Intrinsics.f(this.d, e1uVar.d);
    }

    public final int hashCode() {
        int iA = jg3.a(this.c, jg3.a(this.b, this.a.hashCode() * 31, 31), 31);
        Double d = this.d;
        return iA + (d == null ? 0 : d.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RouteHandleDraft(type=");
        sb.append(this.a);
        sb.append(", latitude=");
        sb.append(this.b);
        jg3.o(sb, ", longitude=", this.c, ", altitudeHAE=");
        sb.append(this.d);
        sb.append(")");
        return sb.toString();
    }

    public e1u(j1u j1uVar, double d, double d2, Double d3) {
        j1uVar.getClass();
        this.a = j1uVar;
        this.b = d;
        this.c = d2;
        this.d = d3;
    }
}
