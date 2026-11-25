package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class x600 implements b700 {
    public final Long a;
    public final Throwable b;

    public x600(Long l, Throwable th) {
        this.a = l;
        this.b = th;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x600)) {
            return false;
        }
        x600 x600Var = (x600) obj;
        return Intrinsics.f(this.a, x600Var.a) && Intrinsics.f(this.b, x600Var.b);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Throwable th = this.b;
        return iHashCode + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "Failure(areaId=" + this.a + ", error=" + this.b + ")";
    }
}
