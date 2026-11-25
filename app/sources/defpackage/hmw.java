package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hmw implements sy0, xa0 {
    public final kh0 a;

    public hmw(kh0 kh0Var) {
        kh0Var.getClass();
        this.a = kh0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("download location", new sz0(this.a.getAnalyticsValue()));
        gb0Var.b("smart download see all tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("SmartDownloadSeeAllTapped : ", rjk.b(new Pair("download_location", this.a)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof hmw) && this.a == ((hmw) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SmartDownloadSeeAllTappedEvent(download_location=" + this.a + ")";
    }
}
