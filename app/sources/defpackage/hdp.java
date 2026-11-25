package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class hdp {
    public final long a;
    public final z1e b;

    public hdp(long j, z1e z1eVar) {
        z1eVar.getClass();
        this.a = j;
        this.b = z1eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hdp)) {
            return false;
        }
        hdp hdpVar = (hdp) obj;
        long j = hdpVar.a;
        int i = xty.b;
        return wu9.d(this.a, j) && Intrinsics.f(this.b, hdpVar.b);
    }

    public final int hashCode() {
        int i = xty.b;
        vu9 vu9Var = wu9.c;
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "ExpirableFullParkNetworkMetadata(expirationTime=" + xty.b(this.a) + ", metadata=" + this.b + ")";
    }
}
