package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ogt implements pgt {
    public final uz5 a;

    public ogt(uz5 uz5Var) {
        uz5Var.getClass();
        this.a = uz5Var;
    }

    public final uz5 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ogt) && Intrinsics.f(this.a, ((ogt) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Success(updatedConnection=" + this.a + ")";
    }
}
