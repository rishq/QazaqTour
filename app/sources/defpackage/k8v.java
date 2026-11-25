package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class k8v implements m8v {
    public final long a;
    public final p3h b;

    public k8v(long j, p3h p3hVar) {
        this.a = j;
        this.b = p3hVar;
    }

    @Override // defpackage.n8v
    public final p3h b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k8v)) {
            return false;
        }
        k8v k8vVar = (k8v) obj;
        return this.a == k8vVar.a && Intrinsics.f(this.b, k8vVar.b);
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        p3h p3hVar = this.b;
        return iHashCode + (p3hVar == null ? 0 : p3hVar.hashCode());
    }

    public final String toString() {
        return "Open(trailId=" + this.a + ", eventProperties=" + this.b + ")";
    }
}
