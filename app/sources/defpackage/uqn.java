package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class uqn extends yqn {
    public final long a;
    public final long b;

    public uqn(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof uqn) {
            uqn uqnVar = (uqn) obj;
            if (this.a == uqnVar.a && this.b == uqnVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sbT = u.t(this.b, "NavigateToIncorrectFeedback(observationId=", mon.a(this.a), ", suggestionId=");
        sbT.append(")");
        return sbT.toString();
    }
}
