package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xz20 implements b030 {
    public final nnx a;

    public xz20(nnx nnxVar) {
        nnxVar.getClass();
        this.a = nnxVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof xz20) && Intrinsics.f(this.a, ((xz20) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ReiPurchaseSuccess(tier=" + this.a + ")";
    }
}
