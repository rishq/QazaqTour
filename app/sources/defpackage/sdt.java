package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class sdt implements udt {
    public final yu9 a;

    public sdt(yu9 yu9Var) {
        yu9Var.getClass();
        this.a = yu9Var;
    }

    @Override // defpackage.udt
    public final yu9 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof sdt) && Intrinsics.f(this.a, ((sdt) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Linear(spec=" + this.a + ")";
    }
}
