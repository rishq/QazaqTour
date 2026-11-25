package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ab9 {
    public static final ab9 f = new ab9(new bb9(false, false));
    public final bb9 a;
    public final boolean b;
    public final boolean c;
    public final long d;
    public final long e;

    public ab9(bb9 bb9Var, boolean z, boolean z2, long j, long j2) {
        this.a = bb9Var;
        this.b = z;
        this.c = z2;
        this.d = j;
        this.e = j2;
    }

    public static ab9 a(ab9 ab9Var, bb9 bb9Var, boolean z, boolean z2, long j, long j2, int i) {
        if ((i & 1) != 0) {
            bb9Var = ab9Var.a;
        }
        bb9 bb9Var2 = bb9Var;
        if ((i & 2) != 0) {
            z = ab9Var.b;
        }
        boolean z3 = z;
        if ((i & 4) != 0) {
            z2 = ab9Var.c;
        }
        boolean z4 = z2;
        if ((i & 8) != 0) {
            j = ab9Var.d;
        }
        long j3 = j;
        if ((i & 16) != 0) {
            j2 = ab9Var.e;
        }
        ab9Var.getClass();
        bb9Var2.getClass();
        return new ab9(bb9Var2, z3, z4, j3, j2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ab9)) {
            return false;
        }
        ab9 ab9Var = (ab9) obj;
        return Intrinsics.f(this.a, ab9Var.a) && this.b == ab9Var.b && this.c == ab9Var.c && this.d == ab9Var.d && this.e == ab9Var.e;
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + u.b(jg3.b(jg3.b(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DeviceIntegrationNavigatorState(deviceIntegrationState=");
        sb.append(this.a);
        sb.append(", isDeviceEntryPointEnabled=");
        sb.append(this.b);
        sb.append(", isShowingConnectDeviceSheet=");
        sb.append(this.c);
        sb.append(", lastSentToGarminTimestamp=");
        sb.append(this.d);
        return hza.c(this.e, ", lastSentToCorosTimestamp=", ")", sb);
    }

    public /* synthetic */ ab9(bb9 bb9Var) {
        this(bb9Var, false, false, 0L, 0L);
    }
}
