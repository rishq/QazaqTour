package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class ch1 {
    public final zg1 a;

    public ch1(zg1 zg1Var) {
        zg1Var.getClass();
        this.a = zg1Var;
    }

    public static ceh b() {
        return tos.a.b(ch1.class);
    }

    public final ch1 a(ch1 ch1Var) {
        return ch1Var == null ? this : new ch1(cvt.s(this.a, ch1Var.a));
    }

    public final ch1 c(ch1 ch1Var) {
        if (Intrinsics.f(ch1Var, this)) {
            return this;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ch1) {
            return Intrinsics.f(((ch1) obj).a, this.a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
