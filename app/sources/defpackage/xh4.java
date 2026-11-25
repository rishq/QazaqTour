package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xh4 implements vh4 {
    public final long a;
    public final long b;
    public final boolean c;
    public final pnh d;

    public xh4(long j, long j2, boolean z, pnh pnhVar) {
        ln1.w(j == -9223372036854775807L || j2 == -9223372036854775807L || j <= j2);
        this.a = j;
        this.b = j2;
        this.c = z;
        this.d = pnhVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && xh4.class == obj.getClass()) {
            xh4 xh4Var = (xh4) obj;
            if (this.a == xh4Var.a && this.b == xh4Var.b && this.c == xh4Var.c && Objects.equals(this.d, xh4Var.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iA0 = (((lwi.a0(this.b) + ((lwi.a0(this.a) + 527) * 31)) * 31) + (this.c ? 1 : 0)) * 31;
        pnh pnhVar = this.d;
        return iA0 + (pnhVar != null ? pnhVar.hashCode() : 0);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Chapter: startTimeMs=");
        long j = this.a;
        sb.append(j == -9223372036854775807L ? "UNSET" : Long.valueOf(j));
        long j2 = this.b;
        String str2 = "";
        if (j2 == -9223372036854775807L) {
            str = "";
        } else {
            str = ", endTimeMs=" + j2;
        }
        sb.append(str);
        sb.append(this.c ? ", hidden" : "");
        pnh pnhVar = this.d;
        if (pnhVar != null) {
            str2 = ", title=" + pnhVar;
        }
        sb.append(str2);
        return sb.toString();
    }
}
