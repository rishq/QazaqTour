package defpackage;

import com.alltrails.model.filter.Filter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class sbb {
    public static final sbb e = new sbb(new Filter(null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, 33554431, null), false, false, 8);
    public final Filter a;
    public final boolean b;
    public final boolean c;
    public final boolean d;

    public sbb(Filter filter, boolean z, boolean z2, int i) {
        z2 = (i & 4) != 0 ? false : z2;
        boolean z3 = (i & 8) == 0;
        filter.getClass();
        this.a = filter;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sbb)) {
            return false;
        }
        sbb sbbVar = (sbb) obj;
        return Intrinsics.f(this.a, sbbVar.a) && this.b == sbbVar.b && this.c == sbbVar.c && this.d == sbbVar.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + jg3.b(jg3.b(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FilterUpdate(filter=");
        sb.append(this.a);
        sb.append(", isFromUser=");
        sb.append(this.b);
        sb.append(", forceRequery=");
        return rr4.m(", isSilent=", ")", sb, this.c, this.d);
    }
}
