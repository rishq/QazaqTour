package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class nsl extends oul {
    public static final msl Companion = new msl();
    public static final xvh[] c = {myh.a(f2i.PUBLICATION, new prl(7))};
    public final ywn b;

    public /* synthetic */ nsl(int i, ywn ywnVar) {
        if (1 == (i & 1)) {
            this.b = ywnVar;
        } else {
            waj.j0(i, 1, lsl.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof nsl) && Intrinsics.f(this.b, ((nsl) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "Observations(child=" + this.b + ")";
    }

    public nsl(mwn mwnVar) {
        this.b = mwnVar;
    }
}
