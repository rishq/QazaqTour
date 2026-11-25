package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class k40 {
    public final j40 a;
    public final vie b;

    public k40(j40 j40Var, vie vieVar) {
        vieVar.getClass();
        this.a = j40Var;
        this.b = vieVar;
    }

    public static k40 a(k40 k40Var, vie vieVar) {
        j40 j40Var = k40Var.a;
        k40Var.getClass();
        return new k40(j40Var, vieVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k40)) {
            return false;
        }
        k40 k40Var = (k40) obj;
        return Intrinsics.f(this.a, k40Var.a) && Intrinsics.f(this.b, k40Var.b);
    }

    public final int hashCode() {
        j40 j40Var = this.a;
        return this.b.hashCode() + ((j40Var == null ? 0 : j40Var.hashCode()) * 31);
    }

    public final String toString() {
        return "Location(address=" + this.a + ", coordinates=" + this.b + ")";
    }
}
