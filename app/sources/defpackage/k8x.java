package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class k8x {
    public final ufx a;
    public final ufx b;

    public k8x(ufx ufxVar, ufx ufxVar2) {
        ufxVar2.getClass();
        this.a = ufxVar;
        this.b = ufxVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k8x)) {
            return false;
        }
        k8x k8xVar = (k8x) obj;
        return Intrinsics.f(this.a, k8xVar.a) && Intrinsics.f(this.b, k8xVar.b);
    }

    public final int hashCode() {
        ufx ufxVar = this.a;
        return this.b.hashCode() + ((ufxVar == null ? 0 : ufxVar.hashCode()) * 31);
    }

    public final String toString() {
        return "Palette(background=" + this.a + ", foreground=" + this.b + ")";
    }
}
