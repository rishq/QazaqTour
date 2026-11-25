package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class s6y implements sy0, xa0 {
    public final String a;
    public final boolean b;
    public final ku0 c;

    public s6y(String str, boolean z, ku0 ku0Var) {
        ku0Var.getClass();
        this.a = str;
        this.b = z;
        this.c = ku0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        String str = this.a;
        if (str != null) {
            u.C(str, "activity id", linkedHashMapW);
        }
        linkedHashMapW.put("owned by user", new gc0(this.b));
        linkedHashMapW.put("tagalong cta", new sz0(this.c.getAnalyticsValue()));
        gb0Var.b("tagalong activity details page button tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("TagalongActivityDetailsPageButtonTapped : ", sjk.e(new Pair("activity_id", this.a), new Pair("owned_by_user", Boolean.valueOf(this.b)), new Pair("tagalong_cta", this.c)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s6y)) {
            return false;
        }
        s6y s6yVar = (s6y) obj;
        return Intrinsics.f(this.a, s6yVar.a) && this.b == s6yVar.b && this.c == s6yVar.c;
    }

    public final int hashCode() {
        String str = this.a;
        return this.c.hashCode() + jg3.b((str == null ? 0 : str.hashCode()) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbR = sh5.r(this.b, "TagalongActivityDetailsPageButtonTappedEvent(activity_id=", this.a, ", owned_by_user=", ", tagalong_cta=");
        sbR.append(this.c);
        sbR.append(")");
        return sbR.toString();
    }
}
