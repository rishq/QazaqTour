package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class j02 implements o02 {
    public final p12 a;

    public j02(p12 p12Var) {
        p12Var.getClass();
        this.a = p12Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j02) && Intrinsics.f(this.a, ((j02) obj).a);
    }

    @Override // defpackage.o02
    public final p12 f() {
        return this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Complete(parkParameters=" + this.a + ")";
    }
}
