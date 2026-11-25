package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class fl2 implements ol2 {
    public static final el2 Companion = new el2();
    public final vj8 a;

    public /* synthetic */ fl2(int i, vj8 vj8Var) {
        if (1 == (i & 1)) {
            this.a = vj8Var;
        } else {
            waj.j0(i, 1, dl2.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof fl2) && Intrinsics.f(this.a, ((fl2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Deeplink(deeplink=" + this.a + ")";
    }

    public fl2(vj8 vj8Var) {
        vj8Var.getClass();
        this.a = vj8Var;
    }
}
