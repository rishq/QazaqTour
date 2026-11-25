package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class b42 implements p73 {
    public final x22 b;
    public final long c;
    public final b32 d;
    public final lpu e;
    public final tfg f;
    public final boolean g;
    public final a32 h;
    public final boolean i;

    public b42(x22 x22Var, long j, b32 b32Var, lpu lpuVar, tfg tfgVar, boolean z, a32 a32Var, boolean z2) {
        this.b = x22Var;
        this.c = j;
        this.d = b32Var;
        this.e = lpuVar;
        this.f = tfgVar;
        this.g = z;
        this.h = a32Var;
        this.i = z2;
    }

    public static b42 c(b42 b42Var, x22 x22Var, long j, b32 b32Var, lpu lpuVar, tfg tfgVar, a32 a32Var, int i) {
        if ((i & 1) != 0) {
            x22Var = b42Var.b;
        }
        x22 x22Var2 = x22Var;
        if ((i & 2) != 0) {
            j = b42Var.c;
        }
        long j2 = j;
        b32 b32Var2 = (i & 4) != 0 ? b42Var.d : b32Var;
        lpu lpuVar2 = (i & 8) != 0 ? b42Var.e : lpuVar;
        tfg tfgVar2 = (i & 16) != 0 ? b42Var.f : tfgVar;
        boolean z = (i & 32) != 0 ? b42Var.g : false;
        a32 a32Var2 = (i & 64) != 0 ? b42Var.h : a32Var;
        boolean z2 = (i & 128) != 0 ? b42Var.i : true;
        b42Var.getClass();
        return new b42(x22Var2, j2, b32Var2, lpuVar2, tfgVar2, z, a32Var2, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b42)) {
            return false;
        }
        b42 b42Var = (b42) obj;
        return this.b.equals(b42Var.b) && this.c == b42Var.c && Intrinsics.f(this.d, b42Var.d) && this.e.equals(b42Var.e) && this.f.equals(b42Var.f) && this.g == b42Var.g && this.h.equals(b42Var.h) && this.i == b42Var.i;
    }

    public final int hashCode() {
        int iB = u.b(this.b.hashCode() * 31, 31, this.c);
        b32 b32Var = this.d;
        return Boolean.hashCode(this.i) + ((this.h.hashCode() + jg3.b(fbu.b((this.e.hashCode() + ((iB + (b32Var == null ? 0 : b32Var.hashCode())) * 31)) * 31, 31, this.f.b), 31, this.g)) * 31);
    }

    public final String toString() {
        return "AreaTrailListViewState(page=" + this.b + ", areaId=" + this.c + ", header=" + this.d + ", searchViewState=" + this.e + ", trails=" + this.f + ", loading=" + this.g + ", dialog=" + this.h + ", showMapCta=" + this.i + ")";
    }
}
