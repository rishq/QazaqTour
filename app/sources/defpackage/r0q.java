package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class r0q implements u0q {
    public final long a;
    public final long b;

    public r0q(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    @Override // defpackage.u0q
    public final long a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof r0q) {
            r0q r0qVar = (r0q) obj;
            return v30.b(this.a, r0qVar.a) && this.b == r0qVar.b;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return u.k("Cancelled(trailId=", v30.d(this.a), ", reminderId=", f0q.a(this.b), ")");
    }
}
