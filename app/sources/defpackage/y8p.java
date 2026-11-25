package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class y8p implements p73 {
    public final long b;
    public final s7p c;
    public final y7p d;
    public final lpu e;
    public final tfg f;
    public final boolean g;
    public final v7p h;
    public final boolean i;

    public y8p(long j, s7p s7pVar, y7p y7pVar, lpu lpuVar, tfg tfgVar, boolean z, v7p v7pVar, boolean z2) {
        this.b = j;
        this.c = s7pVar;
        this.d = y7pVar;
        this.e = lpuVar;
        this.f = tfgVar;
        this.g = z;
        this.h = v7pVar;
        this.i = z2;
    }

    public static y8p c(y8p y8pVar, long j, s7p s7pVar, y7p y7pVar, lpu lpuVar, tfg tfgVar, v7p v7pVar, boolean z, int i) {
        if ((i & 1) != 0) {
            j = y8pVar.b;
        }
        long j2 = j;
        if ((i & 2) != 0) {
            s7pVar = y8pVar.c;
        }
        s7p s7pVar2 = s7pVar;
        if ((i & 4) != 0) {
            y7pVar = y8pVar.d;
        }
        y7p y7pVar2 = y7pVar;
        if ((i & 8) != 0) {
            lpuVar = y8pVar.e;
        }
        lpu lpuVar2 = lpuVar;
        tfg tfgVar2 = (i & 16) != 0 ? y8pVar.f : tfgVar;
        boolean z2 = (i & 32) != 0 ? y8pVar.g : false;
        v7p v7pVar2 = (i & 64) != 0 ? y8pVar.h : v7pVar;
        boolean z3 = (i & 128) != 0 ? y8pVar.i : z;
        y8pVar.getClass();
        return new y8p(j2, s7pVar2, y7pVar2, lpuVar2, tfgVar2, z2, v7pVar2, z3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y8p)) {
            return false;
        }
        y8p y8pVar = (y8p) obj;
        return q6p.b(this.b, y8pVar.b) && this.c.equals(y8pVar.c) && Intrinsics.f(this.d, y8pVar.d) && this.e.equals(y8pVar.e) && this.f.equals(y8pVar.f) && this.g == y8pVar.g && this.h.equals(y8pVar.h) && this.i == y8pVar.i;
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + (Long.hashCode(this.b) * 31)) * 31;
        y7p y7pVar = this.d;
        return Boolean.hashCode(this.i) + ((this.h.hashCode() + jg3.b(fbu.b((this.e.hashCode() + ((iHashCode + (y7pVar == null ? 0 : y7pVar.hashCode())) * 31)) * 31, 31, this.f.b), 31, this.g)) * 31);
    }

    public final String toString() {
        return "ParkDetailsViewState(parkId=" + q6p.d(this.b) + ", parkDetailsPage=" + this.c + ", header=" + this.d + ", searchViewState=" + this.e + ", trails=" + this.f + ", loading=" + this.g + ", dialog=" + this.h + ", showMapCta=" + this.i + ")";
    }
}
