package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class t4x implements j5w {
    public final long b;
    public final long c;

    public t4x(long j, long j2) {
        this.b = j;
        this.c = j2;
        if (j < 0) {
            wg3.l(d6e.j(j, "stopTimeout(", " ms) cannot be negative"));
            throw null;
        }
        if (j2 >= 0) {
            return;
        }
        wg3.l(d6e.j(j2, "replayExpiration(", " ms) cannot be negative"));
        throw null;
    }

    @Override // defpackage.j5w
    public final ycd a(ojx ojxVar) {
        byte b = 2;
        return j740.v(new ced(ued.c(ojxVar, new s4x(this, null)), new z5b(b, null, b), (byte) 1));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof t4x)) {
            return false;
        }
        t4x t4xVar = (t4x) obj;
        return this.b == t4xVar.b && this.c == t4xVar.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + (Long.hashCode(this.b) * 31);
    }

    public final String toString() {
        vei veiVar = new vei(2);
        long j = this.b;
        if (j > 0) {
            veiVar.add("stopTimeout=" + j + "ms");
        }
        long j2 = this.c;
        if (j2 < Long.MAX_VALUE) {
            veiVar.add("replayExpiration=" + j2 + "ms");
        }
        return u.o(new StringBuilder("SharingStarted.WhileSubscribed("), CollectionsKt.b0(a.a(veiVar), null, null, null, null, 63), CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
