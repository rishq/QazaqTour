package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kgi implements sy0, xa0 {
    public final yr0 a;
    public final String b;
    public final Long c;

    public kgi(yr0 yr0Var, String str, Long l) {
        yr0Var.getClass();
        str.getClass();
        this.a = yr0Var;
        this.b = str;
        this.c = l;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("download location", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("list id", new sz0(this.b));
        linkedHashMapW.put("num items", new jz0(this.c.longValue()));
        gb0Var.b("list download tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ListDownloadTapped : ", sjk.e(new Pair("download_location", this.a), new Pair("list_id", this.b), new Pair("num_items", this.c)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kgi)) {
            return false;
        }
        kgi kgiVar = (kgi) obj;
        return this.a == kgiVar.a && Intrinsics.f(this.b, kgiVar.b) && this.c.equals(kgiVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.a(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ListDownloadTappedEvent(download_location=");
        sb.append(this.a);
        sb.append(", list_id=");
        sb.append(this.b);
        sb.append(", num_items=");
        return h18.m(sb, this.c, ")");
    }
}
