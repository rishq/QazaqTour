package defpackage;

import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class hv30 {
    public final long a;
    public final long b;
    public final int c;

    public hv30(long j, int i, long j2) {
        i150.d(j < j2);
        this.a = j;
        this.b = j2;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && hv30.class == obj.getClass()) {
            hv30 hv30Var = (hv30) obj;
            if (this.a == hv30Var.a && this.b == hv30Var.b && this.c == hv30Var.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), Long.valueOf(this.b), Integer.valueOf(this.c)});
    }

    public final String toString() {
        int i = vi50.a;
        Locale locale = Locale.US;
        StringBuilder sbP = fbu.p(this.a, "Segment: startTimeMs=", ", endTimeMs=");
        sbP.append(this.b);
        sbP.append(", speedDivisor=");
        sbP.append(this.c);
        return sbP.toString();
    }
}
