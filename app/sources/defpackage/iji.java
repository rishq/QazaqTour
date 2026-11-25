package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class iji implements sy0, xa0 {
    public final String a;
    public final ak0 b;

    public iji(String str, ak0 ak0Var) {
        this.a = str;
        this.b = ak0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("list item type", new sz0(this.a));
        ak0 ak0Var = this.b;
        if (ak0Var != null) {
            linkedHashMapW.put("list type", new sz0(ak0Var.getAnalyticsValue()));
        }
        gb0Var.b("list item removed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ListItemRemoved : ", sjk.e(new Pair("list_id", null), new Pair("list_item_type", this.a), new Pair("list_type", this.b), new Pair("map_id", null), new Pair("trail_id", null)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iji)) {
            return false;
        }
        iji ijiVar = (iji) obj;
        return this.a.equals(ijiVar.a) && this.b == ijiVar.b;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        ak0 ak0Var = this.b;
        return (iHashCode + (ak0Var == null ? 0 : ak0Var.hashCode())) * 961;
    }

    public final String toString() {
        return "ListItemRemovedEvent(list_id=null, list_item_type=" + this.a + ", list_type=" + this.b + ", map_id=null, trail_id=null)";
    }
}
