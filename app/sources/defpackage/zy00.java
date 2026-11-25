package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class zy00 implements az00 {
    public static final py00 Companion = new py00();
    public final String a;
    public final vy00 b;

    public /* synthetic */ zy00(int i, String str, vy00 vy00Var) {
        if (1 != (i & 1)) {
            waj.j0(i, 1, oy00.a.getDescriptor());
            throw null;
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = vy00Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zy00)) {
            return false;
        }
        zy00 zy00Var = (zy00) obj;
        return Intrinsics.f(this.a, zy00Var.a) && Intrinsics.f(this.b, zy00Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        vy00 vy00Var = this.b;
        return iHashCode + (vy00Var == null ? 0 : vy00Var.hashCode());
    }

    public final String toString() {
        return "Success(taskId=" + this.a + ", result=" + this.b + ")";
    }
}
