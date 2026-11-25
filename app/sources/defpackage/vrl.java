package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class vrl extends oul {
    public static final url Companion = new url();
    public final hk8 b;

    public /* synthetic */ vrl(int i, hk8 hk8Var) {
        if (1 == (i & 1)) {
            this.b = hk8Var;
        } else {
            waj.j0(i, 1, trl.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof vrl) && Intrinsics.f(this.b, ((vrl) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "External(deeplinkUri=" + this.b + ")";
    }

    public vrl(hk8 hk8Var) {
        hk8Var.getClass();
        this.b = hk8Var;
    }
}
