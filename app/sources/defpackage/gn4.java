package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class gn4 {
    public final jn4 a;
    public final an4 b;

    public gn4(jn4 jn4Var, an4 an4Var) {
        jn4Var.getClass();
        this.a = jn4Var;
        this.b = an4Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof gn4) {
            return Intrinsics.f(this.a, ((gn4) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
