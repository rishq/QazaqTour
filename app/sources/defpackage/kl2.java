package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class kl2 implements ll2 {
    public static final jl2 Companion = new jl2();
    public final vj8 a;

    public /* synthetic */ kl2(int i, vj8 vj8Var) {
        if (1 == (i & 1)) {
            this.a = vj8Var;
        } else {
            waj.j0(i, 1, il2.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof kl2) && Intrinsics.f(this.a, ((kl2) obj).a);
    }

    public final int hashCode() {
        vj8 vj8Var = this.a;
        if (vj8Var == null) {
            return 0;
        }
        return vj8Var.hashCode();
    }

    public final String toString() {
        return "InvalidSession(deeplink=" + this.a + ")";
    }

    public kl2(vj8 vj8Var) {
        this.a = vj8Var;
    }
}
