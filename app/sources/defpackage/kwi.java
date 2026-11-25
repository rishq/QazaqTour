package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kwi implements sy0, xa0 {
    public final cd0 a;

    public kwi(cd0 cd0Var) {
        cd0Var.getClass();
        this.a = cd0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("activity status type", new sz0(this.a.getAnalyticsValue()));
        gb0Var.b("live share settings opened", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("LiveShareSettingsOpened : ", rjk.b(new Pair("activity_status_type", this.a)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof kwi) && this.a == ((kwi) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "LiveShareSettingsOpenedEvent(activity_status_type=" + this.a + ")";
    }
}
