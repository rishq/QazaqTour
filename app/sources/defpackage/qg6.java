package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qg6 extends rg6 {
    public final t60 a;

    public qg6(t60 t60Var) {
        this.a = t60Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof qg6) && Intrinsics.f(this.a, ((qg6) obj).a);
    }

    public final int hashCode() {
        t60 t60Var = this.a;
        if (t60Var == null) {
            return 0;
        }
        return t60Var.hashCode();
    }

    public final String toString() {
        return "TrailResult(trail=" + this.a + ")";
    }
}
