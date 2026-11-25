package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qby implements sy0, xa0 {
    public final yu0 a;
    public final kl0 b;
    public final av0 c;
    public final String d;

    public qby(yu0 yu0Var, kl0 kl0Var, av0 av0Var, String str) {
        yu0Var.getClass();
        this.a = yu0Var;
        this.b = kl0Var;
        this.c = av0Var;
        this.d = str;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("action taken", new sz0(this.a.getAnalyticsValue()));
        kl0 kl0Var = this.b;
        if (kl0Var != null) {
            linkedHashMapW.put("map location", new sz0(kl0Var.getAnalyticsValue()));
        }
        av0 av0Var = this.c;
        if (av0Var != null) {
            linkedHashMapW.put("point type", new sz0(av0Var.getAnalyticsValue()));
        }
        String str = this.d;
        if (str != null) {
            u.C(str, "source id", linkedHashMapW);
        }
        gb0Var.b("tap anywhere menu tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("TapAnywhereMenuTapped : ", sjk.e(new Pair("action_taken", this.a), new Pair("map_location", this.b), new Pair("point_type", this.c), new Pair("source_id", this.d)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qby)) {
            return false;
        }
        qby qbyVar = (qby) obj;
        return this.a == qbyVar.a && this.b == qbyVar.b && this.c == qbyVar.c && Intrinsics.f(this.d, qbyVar.d);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        kl0 kl0Var = this.b;
        int iHashCode2 = (iHashCode + (kl0Var == null ? 0 : kl0Var.hashCode())) * 31;
        av0 av0Var = this.c;
        int iHashCode3 = (iHashCode2 + (av0Var == null ? 0 : av0Var.hashCode())) * 31;
        String str = this.d;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "TapAnywhereMenuTappedEvent(action_taken=" + this.a + ", map_location=" + this.b + ", point_type=" + this.c + ", source_id=" + this.d + ")";
    }
}
