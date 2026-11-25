package defpackage;

import java.time.LocalDate;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class s0q implements u0q {
    public final long a;
    public final LocalDate b;
    public final Throwable c;

    public s0q(long j, LocalDate localDate, Throwable th) {
        this.a = j;
        this.b = localDate;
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
        if (!(obj instanceof s0q)) {
            return false;
        }
        s0q s0qVar = (s0q) obj;
        return v30.b(this.a, s0qVar.a) && this.b.equals(s0qVar.b) && this.c.equals(s0qVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31);
    }

    public final String toString() {
        return "CreateFailed(trailId=" + v30.d(this.a) + ", tripDate=" + this.b + ", cause=" + this.c + ")";
    }
}
