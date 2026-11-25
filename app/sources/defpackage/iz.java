package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class iz {
    public final lxm a;
    public final lxm b;

    public iz(lxm lxmVar, lxm lxmVar2) {
        lxmVar.getClass();
        lxmVar2.getClass();
        this.a = lxmVar;
        this.b = lxmVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iz)) {
            return false;
        }
        iz izVar = (iz) obj;
        return Intrinsics.f(this.a, izVar.a) && Intrinsics.f(this.b, izVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ResolvedNetworkTier(previousConnectivityTier=" + this.a + ", networkTier=" + this.b + ")";
    }
}
