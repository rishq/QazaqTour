package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ib00 extends kb00 {
    public final long c;
    public final vie d;
    public final List e;
    public final boolean f;
    public final hb00 g;
    public final boolean h;
    public final double i;
    public final boolean j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ib00(long j, vie vieVar, List list, boolean z, hb00 hb00Var, boolean z2, double d, boolean z3) {
        super(z, z3);
        vieVar.getClass();
        hb00Var.getClass();
        this.c = j;
        this.d = vieVar;
        this.e = list;
        this.f = z;
        this.g = hb00Var;
        this.h = z2;
        this.i = d;
        this.j = z3;
    }

    public static ib00 a(ib00 ib00Var, boolean z, boolean z2, int i) {
        long j = ib00Var.c;
        vie vieVar = ib00Var.d;
        List list = ib00Var.e;
        if ((i & 8) != 0) {
            z = ib00Var.f;
        }
        boolean z3 = z;
        hb00 hb00Var = ib00Var.g;
        if ((i & 32) != 0) {
            z2 = ib00Var.h;
        }
        double d = ib00Var.i;
        boolean z4 = ib00Var.j;
        ib00Var.getClass();
        vieVar.getClass();
        hb00Var.getClass();
        return new ib00(j, vieVar, list, z3, hb00Var, z2, d, z4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ib00)) {
            return false;
        }
        ib00 ib00Var = (ib00) obj;
        return this.c == ib00Var.c && Intrinsics.f(this.d, ib00Var.d) && this.e.equals(ib00Var.e) && this.f == ib00Var.f && this.g == ib00Var.g && this.h == ib00Var.h && Double.compare(this.i, ib00Var.i) == 0 && this.j == ib00Var.j;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.j) + jg3.a(this.i, jg3.b((this.g.hashCode() + jg3.b(fbu.b(jwo.a(this.d, Long.hashCode(this.c) * 31, 31), 31, this.e), 31, this.f)) * 31, 31, this.h), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TrailHead(id=");
        sb.append(this.c);
        sb.append(", location=");
        sb.append(this.d);
        sb.append(", trailRemoteIds=");
        sb.append(this.e);
        sb.append(", selected=");
        sb.append(this.f);
        sb.append(", trailStatus=");
        sb.append(this.g);
        sb.append(", viewed=");
        sb.append(this.h);
        jg3.o(sb, ", popularity=", this.i, ", collapsed=");
        return u.m(")", sb, this.j);
    }
}
