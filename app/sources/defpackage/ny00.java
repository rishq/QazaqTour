package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class ny00 implements az00 {
    public static final gy00 Companion = new gy00();
    public final String a;
    public final my00 b;

    public /* synthetic */ ny00(int i, String str, my00 my00Var) {
        if (1 != (i & 1)) {
            waj.j0(i, 1, fy00.a.getDescriptor());
            throw null;
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = my00Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ny00)) {
            return false;
        }
        ny00 ny00Var = (ny00) obj;
        return Intrinsics.f(this.a, ny00Var.a) && Intrinsics.f(this.b, ny00Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        my00 my00Var = this.b;
        return iHashCode + (my00Var == null ? 0 : my00Var.hashCode());
    }

    public final String toString() {
        return "Error(taskId=" + this.a + ", result=" + this.b + ")";
    }
}
