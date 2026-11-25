package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class znn implements sy0, xa0 {
    public final id0 a;
    public final Long b;
    public final String c;
    public final Long d;
    public final String e;

    public znn(id0 id0Var, Long l, String str, Long l2, String str2) {
        str.getClass();
        str2.getClass();
        this.a = id0Var;
        this.b = l;
        this.c = str;
        this.d = l2;
        this.e = str2;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        id0 id0Var = this.a;
        if (id0Var != null) {
            linkedHashMapW.put("alternate location", new sz0(id0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("alternate probability score", new jz0(this.b.longValue()));
        linkedHashMapW.put("alternate specimen common name", new sz0(this.c));
        linkedHashMapW.put("result page probability score", new jz0(this.d.longValue()));
        linkedHashMapW.put("result page specimen common name", new sz0(this.e));
        gb0Var.b("observation id alternate selected", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ObservationIDAlternateSelected : ", sjk.e(new Pair("alternate_location", this.a), new Pair("alternate_probability_score", this.b), new Pair("alternate_specimen_common_name", this.c), new Pair("result_page_probability_score", this.d), new Pair("result_page_specimen_common_name", this.e)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof znn)) {
            return false;
        }
        znn znnVar = (znn) obj;
        return this.a == znnVar.a && this.b.equals(znnVar.b) && Intrinsics.f(this.c, znnVar.c) && this.d.equals(znnVar.d) && Intrinsics.f(this.e, znnVar.e);
    }

    public final int hashCode() {
        id0 id0Var = this.a;
        return this.e.hashCode() + coi.e(this.d, fbu.a(coi.e(this.b, (id0Var == null ? 0 : id0Var.hashCode()) * 31, 31), 31, this.c), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ObservationIDAlternateSelectedEvent(alternate_location=");
        sb.append(this.a);
        sb.append(", alternate_probability_score=");
        sb.append(this.b);
        sb.append(", alternate_specimen_common_name=");
        sb.append(this.c);
        sb.append(", result_page_probability_score=");
        sb.append(this.d);
        sb.append(", result_page_specimen_common_name=");
        return u.p(sb, this.e, ")");
    }
}
