package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class jvx {
    public static final ivx Companion = new ivx();
    public final String a;
    public final String b;
    public final bvx c;

    public /* synthetic */ jvx(int i, String str, String str2, bvx bvxVar) {
        if (7 != (i & 7)) {
            waj.j0(i, 7, hvx.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = bvxVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jvx)) {
            return false;
        }
        jvx jvxVar = (jvx) obj;
        return Intrinsics.f(this.a, jvxVar.a) && Intrinsics.f(this.b, jvxVar.b) && Intrinsics.f(this.c, jvxVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.a(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("Segment(polyline=", this.a, ", indexedElevationData=", this.b, ", surfaceType=");
        sbW.append(this.c);
        sbW.append(")");
        return sbW.toString();
    }
}
