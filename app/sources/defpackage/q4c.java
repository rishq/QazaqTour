package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class q4c {
    public final long a;
    public final String b;
    public final long c;
    public final Long d;
    public final List e;

    public q4c(long j, String str, long j2, Long l, List list) {
        str.getClass();
        list.getClass();
        this.a = j;
        this.b = str;
        this.c = j2;
        this.d = l;
        this.e = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q4c)) {
            return false;
        }
        q4c q4cVar = (q4c) obj;
        return this.a == q4cVar.a && Intrinsics.f(this.b, q4cVar.b) && this.c == q4cVar.c && this.d.equals(q4cVar.d) && this.e.equals(q4cVar.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + coi.e(this.d, u.b(fbu.a(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 961);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "ExportSession(sessionId=", ", processId=", this.b);
        u.B(this.c, ", startTimeMs=", ", endTimeMs=", sbS);
        sbS.append(this.d);
        sbS.append(", crashId=null, recordingIds=");
        sbS.append(this.e);
        sbS.append(")");
        return sbS.toString();
    }
}
