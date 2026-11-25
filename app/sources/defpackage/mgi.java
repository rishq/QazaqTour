package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mgi implements sy0, xa0 {
    public final gk0 a;
    public final vei b;
    public final Long c;
    public final String d;
    public final ak0 e;
    public final Boolean f;
    public final String g;

    public mgi(gk0 gk0Var, vei veiVar, Long l, String str, ak0 ak0Var, Boolean bool, String str2) {
        gk0Var.getClass();
        str.getClass();
        ak0Var.getClass();
        this.a = gk0Var;
        this.b = veiVar;
        this.c = l;
        this.d = str;
        this.e = ak0Var;
        this.f = bool;
        this.g = str2;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("entry point", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("fields changed", new ez0(this.b));
        linkedHashMapW.put("item count", new jz0(this.c.longValue()));
        linkedHashMapW.put("list id", new sz0(this.d));
        linkedHashMapW.put("list type", new sz0(this.e.getAnalyticsValue()));
        linkedHashMapW.put("owned by user", new gc0(this.f.booleanValue()));
        String str = this.g;
        if (str != null) {
            u.C(str, "owner id", linkedHashMapW);
        }
        gb0Var.b("list edited", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ListEdited : ", sjk.e(new Pair("entry_point", this.a), new Pair("fields_changed", this.b), new Pair("item_count", this.c), new Pair("list_id", this.d), new Pair("list_type", this.e), new Pair("owned_by_user", this.f), new Pair("owner_id", this.g)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mgi)) {
            return false;
        }
        mgi mgiVar = (mgi) obj;
        return this.a == mgiVar.a && this.b.equals(mgiVar.b) && this.c.equals(mgiVar.c) && Intrinsics.f(this.d, mgiVar.d) && this.e == mgiVar.e && this.f.equals(mgiVar.f) && Intrinsics.f(this.g, mgiVar.g);
    }

    public final int hashCode() {
        int iC = cy3.c(this.f, (this.e.hashCode() + fbu.a(coi.e(this.c, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31), 31, this.d)) * 31, 31);
        String str = this.g;
        return iC + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ListEditedEvent(entry_point=");
        sb.append(this.a);
        sb.append(", fields_changed=");
        sb.append(this.b);
        sb.append(", item_count=");
        h18.s(sb, this.c, ", list_id=", this.d, ", list_type=");
        sb.append(this.e);
        sb.append(", owned_by_user=");
        sb.append(this.f);
        sb.append(", owner_id=");
        return u.p(sb, this.g, ")");
    }
}
