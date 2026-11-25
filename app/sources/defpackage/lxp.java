package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lxp implements sy0, xa0 {
    public final boolean a;
    public final iq0 b;
    public final kq0 c;
    public final long d;

    public lxp(boolean z, iq0 iq0Var, kq0 kq0Var, long j) {
        iq0Var.getClass();
        kq0Var.getClass();
        this.a = z;
        this.b = iq0Var;
        this.c = kq0Var;
        this.d = j;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("previously opted out", new gc0(this.a));
        linkedHashMapW.put("prompt trigger", new sz0(this.b.getAnalyticsValue()));
        linkedHashMapW.put("prompt type", new sz0(this.c.getAnalyticsValue()));
        linkedHashMapW.put("times viewed", new jz0(this.d));
        gb0Var.b("permissions prompt shown", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("PermissionsPromptShown : ", sjk.e(new Pair("previously_opted_out", Boolean.valueOf(this.a)), new Pair("prompt_trigger", this.b), new Pair("prompt_type", this.c), new Pair("times_viewed", Long.valueOf(this.d))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lxp)) {
            return false;
        }
        lxp lxpVar = (lxp) obj;
        return this.a == lxpVar.a && this.b == lxpVar.b && this.c == lxpVar.c && this.d == lxpVar.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + ((this.c.hashCode() + ((this.b.hashCode() + (Boolean.hashCode(this.a) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "PermissionsPromptShownEvent(previously_opted_out=" + this.a + ", prompt_trigger=" + this.b + ", prompt_type=" + this.c + ", times_viewed=" + this.d + ")";
    }
}
