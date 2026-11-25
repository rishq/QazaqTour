package defpackage;

import java.time.LocalDate;
import java.time.ZonedDateTime;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class g0q {
    public final long a;
    public final LocalDate b;
    public final ZonedDateTime c;

    public g0q(long j, LocalDate localDate, ZonedDateTime zonedDateTime) {
        this.a = j;
        this.b = localDate;
        this.c = zonedDateTime;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof g0q) {
            g0q g0qVar = (g0q) obj;
            if (this.a == g0qVar.a && this.b.equals(g0qVar.b) && Intrinsics.f(this.c, g0qVar.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31;
        ZonedDateTime zonedDateTime = this.c;
        return iHashCode + (zonedDateTime == null ? 0 : zonedDateTime.hashCode());
    }

    public final String toString() {
        return "PermitReminder(id=" + f0q.a(this.a) + ", tripDate=" + this.b + ", sendAt=" + this.c + ")";
    }
}
