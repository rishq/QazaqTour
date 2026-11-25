package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pj implements sy0, xa0 {
    public final qq0 a;
    public final String b;
    public final String c;

    public pj(qq0 qq0Var, String str, String str2) {
        qq0Var.getClass();
        str.getClass();
        this.a = qq0Var;
        this.b = str;
        this.c = str2;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("page exit", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("recording id", new sz0(this.b));
        String str = this.c;
        if (str != null) {
            u.C(str, "trail id", linkedHashMapW);
        }
        gb0Var.b("activity recap exit button tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ActivityRecapExitButtonTapped : ", sjk.e(new Pair("page_exit", this.a), new Pair("recording_id", this.b), new Pair("trail_id", this.c)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pj)) {
            return false;
        }
        pj pjVar = (pj) obj;
        return this.a == pjVar.a && Intrinsics.f(this.b, pjVar.b) && Intrinsics.f(this.c, pjVar.c);
    }

    public final int hashCode() {
        int iA = fbu.a(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        return iA + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ActivityRecapExitButtonTappedEvent(page_exit=");
        sb.append(this.a);
        sb.append(", recording_id=");
        sb.append(this.b);
        sb.append(", trail_id=");
        return u.p(sb, this.c, ")");
    }
}
