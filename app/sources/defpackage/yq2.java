package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class yq2 {
    public final u44 a;
    public final zq2 b;

    public yq2(u44 u44Var, zq2 zq2Var) {
        if (u44Var == null) {
            k530.j("Null type");
            throw null;
        }
        this.a = u44Var;
        this.b = zq2Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof yq2) {
            yq2 yq2Var = (yq2) obj;
            if (this.a.equals(yq2Var.a)) {
                zq2 zq2Var = yq2Var.b;
                zq2 zq2Var2 = this.b;
                if (zq2Var2 != null ? zq2Var2.equals(zq2Var) : zq2Var == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        zq2 zq2Var = this.b;
        return (zq2Var == null ? 0 : zq2Var.hashCode()) ^ iHashCode;
    }

    public final String toString() {
        return "CameraState{type=" + this.a + ", error=" + this.b + "}";
    }
}
