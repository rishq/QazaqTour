package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class aaf implements sy0, xa0 {
    public final String a;
    public final String b;

    public aaf(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("location", new sz0(this.a));
        linkedHashMapW.put("sort method", new sz0(this.b));
        gb0Var.b("guide index sort menu viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("GuideIndexSortMenuViewed : ", sjk.e(new Pair("location", this.a), new Pair("sort_method", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aaf)) {
            return false;
        }
        aaf aafVar = (aaf) obj;
        return this.a.equals(aafVar.a) && this.b.equals(aafVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return u.k("GuideIndexSortMenuViewedEvent(location=", this.a, ", sort_method=", this.b, ")");
    }
}
