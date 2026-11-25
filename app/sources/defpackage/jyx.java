package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jyx implements sy0, xa0 {
    public final Long a;
    public final kd0 b;
    public final String c;
    public final String d;
    public final ArrayList e;
    public final Long f;
    public final ArrayList g;
    public final iu0 h;
    public final qn0 i;
    public final ArrayList j;
    public final Long k;
    public final Long l;
    public final Long m;
    public final String n;

    public jyx(Long l, kd0 kd0Var, String str, String str2, ArrayList arrayList, Long l2, ArrayList arrayList2, iu0 iu0Var, qn0 qn0Var, ArrayList arrayList3, Long l3, Long l4, Long l5, String str3) {
        this.a = l;
        this.b = kd0Var;
        this.c = str;
        this.d = str2;
        this.e = arrayList;
        this.f = l2;
        this.g = arrayList2;
        this.h = iu0Var;
        this.i = qn0Var;
        this.j = arrayList3;
        this.k = l3;
        this.l = l4;
        this.m = l5;
        this.n = str3;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("active sync time ms", new jz0(this.a.longValue()));
        kd0 kd0Var = this.b;
        if (kd0Var != null) {
            linkedHashMapW.put("app state", new sz0(kd0Var.getAnalyticsValue()));
        }
        String str = this.c;
        if (str != null) {
            u.C(str, "batch id", linkedHashMapW);
        }
        String str2 = this.d;
        if (str2 != null) {
            u.C(str2, "batch name", linkedHashMapW);
        }
        rr4.D(this.e, linkedHashMapW, "failed tasks");
        linkedHashMapW.put("failed tasks count", new jz0(this.f.longValue()));
        rr4.D(this.g, linkedHashMapW, "failure reasons");
        iu0 iu0Var = this.h;
        if (iu0Var != null) {
            linkedHashMapW.put("finish state", new sz0(iu0Var.getAnalyticsValue()));
        }
        qn0 qn0Var = this.i;
        if (qn0Var != null) {
            linkedHashMapW.put("network type", new sz0(qn0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("sample percent", new wc0(0.1d));
        linkedHashMapW.put("tasks invoked", new ez0(this.j));
        linkedHashMapW.put("tasks invoked count", new jz0(this.k.longValue()));
        linkedHashMapW.put("total bytes transferred", new jz0(this.l.longValue()));
        Long l = this.m;
        if (l != null) {
            linkedHashMapW.put("total sync time ms", new jz0(l.longValue()));
        }
        String str3 = this.n;
        if (str3 != null) {
            u.C(str3, "trigger", linkedHashMapW);
        }
        gb0Var.b("sync batch ended", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("SyncBatchEnded : ", sjk.e(new Pair("active_sync_time_ms", this.a), new Pair("app_state", this.b), new Pair("batch_id", this.c), new Pair("batch_name", this.d), new Pair("failed_tasks", this.e), new Pair("failed_tasks_count", this.f), new Pair("failure_reasons", this.g), new Pair("finish_state", this.h), new Pair("network_type", this.i), new Pair("sample_percent", Double.valueOf(0.1d)), new Pair("tasks_invoked", this.j), new Pair("tasks_invoked_count", this.k), new Pair("total_bytes_transferred", this.l), new Pair("total_sync_time_ms", this.m), new Pair("trigger", this.n)));
    }

    public final boolean equals(Object obj) {
        Object objValueOf = Double.valueOf(0.1d);
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jyx)) {
            return false;
        }
        jyx jyxVar = (jyx) obj;
        return this.a.equals(jyxVar.a) && this.b == jyxVar.b && Intrinsics.f(this.c, jyxVar.c) && Intrinsics.f(this.d, jyxVar.d) && this.e.equals(jyxVar.e) && this.f.equals(jyxVar.f) && this.g.equals(jyxVar.g) && this.h == jyxVar.h && this.i == jyxVar.i && objValueOf.equals(objValueOf) && this.j.equals(jyxVar.j) && this.k.equals(jyxVar.k) && this.l.equals(jyxVar.l) && Intrinsics.f(this.m, jyxVar.m) && Intrinsics.f(this.n, jyxVar.n);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        kd0 kd0Var = this.b;
        int iHashCode2 = (iHashCode + (kd0Var == null ? 0 : kd0Var.hashCode())) * 31;
        String str = this.c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iC = jwo.c(this.g, coi.e(this.f, jwo.c(this.e, (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31, 31), 31), 31);
        iu0 iu0Var = this.h;
        int iHashCode4 = (iC + (iu0Var == null ? 0 : iu0Var.hashCode())) * 31;
        qn0 qn0Var = this.i;
        int iE = coi.e(this.l, coi.e(this.k, jwo.c(this.j, (Double.valueOf(0.1d).hashCode() + ((iHashCode4 + (qn0Var == null ? 0 : qn0Var.hashCode())) * 31)) * 31, 31), 31), 31);
        Long l = this.m;
        int iHashCode5 = (iE + (l == null ? 0 : l.hashCode())) * 31;
        String str3 = this.n;
        return iHashCode5 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        Double dValueOf = Double.valueOf(0.1d);
        StringBuilder sb = new StringBuilder("SyncBatchEndedEvent(active_sync_time_ms=");
        sb.append(this.a);
        sb.append(", app_state=");
        sb.append(this.b);
        sb.append(", batch_id=");
        rr4.B(sb, this.c, ", batch_name=", this.d, ", failed_tasks=");
        sb.append(this.e);
        sb.append(", failed_tasks_count=");
        sb.append(this.f);
        sb.append(", failure_reasons=");
        sb.append(this.g);
        sb.append(", finish_state=");
        sb.append(this.h);
        sb.append(", network_type=");
        sb.append(this.i);
        sb.append(", sample_percent=");
        sb.append(dValueOf);
        sb.append(", tasks_invoked=");
        sb.append(this.j);
        sb.append(", tasks_invoked_count=");
        sb.append(this.k);
        sb.append(", total_bytes_transferred=");
        coi.t(sb, this.l, ", total_sync_time_ms=", this.m, ", trigger=");
        return u.p(sb, this.n, ")");
    }
}
