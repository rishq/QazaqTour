package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class gxb {
    public static final fxb Companion = new fxb();
    public final exb a;

    public /* synthetic */ gxb(int i, exb exbVar) {
        if (1 == (i & 1)) {
            this.a = exbVar;
        } else {
            waj.j0(i, 1, bxb.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof gxb) && Intrinsics.f(this.a, ((gxb) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Location(center=" + this.a + ")";
    }

    public gxb(exb exbVar) {
        this.a = exbVar;
    }
}
