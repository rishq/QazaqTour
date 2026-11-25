package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class zaw implements sy0, xa0 {
    public final boolean a;
    public final ct0 b;
    public final byte c;

    /* JADX WARN: Type inference failed for: r1v1, types: [byte, int] */
    public zaw(boolean z, ct0 ct0Var, long j) {
        ct0Var.getClass();
        this.a = z;
        this.b = ct0Var;
        this.c = (int) j;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("is valid entry", new gc0(this.a));
        linkedHashMapW.put("sign up flow screen name", new sz0(this.b.getAnalyticsValue()));
        linkedHashMapW.put("signup flow step number", new jz0(this.c));
        gb0Var.b("sign up flow next button tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("SignUpFlowNextButtonTapped : ", sjk.e(new Pair("is_valid_entry", Boolean.valueOf(this.a)), new Pair("signup_flow_screen_name", this.b), new Pair("signup_flow_step_number", Long.valueOf(this.c))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zaw)) {
            return false;
        }
        zaw zawVar = (zaw) obj;
        return this.a == zawVar.a && this.b == zawVar.b && ((long) this.c) == ((long) zawVar.c);
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + ((this.b.hashCode() + (Boolean.hashCode(this.a) * 31)) * 31);
    }

    public final String toString() {
        long j = this.c;
        StringBuilder sb = new StringBuilder("SignUpFlowNextButtonTappedEvent(is_valid_entry=");
        sb.append(this.a);
        sb.append(", signup_flow_screen_name=");
        sb.append(this.b);
        sb.append(", signup_flow_step_number=");
        return d6e.r(sb, ")", j);
    }
}
