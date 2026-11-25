package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class ve10 {
    public static final ue10 Companion = new ue10();
    public final ye10 a;
    public final long b;
    public final boolean c;

    public /* synthetic */ ve10(int i, ye10 ye10Var, long j, boolean z) {
        if (7 != (i & 7)) {
            waj.j0(i, 7, te10.a.getDescriptor());
            throw null;
        }
        this.a = ye10Var;
        this.b = j;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ve10)) {
            return false;
        }
        ve10 ve10Var = (ve10) obj;
        return Intrinsics.f(this.a, ve10Var.a) && this.b == ve10Var.b && this.c == ve10Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + u.b(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LineSegment(polyline=");
        sb.append(this.a);
        sb.append(", sequenceNum=");
        sb.append(this.b);
        return coi.m(sb, ", isFreeDraw=", this.c, ")");
    }

    public ve10(ye10 ye10Var, long j, boolean z) {
        this.a = ye10Var;
        this.b = j;
        this.c = z;
    }
}
