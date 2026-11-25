package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pu6 implements sy0, xa0 {
    public final ck0 a;

    public pu6(ck0 ck0Var) {
        ck0Var.getClass();
        this.a = ck0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("list creation screen", new sz0(this.a.getAnalyticsValue()));
        gb0Var.b("create new list clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("CreateNewListClicked : ", rjk.b(new Pair("list_creation_screen", this.a)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof pu6) && this.a == ((pu6) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "CreateNewListClickedEvent(list_creation_screen=" + this.a + ")";
    }
}
