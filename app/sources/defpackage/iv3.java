package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class iv3 {
    public static final hv3 Companion = new hv3();
    public static final xvh[] c = {null, myh.a(f2i.PUBLICATION, new au1(21))};
    public final long a;
    public final j920 b;

    public /* synthetic */ iv3(int i, wu9 wu9Var, j920 j920Var) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, gv3.a.getDescriptor());
            throw null;
        }
        this.a = wu9Var.b;
        this.b = j920Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iv3)) {
            return false;
        }
        iv3 iv3Var = (iv3) obj;
        return wu9.d(this.a, iv3Var.a) && Intrinsics.f(this.b, iv3Var.b);
    }

    public final int hashCode() {
        vu9 vu9Var = wu9.c;
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "CachedUserSubscriptionData(sinceEpoch=" + wu9.r(this.a) + ", userSubscriptionData=" + this.b + ")";
    }

    public iv3(long j, j920 j920Var) {
        j920Var.getClass();
        this.a = j;
        this.b = j920Var;
    }
}
