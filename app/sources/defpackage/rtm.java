package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rtm extends ul2 {
    public final long a;
    public final long b;
    public final qd0 c;

    public rtm(long j, long j2, qd0 qd0Var) {
        this.a = j;
        this.b = j2;
        this.c = qd0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rtm)) {
            return false;
        }
        rtm rtmVar = (rtm) obj;
        return this.a == rtmVar.a && this.b == rtmVar.b && this.c == rtmVar.c;
    }

    public final int hashCode() {
        int iB = u.b(Long.hashCode(this.a) * 31, 31, this.b);
        qd0 qd0Var = this.c;
        return iB + (qd0Var == null ? 0 : qd0Var.hashCode());
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "ShowMapDetailsEvent(mapRemoteId=", ", mapLocalId=");
        sbP.append(this.b);
        sbP.append(", source=");
        sbP.append(this.c);
        sbP.append(")");
        return sbP.toString();
    }
}
