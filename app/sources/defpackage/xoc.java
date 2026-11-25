package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xoc extends xpc {
    public final long b;
    public final ArrayList c;
    public final lk9 d;
    public final lk9 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xoc(long j, ArrayList arrayList, lk9 lk9Var, int i) {
        super(j);
        if ((i & 4) != 0) {
            lk9.Companion.getClass();
            lk9Var = lk9.b;
        }
        lk9.Companion.getClass();
        lk9 lk9Var2 = lk9.b;
        lk9Var.getClass();
        lk9Var2.getClass();
        this.b = j;
        this.c = arrayList;
        this.d = lk9Var;
        this.e = lk9Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xoc)) {
            return false;
        }
        xoc xocVar = (xoc) obj;
        return this.b == xocVar.b && this.c.equals(xocVar.c) && this.d == xocVar.d && this.e == xocVar.e;
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + jwo.c(this.c, Long.hashCode(this.b) * 31, 31)) * 31);
    }

    public final String toString() {
        return "CompositeFeedUiModel(id=" + this.b + ", components=" + this.c + ", upperDividerType=" + this.d + ", lowerDividerType=" + this.e + ")";
    }
}
