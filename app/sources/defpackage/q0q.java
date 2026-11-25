package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class q0q implements u0q {
    public final long a;
    public final long b;
    public final Throwable c;

    public q0q(long j, long j2, Throwable th) {
        this.a = j;
        this.b = j2;
        this.c = th;
    }

    @Override // defpackage.u0q
    public final long a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof q0q) {
            q0q q0qVar = (q0q) obj;
            if (v30.b(this.a, q0qVar.a) && this.b == q0qVar.b && this.c.equals(q0qVar.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + u.b(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("CancelFailed(trailId=", v30.d(this.a), ", reminderId=", f0q.a(this.b), ", cause=");
        sbW.append(this.c);
        sbW.append(")");
        return sbW.toString();
    }
}
