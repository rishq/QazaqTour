package defpackage;

import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ib5 implements sy0, xa0 {
    public final List a;
    public final long b;
    public final String c;
    public final Double d;
    public final String e;
    public final wf0 f;
    public final long g;
    public final Long h;

    public ib5(List list, long j, String str, Double d, String str2, wf0 wf0Var, long j2, Long l) {
        wf0Var.getClass();
        this.a = list;
        this.b = j;
        this.c = str;
        this.d = d;
        this.e = str2;
        this.f = wf0Var;
        this.g = j2;
        this.h = l;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        List list = this.a;
        if (list != null) {
            linkedHashMapW.put("extra reasons", new ez0(list));
        }
        linkedHashMapW.put("feed position", new jz0(this.b));
        String str = this.c;
        if (str != null) {
            u.C(str, "primary reason label", linkedHashMapW);
        }
        Double d = this.d;
        if (d != null) {
            linkedHashMapW.put("primary reason score", new wc0(d.doubleValue()));
        }
        String str2 = this.e;
        if (str2 != null) {
            u.C(str2, "primary reason type", linkedHashMapW);
        }
        linkedHashMapW.put("suggestion location", new sz0(this.f.getAnalyticsValue()));
        linkedHashMapW.put("suggestion position", new jz0(this.g));
        Long l = this.h;
        if (l != null) {
            linkedHashMapW.put("user id", new jz0(l.longValue()));
        }
        gb0Var.b("community suggested entered display", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("CommunitySuggestedEnteredDisplay : ", sjk.e(new Pair("extra_reasons", this.a), new Pair("feed_position", Long.valueOf(this.b)), new Pair("primary_reason_label", this.c), new Pair("primary_reason_score", this.d), new Pair("primary_reason_type", this.e), new Pair("suggestion_location", this.f), new Pair("suggestion_position", Long.valueOf(this.g)), new Pair("user_id", this.h)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ib5)) {
            return false;
        }
        ib5 ib5Var = (ib5) obj;
        return Intrinsics.f(this.a, ib5Var.a) && this.b == ib5Var.b && Intrinsics.f(this.c, ib5Var.c) && Intrinsics.f(this.d, ib5Var.d) && Intrinsics.f(this.e, ib5Var.e) && this.f == ib5Var.f && this.g == ib5Var.g && Intrinsics.f(this.h, ib5Var.h);
    }

    public final int hashCode() {
        List list = this.a;
        int iB = u.b((list == null ? 0 : list.hashCode()) * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        Double d = this.d;
        int iHashCode2 = (iHashCode + (d == null ? 0 : d.hashCode())) * 31;
        String str2 = this.e;
        int iB2 = u.b((this.f.hashCode() + ((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31, 31, this.g);
        Long l = this.h;
        return iB2 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CommunitySuggestedEnteredDisplayEvent(extra_reasons=");
        sb.append(this.a);
        sb.append(", feed_position=");
        sb.append(this.b);
        sb.append(", primary_reason_label=");
        sb.append(this.c);
        sb.append(", primary_reason_score=");
        sb.append(this.d);
        sb.append(", primary_reason_type=");
        sb.append(this.e);
        sb.append(", suggestion_location=");
        sb.append(this.f);
        u.B(this.g, ", suggestion_position=", ", user_id=", sb);
        return h18.m(sb, this.h, ")");
    }
}
