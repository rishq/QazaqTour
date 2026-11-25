package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class cu20 implements du20 {
    public final long a;
    public final tfg b;

    public cu20(long j, tfg tfgVar) {
        this.a = j;
        this.b = tfgVar;
        List<zt20> list = tfgVar.b;
        if (list.isEmpty()) {
            return;
        }
        for (zt20 zt20Var : list) {
            if ((zt20Var instanceof wt20) && ((wt20) zt20Var).a != null) {
                return;
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cu20)) {
            return false;
        }
        cu20 cu20Var = (cu20) obj;
        return d50.b(this.a, cu20Var.a) && this.b.equals(cu20Var.b);
    }

    public final int hashCode() {
        return this.b.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Ready(waypointId=" + d50.c(this.a) + ", sections=" + this.b + ")";
    }
}
