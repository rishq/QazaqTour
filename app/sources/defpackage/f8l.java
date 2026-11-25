package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class f8l implements p8l {
    public final yi10 a;

    public f8l(yi10 yi10Var) {
        yi10Var.getClass();
        this.a = yi10Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f8l) && Intrinsics.f(this.a, ((f8l) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "OnErrorConfirmAction(purchaseError=" + this.a + ")";
    }
}
