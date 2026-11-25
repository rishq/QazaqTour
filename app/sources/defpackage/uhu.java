package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class uhu implements sy0, xa0 {
    public final long a;
    public final ik0 b;
    public final long c;
    public final ol0 d;

    public uhu(long j, ik0 ik0Var, long j2, ol0 ol0Var) {
        ik0Var.getClass();
        ol0Var.getClass();
        this.a = j;
        this.b = ik0Var;
        this.c = j2;
        this.d = ol0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("list id", new jz0(this.a));
        linkedHashMapW.put("list type", new sz0(this.b.getAnalyticsValue()));
        linkedHashMapW.put("map id", new jz0(this.c));
        linkedHashMapW.put("map type", new sz0(this.d.getAnalyticsValue()));
        gb0Var.b("save list selected", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("SaveListSelected : ", sjk.e(new Pair("list_id", Long.valueOf(this.a)), new Pair("list_type", this.b), new Pair("map_id", Long.valueOf(this.c)), new Pair("map_type", this.d)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uhu)) {
            return false;
        }
        uhu uhuVar = (uhu) obj;
        return this.a == uhuVar.a && this.b == uhuVar.b && this.c == uhuVar.c && this.d == uhuVar.d;
    }

    public final int hashCode() {
        return this.d.hashCode() + u.b((this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31, 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SaveListSelectedEvent(list_id=");
        sb.append(this.a);
        sb.append(", list_type=");
        sb.append(this.b);
        u.B(this.c, ", map_id=", ", map_type=", sb);
        sb.append(this.d);
        sb.append(")");
        return sb.toString();
    }
}
