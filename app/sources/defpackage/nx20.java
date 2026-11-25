package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class nx20 {
    public static final mx20 Companion = new mx20();
    public static final xvh[] d = {null, null, myh.a(f2i.PUBLICATION, new wx10(16))};
    public final boolean a;
    public final qx20 b;
    public final List c;

    public nx20(int i, boolean z, qx20 qx20Var, List list) {
        if (1 != (i & 1)) {
            waj.j0(i, 1, lx20.a.getDescriptor());
            throw null;
        }
        this.a = z;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = qx20Var;
        }
        if ((i & 4) == 0) {
            this.c = y9a.b;
        } else {
            this.c = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nx20)) {
            return false;
        }
        nx20 nx20Var = (nx20) obj;
        return this.a == nx20Var.a && Intrinsics.f(this.b, nx20Var.b) && Intrinsics.f(this.c, nx20Var.c);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.a) * 31;
        qx20 qx20Var = this.b;
        return this.c.hashCode() + ((iHashCode + (qx20Var == null ? 0 : qx20Var.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WearSchemaTurnByTurn(enabled=");
        sb.append(this.a);
        sb.append(", banner=");
        sb.append(this.b);
        sb.append(", cueSheet=");
        return u.l(")", sb, this.c);
    }

    public nx20(boolean z, qx20 qx20Var, List list) {
        list.getClass();
        this.a = z;
        this.b = qx20Var;
        this.c = list;
    }
}
