package defpackage;

import java.util.List;
import kotlin.collections.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ifu {
    public static final ifu d = new ifu("_rowId", nfu.INTEGER, iz4.j(lfu.c, jfu.b, lfu.b));
    public final String a;
    public final nfu b;
    public final List c;

    public ifu(String str, nfu nfuVar, List list) {
        nfuVar.getClass();
        list.getClass();
        this.a = str;
        this.b = nfuVar;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ifu)) {
            return false;
        }
        ifu ifuVar = (ifu) obj;
        return Intrinsics.f(this.a, ifuVar.a) && this.b == ifuVar.b && Intrinsics.f(this.c, ifuVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SQLiteColumn(name=");
        sb.append(this.a);
        sb.append(", type=");
        sb.append(this.b);
        sb.append(", constraints=");
        return u.l(")", sb, this.c);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ifu(String str, nfu nfuVar, mfu mfuVar) {
        this(str, nfuVar, a.c(mfuVar));
        nfuVar.getClass();
    }
}
