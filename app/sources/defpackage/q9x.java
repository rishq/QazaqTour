package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class q9x {
    public final String a;
    public final int b;
    public final List c;
    public final boolean d;

    public q9x(String str, int i, List list, boolean z) {
        list.getClass();
        this.a = str;
        this.b = i;
        this.c = list;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q9x)) {
            return false;
        }
        q9x q9xVar = (q9x) obj;
        return this.a.equals(q9xVar.a) && this.b == q9xVar.b && Intrinsics.f(this.c, q9xVar.c) && this.d == q9xVar.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + fbu.b(d6e.a(this.b, this.a.hashCode() * 31, 31), 31, this.c);
    }

    public final String toString() {
        StringBuilder sbS = u.s(this.b, "Row(uniqueId=", this.a, ", rowIndex=", ", columnIndices=");
        sbS.append(this.c);
        sbS.append(", includeDivider=");
        sbS.append(this.d);
        sbS.append(")");
        return sbS.toString();
    }
}
