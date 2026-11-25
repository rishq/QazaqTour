package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hf2 extends nf2 implements ec0 {
    public final nm2 b;

    public hf2(nm2 nm2Var) {
        nm2Var.getClass();
        this.b = nm2Var;
    }

    public final nm2 a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof hf2) && Intrinsics.f(this.b, ((hf2) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "UserStartedAuth(authMethod=" + this.b + ")";
    }
}
