package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class n02 implements o02 {
    public final p12 a;
    public final int b;

    public n02(p12 p12Var, int i) {
        p12Var.getClass();
        this.a = p12Var;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n02)) {
            return false;
        }
        n02 n02Var = (n02) obj;
        return Intrinsics.f(this.a, n02Var.a) && this.b == n02Var.b;
    }

    @Override // defpackage.o02
    public final p12 f() {
        return this.a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "InProgress(parkParameters=" + this.a + ", progressPercent=" + this.b + ")";
    }
}
