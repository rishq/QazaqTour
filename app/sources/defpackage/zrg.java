package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zrg implements sy0, xa0 {
    public final Long a;
    public final String b;
    public final ae0 c;
    public final String d;

    public zrg(Long l, String str, ae0 ae0Var, String str2) {
        ae0Var.getClass();
        this.a = l;
        this.b = str;
        this.c = ae0Var;
        this.d = str2;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("carousel index", new jz0(this.a.longValue()));
        linkedHashMapW.put("inspirational list type", new sz0(this.b));
        linkedHashMapW.put("location", new sz0(this.c.getAnalyticsValue()));
        u.C(this.d, "page slug", linkedHashMapW);
        gb0Var.b("inspirational list clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("InspirationalListClicked : ", sjk.e(new Pair("carousel_index", this.a), new Pair("carousel_length", null), new Pair("description", null), new Pair("inspirational_list_type", this.b), new Pair("location", this.c), new Pair("page_slug", this.d)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zrg)) {
            return false;
        }
        zrg zrgVar = (zrg) obj;
        return this.a.equals(zrgVar.a) && this.b.equals(zrgVar.b) && this.c == zrgVar.c && this.d.equals(zrgVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + fbu.a(this.a.hashCode() * 29791, 31, this.b)) * 31);
    }

    public final String toString() {
        StringBuilder sbG = hza.g("InspirationalListClickedEvent(carousel_index=", this.a, ", carousel_length=null, description=null, inspirational_list_type=", this.b, ", location=");
        sbG.append(this.c);
        sbG.append(", page_slug=");
        sbG.append(this.d);
        sbG.append(")");
        return sbG.toString();
    }
}
