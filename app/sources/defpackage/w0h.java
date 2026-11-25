package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class w0h implements sy0, xa0 {
    public final boolean a;
    public final String b;
    public final yj0 c;

    public w0h(boolean z, String str, yj0 yj0Var) {
        yj0Var.getClass();
        this.a = z;
        this.b = str;
        this.c = yj0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("more", new gc0(this.a));
        linkedHashMapW.put("referral link", new sz0(this.b));
        linkedHashMapW.put("source", new sz0(this.c.getAnalyticsValue()));
        gb0Var.b("invite your friends clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("InviteYourFriendsClicked : ", sjk.e(new Pair("more", Boolean.valueOf(this.a)), new Pair("referral_link", this.b), new Pair("source", this.c)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w0h)) {
            return false;
        }
        w0h w0hVar = (w0h) obj;
        return this.a == w0hVar.a && this.b.equals(w0hVar.b) && this.c == w0hVar.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.a(Boolean.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        return "InviteYourFriendsClickedEvent(more=" + this.a + ", referral_link=" + this.b + ", source=" + this.c + ")";
    }
}
