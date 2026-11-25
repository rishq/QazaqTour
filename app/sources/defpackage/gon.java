package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gon implements sy0, xa0 {
    public final Long a;
    public final String b;

    public gon(Long l, String str) {
        str.getClass();
        this.a = l;
        this.b = str;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("probability", new jz0(this.a.longValue()));
        linkedHashMapW.put("specimen common name", new sz0(this.b));
        gb0Var.b("observation id results exited", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ObservationIDResultsExited : ", sjk.e(new Pair("probability", this.a), new Pair("specimen_common_name", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gon)) {
            return false;
        }
        gon gonVar = (gon) obj;
        return this.a.equals(gonVar.a) && Intrinsics.f(this.b, gonVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ObservationIDResultsExitedEvent(probability=" + this.a + ", specimen_common_name=" + this.b + ")";
    }
}
