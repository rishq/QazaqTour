package defpackage;

import java.time.LocalDate;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class j0q {
    public final long a;
    public final LocalDate b;
    public final long c;

    public j0q(long j, LocalDate localDate, long j2) {
        this.a = j;
        this.b = localDate;
        this.c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof j0q) {
            j0q j0qVar = (j0q) obj;
            if (this.a == j0qVar.a && this.b.equals(j0qVar.b) && v30.b(this.c, j0qVar.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + ((this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31);
    }

    public final String toString() {
        String strJ = d6e.j(this.a, "Id(value=", ")");
        String strD = v30.d(this.c);
        StringBuilder sb = new StringBuilder("PermitReminderRequest(permitId=");
        sb.append(strJ);
        sb.append(", tripDate=");
        sb.append(this.b);
        sb.append(", trailId=");
        return u.p(sb, strD, ")");
    }
}
