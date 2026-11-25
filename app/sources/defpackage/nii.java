package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nii implements sy0, xa0 {
    public final long a;
    public final ol0 b;
    public final ik0 c;
    public final long d;
    public final ol0 e;

    public nii(long j, ol0 ol0Var, ik0 ik0Var, long j2, ol0 ol0Var2) {
        ol0Var.getClass();
        ik0Var.getClass();
        ol0Var2.getClass();
        this.a = j;
        this.b = ol0Var;
        this.c = ik0Var;
        this.d = j2;
        this.e = ol0Var2;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("list id", new jz0(this.a));
        linkedHashMapW.put("list item type", new sz0(this.b.getAnalyticsValue()));
        linkedHashMapW.put("list type", new sz0(this.c.getAnalyticsValue()));
        linkedHashMapW.put("map id", new jz0(this.d));
        linkedHashMapW.put("map type", new sz0(this.e.getAnalyticsValue()));
        gb0Var.b("list item added", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ListItemAdded : ", sjk.e(new Pair("list_id", Long.valueOf(this.a)), new Pair("list_item_type", this.b), new Pair("list_type", this.c), new Pair("map_id", Long.valueOf(this.d)), new Pair("map_type", this.e)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nii)) {
            return false;
        }
        nii niiVar = (nii) obj;
        return this.a == niiVar.a && this.b == niiVar.b && this.c == niiVar.c && this.d == niiVar.d && this.e == niiVar.e;
    }

    public final int hashCode() {
        return this.e.hashCode() + u.b((this.c.hashCode() + ((this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31)) * 31, 31, this.d);
    }

    public final String toString() {
        return "ListItemAddedEvent(list_id=" + this.a + ", list_item_type=" + this.b + ", list_type=" + this.c + ", map_id=" + this.d + ", map_type=" + this.e + ")";
    }
}
