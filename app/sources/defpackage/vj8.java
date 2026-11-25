package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class vj8 implements xj8 {
    public static final uj8 Companion = new uj8();
    public final hk8 a;
    public final rol b;

    public /* synthetic */ vj8(int i, hk8 hk8Var, rol rolVar) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, tj8.a.getDescriptor());
            throw null;
        }
        this.a = hk8Var;
        this.b = rolVar;
    }

    public final rol a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vj8)) {
            return false;
        }
        vj8 vj8Var = (vj8) obj;
        return Intrinsics.f(this.a, vj8Var.a) && Intrinsics.f(this.b, vj8Var.b);
    }

    public final int hashCode() {
        return this.b.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "DeepLinkingSuccess(deeplinkUri=" + this.a + ", navStack=" + this.b + ")";
    }

    public vj8(hk8 hk8Var, rol rolVar) {
        hk8Var.getClass();
        rolVar.getClass();
        this.a = hk8Var;
        this.b = rolVar;
    }
}
