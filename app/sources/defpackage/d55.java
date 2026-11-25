package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class d55 implements sy0, xa0 {
    public final long a;
    public final long b;
    public final long c;

    public d55(long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("carousel position", new jz0(this.a));
        linkedHashMapW.put("suggestion position", new jz0(this.b));
        linkedHashMapW.put("suggestion user id", new jz0(this.c));
        gb0Var.b("community carousel suggestion removed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("CommunityCarouselSuggestionRemoved : ", sjk.e(new Pair("carousel_position", Long.valueOf(this.a)), new Pair("suggestion_position", Long.valueOf(this.b)), new Pair("suggestion_user_id", Long.valueOf(this.c))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d55)) {
            return false;
        }
        d55 d55Var = (d55) obj;
        return this.a == d55Var.a && this.b == d55Var.b && this.c == d55Var.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + u.b(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "CommunityCarouselSuggestionRemovedEvent(carousel_position=", ", suggestion_position=");
        sbP.append(this.b);
        return hza.c(this.c, ", suggestion_user_id=", ")", sbP);
    }
}
