package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class c2w implements sy0, xa0 {
    public final long a;
    public final String b;
    public final ys0 c;

    public c2w(long j, String str, ys0 ys0Var) {
        str.getClass();
        ys0Var.getClass();
        this.a = j;
        this.b = str;
        this.c = ys0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("duration", new jz0(this.a));
        linkedHashMapW.put("result", new sz0(this.b));
        linkedHashMapW.put("source", new sz0(this.c.getAnalyticsValue()));
        gb0Var.b("share preparation complete", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("SharePreparationComplete : ", sjk.e(new Pair("duration", Long.valueOf(this.a)), new Pair("result", this.b), new Pair("source", this.c)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c2w)) {
            return false;
        }
        c2w c2wVar = (c2w) obj;
        return this.a == c2wVar.a && Intrinsics.f(this.b, c2wVar.b) && this.c == c2wVar.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.a(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "SharePreparationCompleteEvent(duration=", ", result=", this.b);
        sbS.append(", source=");
        sbS.append(this.c);
        sbS.append(")");
        return sbS.toString();
    }
}
