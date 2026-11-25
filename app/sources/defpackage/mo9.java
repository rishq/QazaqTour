package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mo9 implements sy0, xa0 {
    public final mh0 a;

    public mo9(mh0 mh0Var) {
        mh0Var.getClass();
        this.a = mh0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("to view", new sz0(this.a.getAnalyticsValue()));
        gb0Var.b("download view toggled", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("DownloadViewToggled : ", rjk.b(new Pair("to_view", this.a)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof mo9) && this.a == ((mo9) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "DownloadViewToggledEvent(to_view=" + this.a + ")";
    }
}
