package defpackage;

import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class n1n extends hsi {
    public final Long b;
    public final String c;
    public final Set d;
    public final int e;
    public final int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1n(Long l, String str, Set set, int i, int i2) {
        super(new tkt(zi3.B(str), qri.a0(set), i, set.size(), i2, l));
        set.getClass();
        this.b = l;
        this.c = str;
        this.d = set;
        this.e = i;
        this.f = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n1n)) {
            return false;
        }
        n1n n1nVar = (n1n) obj;
        return Intrinsics.f(this.b, n1nVar.b) && Intrinsics.f(this.c, n1nVar.c) && Intrinsics.f(this.d, n1nVar.d) && this.e == n1nVar.e && this.f == n1nVar.f;
    }

    public final int hashCode() {
        Long l = this.b;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.c;
        return Integer.hashCode(this.f) + d6e.a(this.e, fbu.c(this.d, (iHashCode + (str != null ? str.hashCode() : 0)) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbG = hza.g("ReviewIssueReported(trailId=", this.b, ", activityUid=", this.c, ", chipsSelected=");
        sbG.append(this.d);
        sbG.append(", numChipsDisplayed=");
        sbG.append(this.e);
        sbG.append(", textReviewLength=");
        return d6e.q(sbG, ")", this.f);
    }
}
