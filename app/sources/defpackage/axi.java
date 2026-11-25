package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class axi implements sy0, xa0 {
    public final cd0 a;
    public final boolean b;
    public final sk0 c;
    public final boolean d;

    public axi(cd0 cd0Var, boolean z, sk0 sk0Var, boolean z2) {
        cd0Var.getClass();
        sk0Var.getClass();
        this.a = cd0Var;
        this.b = z;
        this.c = sk0Var;
        this.d = z2;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("activity status type", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("live share enabled", new gc0(this.b));
        linkedHashMapW.put("live share icon type", new sz0(this.c.getAnalyticsValue()));
        linkedHashMapW.put("live share in reception", new gc0(this.d));
        gb0Var.b("live share tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("LiveShareTapped : ", sjk.e(new Pair("activity_status_type", this.a), new Pair("live_share_enabled", Boolean.valueOf(this.b)), new Pair("live_share_icon_type", this.c), new Pair("live_share_in_reception", Boolean.valueOf(this.d))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof axi)) {
            return false;
        }
        axi axiVar = (axi) obj;
        return this.a == axiVar.a && this.b == axiVar.b && this.c == axiVar.c && this.d == axiVar.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + ((this.c.hashCode() + jg3.b(this.a.hashCode() * 31, 31, this.b)) * 31);
    }

    public final String toString() {
        return "LiveShareTappedEvent(activity_status_type=" + this.a + ", live_share_enabled=" + this.b + ", live_share_icon_type=" + this.c + ", live_share_in_reception=" + this.d + ")";
    }
}
