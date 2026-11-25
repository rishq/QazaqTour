package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ahe implements sy0, xa0 {
    public final ws0 a;
    public final ys0 b;
    public final String c;

    public ahe(ws0 ws0Var, ys0 ys0Var, String str) {
        this.a = ws0Var;
        this.b = ys0Var;
        this.c = str;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        ws0 ws0Var = this.a;
        if (ws0Var != null) {
            linkedHashMapW.put("share target", new sz0(ws0Var.getAnalyticsValue()));
        }
        ys0 ys0Var = this.b;
        if (ys0Var != null) {
            linkedHashMapW.put("source", new sz0(ys0Var.getAnalyticsValue()));
        }
        String str = this.c;
        if (str != null) {
            u.C(str, "source id", linkedHashMapW);
        }
        gb0Var.b("generate share asset initiated", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("GenerateShareAssetInitiated : ", sjk.e(new Pair("share_target", this.a), new Pair("source", this.b), new Pair("source_id", this.c)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ahe)) {
            return false;
        }
        ahe aheVar = (ahe) obj;
        return this.a == aheVar.a && this.b == aheVar.b && Intrinsics.f(this.c, aheVar.c);
    }

    public final int hashCode() {
        ws0 ws0Var = this.a;
        int iHashCode = (ws0Var == null ? 0 : ws0Var.hashCode()) * 31;
        ys0 ys0Var = this.b;
        int iHashCode2 = (iHashCode + (ys0Var == null ? 0 : ys0Var.hashCode())) * 31;
        String str = this.c;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GenerateShareAssetInitiatedEvent(share_target=");
        sb.append(this.a);
        sb.append(", source=");
        sb.append(this.b);
        sb.append(", source_id=");
        return u.p(sb, this.c, ")");
    }
}
