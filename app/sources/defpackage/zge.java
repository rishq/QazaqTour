package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zge implements sy0, xa0 {
    public final md0 a;
    public final ws0 b;
    public final ys0 c;
    public final String d;

    public zge(md0 md0Var, ws0 ws0Var, ys0 ys0Var, String str) {
        this.a = md0Var;
        this.b = ws0Var;
        this.c = ys0Var;
        this.d = str;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        md0 md0Var = this.a;
        if (md0Var != null) {
            linkedHashMapW.put("failure reason", new sz0(md0Var.getAnalyticsValue()));
        }
        ws0 ws0Var = this.b;
        if (ws0Var != null) {
            linkedHashMapW.put("share target", new sz0(ws0Var.getAnalyticsValue()));
        }
        ys0 ys0Var = this.c;
        if (ys0Var != null) {
            linkedHashMapW.put("source", new sz0(ys0Var.getAnalyticsValue()));
        }
        String str = this.d;
        if (str != null) {
            u.C(str, "source id", linkedHashMapW);
        }
        gb0Var.b("generate share asset failure", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("GenerateShareAssetFailure : ", sjk.e(new Pair("failure_reason", this.a), new Pair("share_target", this.b), new Pair("source", this.c), new Pair("source_id", this.d)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zge)) {
            return false;
        }
        zge zgeVar = (zge) obj;
        return this.a == zgeVar.a && this.b == zgeVar.b && this.c == zgeVar.c && Intrinsics.f(this.d, zgeVar.d);
    }

    public final int hashCode() {
        md0 md0Var = this.a;
        int iHashCode = (md0Var == null ? 0 : md0Var.hashCode()) * 31;
        ws0 ws0Var = this.b;
        int iHashCode2 = (iHashCode + (ws0Var == null ? 0 : ws0Var.hashCode())) * 31;
        ys0 ys0Var = this.c;
        int iHashCode3 = (iHashCode2 + (ys0Var == null ? 0 : ys0Var.hashCode())) * 31;
        String str = this.d;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "GenerateShareAssetFailureEvent(failure_reason=" + this.a + ", share_target=" + this.b + ", source=" + this.c + ", source_id=" + this.d + ")";
    }
}
