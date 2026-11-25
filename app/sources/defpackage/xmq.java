package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xmq implements ymq {
    public final pd10 a;
    public final long b;

    public xmq(pd10 pd10Var, long j) {
        pd10Var.getClass();
        this.a = pd10Var;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xmq)) {
            return false;
        }
        xmq xmqVar = (xmq) obj;
        return Intrinsics.f(this.a, xmqVar.a) && this.b == xmqVar.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Show(upcomingPoi=" + this.a + ", trailId=" + this.b + ")";
    }
}
