package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class x1p {
    public final List a;
    public final Integer b;
    public final o0p c;
    public final int d;

    public x1p(List list, Integer num, o0p o0pVar, int i) {
        list.getClass();
        this.a = list;
        this.b = num;
        this.c = o0pVar;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof x1p)) {
            return false;
        }
        x1p x1pVar = (x1p) obj;
        return Intrinsics.f(this.a, x1pVar.a) && Intrinsics.f(this.b, x1pVar.b) && this.c == x1pVar.c && this.d == x1pVar.d;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode();
        Integer num = this.b;
        return Integer.hashCode(this.d) + this.c.hashCode() + iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PagingState(pages=");
        sb.append(this.a);
        sb.append(", anchorPosition=");
        sb.append(this.b);
        sb.append(", config=");
        sb.append(this.c);
        sb.append(", leadingPlaceholderCount=");
        return rr4.p(sb, this.d, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
