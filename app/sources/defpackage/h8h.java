package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class h8h {
    public final hht a;
    public final List b;
    public final List c;
    public final List d;
    public final List e;
    public final hqt f;
    public final List g;

    public h8h(hht hhtVar, List list, List list2, List list3, List list4, hqt hqtVar, List list5) {
        this.a = hhtVar;
        this.b = list;
        this.c = list2;
        this.d = list3;
        this.e = list4;
        this.f = hqtVar;
        this.g = list5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h8h)) {
            return false;
        }
        h8h h8hVar = (h8h) obj;
        return this.a.equals(h8hVar.a) && this.b.equals(h8hVar.b) && this.c.equals(h8hVar.c) && this.d.equals(h8hVar.d) && this.e.equals(h8hVar.e) && Intrinsics.f(this.f, h8hVar.f) && this.g.equals(h8hVar.g);
    }

    public final int hashCode() {
        int iB = fbu.b(fbu.b(fbu.b(fbu.b(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e);
        hqt hqtVar = this.f;
        return this.g.hashCode() + ((iB + (hqtVar == null ? 0 : hqtVar.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("JoinModelReview(review=");
        sb.append(this.a);
        sb.append(", ratingReasons=");
        sb.append(this.b);
        sb.append(", parkingConditions=");
        rr4.C(sb, this.c, ", obstacles=", this.d, ", replies=");
        sb.append(this.e);
        sb.append(", reviewSyncStateEntity=");
        sb.append(this.f);
        sb.append(", difficultyReasons=");
        return u.l(")", sb, this.g);
    }
}
