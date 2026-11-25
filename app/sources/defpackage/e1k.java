package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class e1k implements sy0, xa0 {
    public final long a;
    public final Boolean b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;

    public e1k(long j, Boolean bool, String str, String str2, String str3, String str4) {
        d6e.y(str, str2, str4);
        this.a = j;
        this.b = bool;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = str4;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("attempts", new jz0(this.a));
        linkedHashMapW.put("bundles", new gc0(true));
        linkedHashMapW.put("is reconciliation active", new gc0(this.b.booleanValue()));
        linkedHashMapW.put("map download attempt id", new sz0(this.c));
        linkedHashMapW.put("map download id", new sz0(this.d));
        linkedHashMapW.put("map id", new sz0(this.e));
        linkedHashMapW.put("map layer id", new sz0(this.f));
        gb0Var.b("map layer download reconciliation", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("MapLayerDownloadReconciliation : ", sjk.e(new Pair("attempts", Long.valueOf(this.a)), new Pair("bundles", Boolean.TRUE), new Pair("is_reconciliation_active", this.b), new Pair("map_download_attempt_id", this.c), new Pair("map_download_id", this.d), new Pair("map_id", this.e), new Pair("map_layer_id", this.f)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e1k)) {
            return false;
        }
        e1k e1kVar = (e1k) obj;
        return this.a == e1kVar.a && this.b.equals(e1kVar.b) && Intrinsics.f(this.c, e1kVar.c) && Intrinsics.f(this.d, e1kVar.d) && this.e.equals(e1kVar.e) && Intrinsics.f(this.f, e1kVar.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + fbu.a(fbu.a(fbu.a(cy3.c(this.b, jg3.b(Long.hashCode(this.a) * 31, 31, true), 31), 31, this.c), 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MapLayerDownloadReconciliationEvent(attempts=");
        sb.append(this.a);
        sb.append(", bundles=true, is_reconciliation_active=");
        sb.append(this.b);
        rr4.B(sb, ", map_download_attempt_id=", this.c, ", map_download_id=", this.d);
        rr4.B(sb, ", map_id=", this.e, ", map_layer_id=", this.f);
        sb.append(")");
        return sb.toString();
    }
}
