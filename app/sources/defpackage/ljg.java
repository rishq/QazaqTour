package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ljg implements sy0, xa0 {
    public final ag0 a;
    public final long b;
    public final yp0 c;
    public final ag0 d;
    public final ag0 e;

    public ljg(ag0 ag0Var, long j, yp0 yp0Var, ag0 ag0Var2, ag0 ag0Var3) {
        ag0Var.getClass();
        yp0Var.getClass();
        ag0Var2.getClass();
        ag0Var3.getClass();
        this.a = ag0Var;
        this.b = j;
        this.c = yp0Var;
        this.d = ag0Var2;
        this.e = ag0Var3;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("content default setting", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("content id", new jz0(this.b));
        linkedHashMapW.put("content type", new sz0(this.c.getAnalyticsValue()));
        linkedHashMapW.put("new status", new sz0(this.d.getAnalyticsValue()));
        linkedHashMapW.put("old status", new sz0(this.e.getAnalyticsValue()));
        gb0Var.b("individual content privacy changed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("IndividualContentPrivacyChanged : ", sjk.e(new Pair("content_default_setting", this.a), new Pair("content_id", Long.valueOf(this.b)), new Pair("content_type", this.c), new Pair("new_status", this.d), new Pair("old_status", this.e)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ljg)) {
            return false;
        }
        ljg ljgVar = (ljg) obj;
        return this.a == ljgVar.a && this.b == ljgVar.b && this.c == ljgVar.c && this.d == ljgVar.d && this.e == ljgVar.e;
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + u.b(this.a.hashCode() * 31, 31, this.b)) * 31)) * 31);
    }

    public final String toString() {
        return "IndividualContentPrivacyChangedEvent(content_default_setting=" + this.a + ", content_id=" + this.b + ", content_type=" + this.c + ", new_status=" + this.d + ", old_status=" + this.e + ")";
    }
}
