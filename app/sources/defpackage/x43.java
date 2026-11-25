package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class x43 implements fsp {
    public static final w43 Companion = new w43();
    public static final x43 c;
    public final t43 a;
    public final t43 b;

    static {
        t43 t43Var = new t43();
        c = new x43(t43Var, t43Var);
    }

    public /* synthetic */ x43(int i, t43 t43Var, t43 t43Var2) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, v43.a.getDescriptor());
            throw null;
        }
        this.a = t43Var;
        this.b = t43Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x43)) {
            return false;
        }
        x43 x43Var = (x43) obj;
        return Intrinsics.f(this.a, x43Var.a) && Intrinsics.f(this.b, x43Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "BaseMapStylesPayload(alpha=" + this.a + ", prod=" + this.b + ")";
    }

    public x43(t43 t43Var, t43 t43Var2) {
        this.a = t43Var;
        this.b = t43Var2;
    }
}
