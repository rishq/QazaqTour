package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class zr2 extends rq6 {
    public final List a;
    public final nq6 b;
    public final fq6 c;
    public final cs2 d;
    public final List e;

    public zr2(List list, bs2 bs2Var, fq6 fq6Var, cs2 cs2Var, List list2) {
        this.a = list;
        this.b = bs2Var;
        this.c = fq6Var;
        this.d = cs2Var;
        this.e = list2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof rq6)) {
            return false;
        }
        rq6 rq6Var = (rq6) obj;
        List list = this.a;
        if (list == null) {
            if (((zr2) rq6Var).a != null) {
                return false;
            }
        } else if (!list.equals(((zr2) rq6Var).a)) {
            return false;
        }
        nq6 nq6Var = this.b;
        if (nq6Var == null) {
            if (((zr2) rq6Var).b != null) {
                return false;
            }
        } else if (!nq6Var.equals(((zr2) rq6Var).b)) {
            return false;
        }
        fq6 fq6Var = this.c;
        if (fq6Var == null) {
            if (((zr2) rq6Var).c != null) {
                return false;
            }
        } else if (!fq6Var.equals(((zr2) rq6Var).c)) {
            return false;
        }
        zr2 zr2Var = (zr2) rq6Var;
        return this.d.equals(zr2Var.d) && this.e.equals(zr2Var.e);
    }

    public final int hashCode() {
        List list = this.a;
        int iHashCode = ((list == null ? 0 : list.hashCode()) ^ 1000003) * 1000003;
        nq6 nq6Var = this.b;
        int iHashCode2 = (iHashCode ^ (nq6Var == null ? 0 : nq6Var.hashCode())) * 1000003;
        fq6 fq6Var = this.c;
        return this.e.hashCode() ^ (((((fq6Var != null ? fq6Var.hashCode() : 0) ^ iHashCode2) * 1000003) ^ this.d.hashCode()) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Execution{threads=");
        sb.append(this.a);
        sb.append(", exception=");
        sb.append(this.b);
        sb.append(", appExitInfo=");
        sb.append(this.c);
        sb.append(", signal=");
        sb.append(this.d);
        sb.append(", binaries=");
        return u.l("}", sb, this.e);
    }
}
