package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class te2 extends nf2 {
    public final rm2 b;

    public te2(rm2 rm2Var) {
        rm2Var.getClass();
        this.b = rm2Var;
    }

    public final rm2 a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof te2) && Intrinsics.f(this.b, ((te2) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "LoadLoginUserSuccess(status=" + this.b + ")";
    }
}
