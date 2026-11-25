package defpackage;

import java.time.LocalDate;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class t0q implements u0q {
    public final long a;
    public final LocalDate b;

    public t0q(long j, LocalDate localDate) {
        this.a = j;
        this.b = localDate;
    }

    @Override // defpackage.u0q
    public final long a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t0q)) {
            return false;
        }
        t0q t0qVar = (t0q) obj;
        return v30.b(this.a, t0qVar.a) && this.b.equals(t0qVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Created(trailId=" + v30.d(this.a) + ", tripDate=" + this.b + ")";
    }
}
