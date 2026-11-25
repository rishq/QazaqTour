package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class z9f implements sy0, xa0 {
    public final String a;
    public final String b;
    public final String c;

    public z9f(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("current sort", new sz0(this.a));
        linkedHashMapW.put("location", new sz0(this.b));
        linkedHashMapW.put("previous sort", new sz0(this.c));
        gb0Var.b("guide index sort changed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("GuideIndexSortChanged : ", sjk.e(new Pair("current_sort", this.a), new Pair("location", this.b), new Pair("previous_sort", this.c)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z9f)) {
            return false;
        }
        z9f z9fVar = (z9f) obj;
        return this.a.equals(z9fVar.a) && this.b.equals(z9fVar.b) && this.c.equals(z9fVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.a(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return u.p(rr4.w("GuideIndexSortChangedEvent(current_sort=", this.a, ", location=", this.b, ", previous_sort="), this.c, ")");
    }
}
