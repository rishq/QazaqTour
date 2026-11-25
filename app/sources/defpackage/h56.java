package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class h56 implements i56 {
    public final long a;
    public final j36 b;

    public h56(long j, j36 j36Var) {
        j36Var.getClass();
        this.a = j;
        this.b = j36Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h56)) {
            return false;
        }
        h56 h56Var = (h56) obj;
        return this.a == h56Var.a && Intrinsics.f(this.b, h56Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Success(userRemoteId=" + this.a + ", counts=" + this.b + ")";
    }
}
