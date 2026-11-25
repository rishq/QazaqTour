package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class c9l implements j9l {
    public final nnx a;

    public c9l(nnx nnxVar) {
        nnxVar.getClass();
        this.a = nnxVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c9l) && Intrinsics.f(this.a, ((c9l) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "HandleWebCheckoutSuccess(tierPurchased=" + this.a + ")";
    }
}
