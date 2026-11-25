package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class a8y implements sy0, xa0 {
    public final String a;
    public final gp0 b;

    public a8y(String str, gp0 gp0Var) {
        gp0Var.getClass();
        this.a = str;
        this.b = gp0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("activity id", new sz0(this.a));
        linkedHashMapW.put("pet sheet state", new sz0(this.b.getAnalyticsValue()));
        gb0Var.b("tagalong pet sheet viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("TagalongPetSheetViewed : ", sjk.e(new Pair("activity_id", this.a), new Pair("pet_sheet_state", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a8y)) {
            return false;
        }
        a8y a8yVar = (a8y) obj;
        return this.a.equals(a8yVar.a) && this.b == a8yVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "TagalongPetSheetViewedEvent(activity_id=" + this.a + ", pet_sheet_state=" + this.b + ")";
    }
}
