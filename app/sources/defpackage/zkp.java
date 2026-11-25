package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zkp implements sy0, xa0 {
    public final String a;
    public final Boolean b;

    public zkp(String str, Boolean bool) {
        str.getClass();
        this.a = str;
        this.b = bool;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("park id", new sz0(this.a));
        linkedHashMapW.put("stamp claimed", new gc0(this.b.booleanValue()));
        gb0Var.b("park stamp tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ParkStampTapped : ", sjk.e(new Pair("location", null), new Pair(mcp.ParkIdAttributeKey, this.a), new Pair("stamp_claimed", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zkp)) {
            return false;
        }
        zkp zkpVar = (zkp) obj;
        return Intrinsics.f(this.a, zkpVar.a) && this.b.equals(zkpVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ParkStampTappedEvent(location=null, park_id=" + this.a + ", stamp_claimed=" + this.b + ")";
    }
}
