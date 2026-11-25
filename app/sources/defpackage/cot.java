package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class cot {
    public final long a;
    public final long b;
    public final long c;
    public final mb20 d;
    public final long e;
    public final long f;

    public cot(long j, long j2, long j3, mb20 mb20Var, long j4, long j5) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = mb20Var;
        this.e = j4;
        this.f = j5;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0031  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cot)) {
            return false;
        }
        cot cotVar = (cot) obj;
        if (this.a != cotVar.a || this.b != cotVar.b || this.c != cotVar.c) {
            return false;
        }
        mb20 mb20Var = cotVar.d;
        mb20 mb20Var2 = this.d;
        if (mb20Var2 == null) {
            if (mb20Var == null) {
                zEquals = true;
            } else {
                zEquals = false;
            }
        } else if (mb20Var == null) {
            zEquals = false;
        } else {
            zEquals = mb20Var2.equals(mb20Var);
        }
        return zEquals && this.e == cotVar.e && this.f == cotVar.f;
    }

    public final int hashCode() {
        int iB = u.b(u.b(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c);
        mb20 mb20Var = this.d;
        return Long.hashCode(this.f) + u.b((iB + (mb20Var == null ? 0 : mb20Var.hashCode())) * 31, 31, this.e);
    }

    public final String toString() {
        mb20 mb20Var = this.d;
        String strA = mb20Var == null ? "null" : z30.a(mb20Var);
        StringBuilder sbP = fbu.p(this.a, "ReviewRemoteIds(reviewRemoteId=", ", reviewLocalId=");
        sbP.append(this.b);
        u.B(this.c, ", userRemoteId=", ", userUuid=", sbP);
        sh5.t(this.e, strA, ", trailRemoteId=", sbP);
        return hza.c(this.f, ", activityRemoteId=", ")", sbP);
    }
}
