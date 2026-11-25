package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jb5 implements sy0, xa0 {
    public final long a;
    public final wf0 b;
    public final long c;
    public final Double d;

    public jb5(long j, wf0 wf0Var, long j2, Double d) {
        wf0Var.getClass();
        this.a = j;
        this.b = wf0Var;
        this.c = j2;
        this.d = d;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("feed position", new jz0(this.a));
        linkedHashMapW.put("suggestion location", new sz0(this.b.getAnalyticsValue()));
        linkedHashMapW.put("suggestion position", new jz0(this.c));
        linkedHashMapW.put("total display time", new wc0(this.d.doubleValue()));
        gb0Var.b("community suggested exited display", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("CommunitySuggestedExitedDisplay : ", sjk.e(new Pair("feed_position", Long.valueOf(this.a)), new Pair("suggestion_location", this.b), new Pair("suggestion_position", Long.valueOf(this.c)), new Pair("total_display_time", this.d)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jb5)) {
            return false;
        }
        jb5 jb5Var = (jb5) obj;
        return this.a == jb5Var.a && this.b == jb5Var.b && this.c == jb5Var.c && this.d.equals(jb5Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + u.b((this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31, 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CommunitySuggestedExitedDisplayEvent(feed_position=");
        sb.append(this.a);
        sb.append(", suggestion_location=");
        sb.append(this.b);
        u.B(this.c, ", suggestion_position=", ", total_display_time=", sb);
        sb.append(this.d);
        sb.append(")");
        return sb.toString();
    }
}
