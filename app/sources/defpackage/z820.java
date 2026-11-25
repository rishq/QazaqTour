package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class z820 implements j920 {
    public static final y820 Companion = new y820();
    public final rkx a;
    public final rkx b;

    public /* synthetic */ z820(int i, rkx rkxVar, rkx rkxVar2) {
        if (1 != (i & 1)) {
            waj.j0(i, 1, x820.a.getDescriptor());
            throw null;
        }
        this.a = rkxVar;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = rkxVar2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z820)) {
            return false;
        }
        z820 z820Var = (z820) obj;
        return Intrinsics.f(this.a, z820Var.a) && Intrinsics.f(this.b, z820Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        rkx rkxVar = this.b;
        return iHashCode + (rkxVar == null ? 0 : rkxVar.hashCode());
    }

    public final String toString() {
        return "Active(currentSubscription=" + this.a + ", pendingSubscription=" + this.b + ")";
    }

    public z820(rkx rkxVar, rkx rkxVar2) {
        this.a = rkxVar;
        this.b = rkxVar2;
    }
}
