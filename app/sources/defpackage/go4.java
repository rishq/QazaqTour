package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class go4 {
    public final gl0 a;
    public final String b;

    public go4(gl0 gl0Var, String str) {
        gl0Var.getClass();
        this.a = gl0Var;
        this.b = str;
    }

    public final String a() {
        return this.b;
    }

    public final gl0 b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof go4)) {
            return false;
        }
        go4 go4Var = (go4) obj;
        return this.a == go4Var.a && Intrinsics.f(this.b, go4Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "Result(type=" + this.a + ", detail=" + this.b + ")";
    }
}
