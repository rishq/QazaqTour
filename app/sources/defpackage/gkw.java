package defpackage;

import java.util.Locale;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class gkw {
    public final long a;
    public final long b;
    public final int c;

    public gkw(long j, int i, long j2) {
        ln1.w(j < j2);
        this.a = j;
        this.b = j2;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && gkw.class == obj.getClass()) {
            gkw gkwVar = (gkw) obj;
            if (this.a == gkwVar.a && this.b == gkwVar.b && this.c == gkwVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Long.valueOf(this.b), Integer.valueOf(this.c));
    }

    public final String toString() {
        String str = va20.a;
        Locale locale = Locale.US;
        StringBuilder sbP = fbu.p(this.a, "Segment: startTimeMs=", ", endTimeMs=");
        sbP.append(this.b);
        sbP.append(", speedDivisor=");
        sbP.append(this.c);
        return sbP.toString();
    }
}
