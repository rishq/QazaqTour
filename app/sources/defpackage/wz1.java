package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wz1 implements sy0, xa0 {
    public final ci0 a;

    public wz1(ci0 ci0Var) {
        ci0Var.getClass();
        this.a = ci0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("location", new sz0(this.a.getAnalyticsValue()));
        gb0Var.b("area download button tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("AreaDownloadButtonTapped : ", rjk.b(new Pair("location", this.a)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof wz1) && this.a == ((wz1) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "AreaDownloadButtonTappedEvent(location=" + this.a + ")";
    }
}
