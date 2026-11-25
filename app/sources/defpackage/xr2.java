package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class xr2 extends zq6 {
    public final long a;
    public final String b;
    public final tq6 c;
    public final uq6 d;
    public final vq6 e;
    public final yq6 f;

    public xr2(long j, String str, tq6 tq6Var, uq6 uq6Var, vq6 vq6Var, yq6 yq6Var) {
        this.a = j;
        this.b = str;
        this.c = tq6Var;
        this.d = uq6Var;
        this.e = vq6Var;
        this.f = yq6Var;
    }

    public final wr2 a() {
        wr2 wr2Var = new wr2();
        wr2Var.a = this.a;
        wr2Var.b = this.b;
        wr2Var.c = this.c;
        wr2Var.d = this.d;
        wr2Var.e = this.e;
        wr2Var.f = this.f;
        wr2Var.g = (byte) 1;
        return wr2Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zq6) {
            xr2 xr2Var = (xr2) ((zq6) obj);
            if (this.a == xr2Var.a && this.b.equals(xr2Var.b) && this.c.equals(xr2Var.c) && this.d.equals(xr2Var.d)) {
                vq6 vq6Var = xr2Var.e;
                vq6 vq6Var2 = this.e;
                if (vq6Var2 != null ? vq6Var2.equals(vq6Var) : vq6Var == null) {
                    yq6 yq6Var = xr2Var.f;
                    yq6 yq6Var2 = this.f;
                    if (yq6Var2 != null ? yq6Var2.equals(yq6Var) : yq6Var == null) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.a;
        int iHashCode = (((((((((int) ((j >>> 32) ^ j)) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003;
        vq6 vq6Var = this.e;
        int iHashCode2 = (iHashCode ^ (vq6Var == null ? 0 : vq6Var.hashCode())) * 1000003;
        yq6 yq6Var = this.f;
        return iHashCode2 ^ (yq6Var != null ? yq6Var.hashCode() : 0);
    }

    public final String toString() {
        return "Event{timestamp=" + this.a + ", type=" + this.b + ", app=" + this.c + ", device=" + this.d + ", log=" + this.e + ", rollouts=" + this.f + "}";
    }
}
