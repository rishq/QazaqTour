package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class aa5 implements fa5 {
    public final ae3 a;
    public final q15 b;

    public aa5(ae3 ae3Var, q15 q15Var) {
        ae3Var.getClass();
        q15Var.getClass();
        this.a = ae3Var;
        this.b = q15Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aa5)) {
            return false;
        }
        aa5 aa5Var = (aa5) obj;
        return Intrinsics.f(this.a, aa5Var.a) && Intrinsics.f(this.b, aa5Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Success(commentSummary=" + this.a + ", deletedComment=" + this.b + ")";
    }
}
