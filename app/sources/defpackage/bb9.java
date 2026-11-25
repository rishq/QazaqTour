package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class bb9 {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;

    public bb9(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
        boolean z3 = false;
        this.c = z && !z2;
        this.d = !z && z2;
        this.e = z && z2;
        if (!z && !z2) {
            z3 = true;
        }
        this.f = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bb9)) {
            return false;
        }
        bb9 bb9Var = (bb9) obj;
        return this.a == bb9Var.a && this.b == bb9Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return yjx.k("DeviceIntegrationState(isGarminConnected=", this.a, ", isCorosConnected=", this.b, ")");
    }
}
