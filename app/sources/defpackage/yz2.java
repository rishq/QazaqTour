package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yz2 {
    public final Double a;
    public final int b;
    public final int c;
    public final int d;
    public final List e;

    public yz2(Double d, int i, int i2, int i3, List list) {
        list.getClass();
        this.a = d;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yz2)) {
            return false;
        }
        yz2 yz2Var = (yz2) obj;
        return Intrinsics.f(this.a, yz2Var.a) && this.b == yz2Var.b && this.c == yz2Var.c && this.d == yz2Var.d && Intrinsics.f(this.e, yz2Var.e);
    }

    public final int hashCode() {
        Double d = this.a;
        return this.e.hashCode() + d6e.a(this.d, d6e.a(this.c, d6e.a(this.b, (d == null ? 0 : d.hashCode()) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BandwidthDebugValues(currentKbps=");
        sb.append(this.a);
        sb.append(", sampleCount=");
        sb.append(this.b);
        sb.append(", failureCount=");
        h18.o(this.c, this.d, ", warmupSuppressedFailures=", ", last5Samples=", sb);
        return u.l(")", sb, this.e);
    }
}
