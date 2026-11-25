package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class z55 implements sy0, xa0 {
    public final long a;
    public final long b;

    public z55(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("carousel position", new jz0(this.a));
        linkedHashMapW.put("feed position", new jz0(this.b));
        gb0Var.b("community feed carousel facebook clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("CommunityFeedCarouselFacebookClicked : ", sjk.e(new Pair("carousel_position", Long.valueOf(this.a)), new Pair("feed_position", Long.valueOf(this.b))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z55)) {
            return false;
        }
        z55 z55Var = (z55) obj;
        return this.a == z55Var.a && this.b == z55Var.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return d6e.r(fbu.p(this.a, "CommunityFeedCarouselFacebookClickedEvent(carousel_position=", ", feed_position="), ")", this.b);
    }
}
