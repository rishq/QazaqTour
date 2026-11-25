package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cn9 implements sy0, xa0 {
    public final String a;
    public final ih0 b;
    public final mh0 c;

    public cn9(String str, ih0 ih0Var, mh0 mh0Var) {
        str.getClass();
        ih0Var.getClass();
        mh0Var.getClass();
        this.a = str;
        this.b = ih0Var;
        this.c = mh0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("download count", new sz0(this.a));
        linkedHashMapW.put("entity type", new sz0(this.b.getAnalyticsValue()));
        linkedHashMapW.put("view type", new sz0(this.c.getAnalyticsValue()));
        gb0Var.b("download section viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("DownloadSectionViewed : ", sjk.e(new Pair("download_count", this.a), new Pair("entity_type", this.b), new Pair("view_type", this.c)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cn9)) {
            return false;
        }
        cn9 cn9Var = (cn9) obj;
        return Intrinsics.f(this.a, cn9Var.a) && this.b == cn9Var.b && this.c == cn9Var.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "DownloadSectionViewedEvent(download_count=" + this.a + ", entity_type=" + this.b + ", view_type=" + this.c + ")";
    }
}
