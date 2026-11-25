package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hw4 {
    public final nx10 a;
    public final List b;
    public final yw4 c;
    public final lr10 d;

    public hw4(nx10 nx10Var, List list, yw4 yw4Var, lr10 lr10Var) {
        this.a = nx10Var;
        this.b = list;
        this.c = yw4Var;
        this.d = lr10Var;
    }

    public static hw4 a(hw4 hw4Var, lr10 lr10Var) {
        nx10 nx10Var = hw4Var.a;
        List list = hw4Var.b;
        yw4 yw4Var = hw4Var.c;
        hw4Var.getClass();
        return new hw4(nx10Var, list, yw4Var, lr10Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hw4)) {
            return false;
        }
        hw4 hw4Var = (hw4) obj;
        return this.a.equals(hw4Var.a) && this.b.equals(hw4Var.b) && this.c.equals(hw4Var.c) && Intrinsics.f(this.d, hw4Var.d);
    }

    public final int hashCode() {
        int iA = fbu.a(fbu.b(this.a.hashCode() * 31, 31, this.b), 31, this.c.a);
        lr10 lr10Var = this.d;
        return iA + (lr10Var == null ? 0 : lr10Var.hashCode());
    }

    public final String toString() {
        return "Collaborator(user=" + this.a + ", links=" + this.b + ", metadata=" + this.c + ", connection=" + this.d + ")";
    }
}
