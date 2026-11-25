package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class rb9 implements sb9 {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;

    public rb9(boolean z, boolean z2, boolean z3, boolean z4) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rb9)) {
            return false;
        }
        rb9 rb9Var = (rb9) obj;
        return this.a == rb9Var.a && this.b == rb9Var.b && this.c == rb9Var.c && this.d == rb9Var.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + jg3.b(jg3.b(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        return rr4.m(", isHealthConnectAvailable=", ")", phd.e("Ready(isGarminConnected=", this.a, ", isCorosConnected=", this.b, ", isHealthConnectConnected="), this.c, this.d);
    }
}
