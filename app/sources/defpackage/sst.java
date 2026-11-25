package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class sst {
    public final rst a;
    public final List b;
    public final int c;

    public sst(rst rstVar, List list, int i) {
        list.getClass();
        this.a = rstVar;
        this.b = list;
        this.c = i;
    }

    public final List a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sst)) {
            return false;
        }
        sst sstVar = (sst) obj;
        return this.a.equals(sstVar.a) && Intrinsics.f(this.b, sstVar.b) && this.c == sstVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + fbu.b(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReviewsPage(pagingInfo=");
        sb.append(this.a);
        sb.append(", reviews=");
        sb.append(this.b);
        sb.append(", totalReviewsCount=");
        return d6e.q(sb, ")", this.c);
    }
}
