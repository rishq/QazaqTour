package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qcf implements sy0, xa0 {
    public final gj0 a;
    public final String b;
    public final String c;
    public final long d;

    public qcf(gj0 gj0Var, String str, String str2, long j) {
        gj0Var.getClass();
        str.getClass();
        str2.getClass();
        this.a = gj0Var;
        this.b = str;
        this.c = str2;
        this.d = j;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("action type", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("guide id", new sz0(this.b));
        linkedHashMapW.put("trail id", new sz0(this.c));
        linkedHashMapW.put("trail index", new jz0(this.d));
        gb0Var.b("guide trail clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("GuideTrailClicked : ", sjk.e(new Pair("action_type", this.a), new Pair("guide_id", this.b), new Pair("trail_id", this.c), new Pair("trail_index", Long.valueOf(this.d))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qcf)) {
            return false;
        }
        qcf qcfVar = (qcf) obj;
        return this.a == qcfVar.a && Intrinsics.f(this.b, qcfVar.b) && Intrinsics.f(this.c, qcfVar.c) && this.d == qcfVar.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GuideTrailClickedEvent(action_type=");
        sb.append(this.a);
        sb.append(", guide_id=");
        sb.append(this.b);
        sb.append(", trail_id=");
        sh5.t(this.d, this.c, ", trail_index=", sb);
        sb.append(")");
        return sb.toString();
    }
}
