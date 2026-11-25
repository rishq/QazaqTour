package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class k02 implements m02 {
    public final p12 a;

    public k02(i12 i12Var) {
        i12Var.getClass();
        this.a = i12Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k02) && Intrinsics.f(this.a, ((k02) obj).a);
    }

    @Override // defpackage.o02
    public final p12 f() {
        return this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "InsufficientDeviceStorage(parkParameters=" + this.a + ")";
    }
}
