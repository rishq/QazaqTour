package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class da9 implements ea9 {
    public final iy5 a;
    public final boolean b;

    public da9(iy5 iy5Var, boolean z) {
        iy5Var.getClass();
        this.a = iy5Var;
        this.b = z;
    }

    @Override // defpackage.ea9
    public final iy5 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof da9)) {
            return false;
        }
        da9 da9Var = (da9) obj;
        return this.a == da9Var.a && this.b == da9Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Unconnected(connectableDevice=" + this.a + ", showGarminOAuthDeprecationWarning=" + this.b + ")";
    }
}
