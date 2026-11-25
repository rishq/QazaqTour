package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class kb7 extends yb7 {
    public static final jb7 Companion = new jb7();
    public final vie c;
    public final vie d;

    public /* synthetic */ kb7(int i, vie vieVar, vie vieVar2) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, ib7.a.getDescriptor());
            throw null;
        }
        this.c = vieVar;
        this.d = vieVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kb7)) {
            return false;
        }
        kb7 kb7Var = (kb7) obj;
        return Intrinsics.f(this.c, kb7Var.c) && Intrinsics.f(this.d, kb7Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + (this.c.hashCode() * 31);
    }

    public final String toString() {
        return "FromLocationToSelectedPoint(start=" + this.c + ", destination=" + this.d + ")";
    }

    public kb7(vie vieVar, vie vieVar2) {
        vieVar2.getClass();
        this.c = vieVar;
        this.d = vieVar2;
    }
}
