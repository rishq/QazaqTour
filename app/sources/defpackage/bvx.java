package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class bvx {
    public static final avx Companion = new avx();
    public final String a;
    public final String b;
    public final String c;

    public /* synthetic */ bvx(String str, int i, String str2, String str3) {
        if (7 != (i & 7)) {
            waj.j0(i, 7, zux.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bvx)) {
            return false;
        }
        bvx bvxVar = (bvx) obj;
        return Intrinsics.f(this.a, bvxVar.a) && Intrinsics.f(this.b, bvxVar.b) && Intrinsics.f(this.c, bvxVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.a(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return u.p(rr4.w("SurfaceType(identifier=", this.a, ", label=", this.b, ", color="), this.c, ")");
    }
}
