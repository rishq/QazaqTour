package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class mj1 {
    public static final hj1 Companion = new hj1();
    public static final xvh[] c;
    public final jj1 a;
    public final lj1 b;

    static {
        f2i f2iVar = f2i.PUBLICATION;
        c = new xvh[]{myh.a(f2iVar, new u6((byte) 24)), myh.a(f2iVar, new u6((byte) 25))};
    }

    public /* synthetic */ mj1(int i, jj1 jj1Var, lj1 lj1Var) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = jj1Var;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = lj1Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mj1)) {
            return false;
        }
        mj1 mj1Var = (mj1) obj;
        return this.a == mj1Var.a && this.b == mj1Var.b;
    }

    public final int hashCode() {
        jj1 jj1Var = this.a;
        int iHashCode = (jj1Var == null ? 0 : jj1Var.hashCode()) * 31;
        lj1 lj1Var = this.b;
        return iHashCode + (lj1Var != null ? lj1Var.hashCode() : 0);
    }

    public final String toString() {
        return "ApiRenewalOffer(context=" + this.a + ", name=" + this.b + ")";
    }
}
