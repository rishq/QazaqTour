package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class rb7 extends yb7 {
    public static final qb7 Companion = new qb7();
    public final long c;
    public final vie d;

    public /* synthetic */ rb7(int i, b40.c cVar, vie vieVar) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, pb7.a.getDescriptor());
            throw null;
        }
        this.c = cVar.m35unboximpl();
        this.d = vieVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rb7)) {
            return false;
        }
        rb7 rb7Var = (rb7) obj;
        return b40.c.m32equalsimpl0(this.c, rb7Var.c) && Intrinsics.f(this.d, rb7Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + (b40.c.m33hashCodeimpl(this.c) * 31);
    }

    public final String toString() {
        return "TapAnywhereWithOutAndBack(mapLocalId=" + b40.c.m34toStringimpl(this.c) + ", outAndBackDestination=" + this.d + ")";
    }

    public rb7(long j, vie vieVar) {
        vieVar.getClass();
        this.c = j;
        this.d = vieVar;
    }
}
