package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yl8 implements sy0, xa0 {
    public final yp0 a;
    public final ag0 b;
    public final ag0 c;

    public yl8(yp0 yp0Var, ag0 ag0Var, ag0 ag0Var2) {
        yp0Var.getClass();
        ag0Var.getClass();
        ag0Var2.getClass();
        this.a = yp0Var;
        this.b = ag0Var;
        this.c = ag0Var2;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("content type", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("new status", new sz0(this.b.getAnalyticsValue()));
        linkedHashMapW.put("old status", new sz0(this.c.getAnalyticsValue()));
        gb0Var.b("default content privacy changed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("DefaultContentPrivacyChanged : ", sjk.e(new Pair("content_type", this.a), new Pair("new_status", this.b), new Pair("old_status", this.c)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yl8)) {
            return false;
        }
        yl8 yl8Var = (yl8) obj;
        return this.a == yl8Var.a && this.b == yl8Var.b && this.c == yl8Var.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "DefaultContentPrivacyChangedEvent(content_type=" + this.a + ", new_status=" + this.b + ", old_status=" + this.c + ")";
    }
}
