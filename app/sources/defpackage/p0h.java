package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class p0h implements sy0, xa0 {
    public final uj0 a;
    public final String b;
    public final ys0 c;

    public p0h(uj0 uj0Var, String str, ys0 ys0Var) {
        ys0Var.getClass();
        this.a = uj0Var;
        this.b = str;
        this.c = ys0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        uj0 uj0Var = this.a;
        if (uj0Var != null) {
            linkedHashMapW.put("location", new sz0(uj0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("raw channel", new sz0(this.b));
        linkedHashMapW.put("share method", new sz0(this.c.getAnalyticsValue()));
        gb0Var.b("invite friend share method clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("InviteFriendShareMethodClicked : ", sjk.e(new Pair("location", this.a), new Pair("mapped_channel", null), new Pair("raw_channel", this.b), new Pair("share_method", this.c)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p0h)) {
            return false;
        }
        p0h p0hVar = (p0h) obj;
        return this.a == p0hVar.a && this.b.equals(p0hVar.b) && this.c == p0hVar.c;
    }

    public final int hashCode() {
        uj0 uj0Var = this.a;
        return this.c.hashCode() + fbu.a((uj0Var == null ? 0 : uj0Var.hashCode()) * 961, 31, this.b);
    }

    public final String toString() {
        return "InviteFriendShareMethodClickedEvent(location=" + this.a + ", mapped_channel=null, raw_channel=" + this.b + ", share_method=" + this.c + ")";
    }
}
