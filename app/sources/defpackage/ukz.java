package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ukz extends wkz {
    public final t60 a;

    public ukz(t60 t60Var) {
        t60Var.getClass();
        this.a = t60Var;
    }

    @Override // defpackage.wkz
    public final t60 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ukz) && Intrinsics.f(this.a, ((ukz) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Fresh(model=" + this.a + ")";
    }
}
