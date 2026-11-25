package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class zw8 {
    public final grd a;
    public final ujy b;
    public final long c;
    public final byte d;
    public final boolean e;

    /* JADX WARN: Multi-variable type inference failed */
    public zw8(grd grdVar, ujy ujyVar, long j, int i, boolean z) {
        grdVar.getClass();
        this.a = grdVar;
        this.b = ujyVar;
        this.c = j;
        this.d = i;
        this.e = z;
    }

    public static zw8 a(zw8 zw8Var) {
        grd grdVar = zw8Var.a;
        ujy ujyVar = zw8Var.b;
        long j = zw8Var.c;
        zw8Var.getClass();
        grdVar.getClass();
        ujyVar.getClass();
        return new zw8(grdVar, ujyVar, j, 0, true);
    }

    public final grd b() {
        return this.a;
    }

    public final int c() {
        return this.d;
    }

    public final long d() {
        return this.c;
    }

    public final ujy e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zw8)) {
            return false;
        }
        zw8 zw8Var = (zw8) obj;
        if (!Intrinsics.f(this.a, zw8Var.a) || !Intrinsics.f(this.b, zw8Var.b)) {
            return false;
        }
        long j = zw8Var.c;
        int i = vz4.k;
        return l610.a(this.c, j) && this.d == zw8Var.d && this.e == zw8Var.e;
    }

    public final boolean f() {
        return this.e;
    }

    public final int hashCode() {
        int i = ((this.a.b * 31) + this.b.a) * 31;
        int i2 = vz4.k;
        k610 k610Var = l610.c;
        return Boolean.hashCode(this.e) + d6e.a(this.d, u.b(i, 31, this.c), 31);
    }

    public final String toString() {
        String strI = vz4.i(this.c);
        StringBuilder sb = new StringBuilder("DenaliHtmlTextFormat(boldFontWeight=");
        sb.append(this.a);
        sb.append(", linkDecoration=");
        sb.append(this.b);
        sb.append(", linkColor=");
        fbu.s(this.d, strI, ", compatFormatFlag=", ", shouldTrimTrailingLineBreaks=", sb);
        return u.m(")", sb, this.e);
    }

    public zw8() {
        this(grd.f, ujy.c, vz4.j, 63, false);
    }
}
