package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class qn00 {
    public static final hn00 Companion = new hn00();
    public static final xvh[] f = {null, null, myh.a(f2i.PUBLICATION, new wi00(6)), null, null};
    public final long a;
    public final long b;
    public final List c;
    public final pn00 d;
    public final gn00 e;

    public /* synthetic */ qn00(int i, long j, long j2, List list, pn00 pn00Var, gn00 gn00Var) {
        if (15 != (i & 15)) {
            waj.j0(i, 15, cn00.a.getDescriptor());
            throw null;
        }
        this.a = j;
        this.b = j2;
        this.c = list;
        this.d = pn00Var;
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = gn00Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qn00)) {
            return false;
        }
        qn00 qn00Var = (qn00) obj;
        return this.a == qn00Var.a && this.b == qn00Var.b && Intrinsics.f(this.c, qn00Var.c) && Intrinsics.f(this.d, qn00Var.d) && Intrinsics.f(this.e, qn00Var.e);
    }

    public final int hashCode() {
        int iHashCode = (this.d.hashCode() + fbu.b(u.b(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c)) * 31;
        gn00 gn00Var = this.e;
        return iHashCode + (gn00Var == null ? 0 : gn00Var.hashCode());
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "TrailsWeatherOverviewApiModel(trailId=", ", secondsFromUtc=");
        sbP.append(this.b);
        sbP.append(", dailySummaries=");
        sbP.append(this.c);
        sbP.append(", overview=");
        sbP.append(this.d);
        sbP.append(", alert=");
        sbP.append(this.e);
        sbP.append(")");
        return sbP.toString();
    }
}
