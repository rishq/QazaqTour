package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xk implements sy0, xa0 {
    public final ad0 a;
    public final String b;
    public final ad0 c;

    public xk(ad0 ad0Var, String str, ad0 ad0Var2) {
        ad0Var.getClass();
        str.getClass();
        ad0Var2.getClass();
        this.a = ad0Var;
        this.b = str;
        this.c = ad0Var2;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("from layout", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("recording id", new sz0(this.b));
        linkedHashMapW.put("to layout", new sz0(this.c.getAnalyticsValue()));
        gb0Var.b("activity share layout toggled", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ActivityShareLayoutToggled : ", sjk.e(new Pair("from_layout", this.a), new Pair("recording_id", this.b), new Pair("to_layout", this.c)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xk)) {
            return false;
        }
        xk xkVar = (xk) obj;
        return this.a == xkVar.a && Intrinsics.f(this.b, xkVar.b) && this.c == xkVar.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.a(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return "ActivityShareLayoutToggledEvent(from_layout=" + this.a + ", recording_id=" + this.b + ", to_layout=" + this.c + ")";
    }
}
