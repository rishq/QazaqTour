package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ui20 implements sy0, xa0 {
    public final qx0 a;

    public ui20(qx0 qx0Var) {
        this.a = qx0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        qx0 qx0Var = this.a;
        if (qx0Var != null) {
            linkedHashMapW.put("video location", new sz0(qx0Var.getAnalyticsValue()));
        }
        gb0Var.b("video upload button tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("VideoUploadButtonTapped : ", rjk.b(new Pair("video_location", this.a)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ui20) && this.a == ((ui20) obj).a;
    }

    public final int hashCode() {
        qx0 qx0Var = this.a;
        if (qx0Var == null) {
            return 0;
        }
        return qx0Var.hashCode();
    }

    public final String toString() {
        return "VideoUploadButtonTappedEvent(video_location=" + this.a + ")";
    }
}
