package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class bs2 extends nq6 {
    public final String a;
    public final String b;
    public final List c;
    public final nq6 d;
    public final int e;

    public bs2(String str, String str2, List list, nq6 nq6Var, int i) {
        this.a = str;
        this.b = str2;
        this.c = list;
        this.d = nq6Var;
        this.e = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof nq6) {
            bs2 bs2Var = (bs2) ((nq6) obj);
            if (this.a.equals(bs2Var.a)) {
                String str = bs2Var.b;
                String str2 = this.b;
                if (str2 != null ? str2.equals(str) : str == null) {
                    if (this.c.equals(bs2Var.c)) {
                        nq6 nq6Var = bs2Var.d;
                        nq6 nq6Var2 = this.d;
                        if (nq6Var2 != null ? nq6Var2.equals(nq6Var) : nq6Var == null) {
                            if (this.e == bs2Var.e) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        String str = this.b;
        int iHashCode2 = (((iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.c.hashCode()) * 1000003;
        nq6 nq6Var = this.d;
        return this.e ^ ((iHashCode2 ^ (nq6Var != null ? nq6Var.hashCode() : 0)) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Exception{type=");
        sb.append(this.a);
        sb.append(", reason=");
        sb.append(this.b);
        sb.append(", frames=");
        sb.append(this.c);
        sb.append(", causedBy=");
        sb.append(this.d);
        sb.append(", overflowCount=");
        return d6e.q(sb, "}", this.e);
    }
}
