package defpackage;

import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ef00 extends gf00 {
    public final long j;
    public final vie k;
    public final double l;
    public final boolean m;
    public final ff00 n;
    public final boolean o;
    public final boolean p;
    public final double q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ef00(long j, vie vieVar, double d, boolean z, ff00 ff00Var, boolean z2, boolean z3, double d2) {
        super(j, vieVar, c9k.TrailRoutePin, ff00Var, d, z);
        vieVar.getClass();
        ff00Var.getClass();
        this.j = j;
        this.k = vieVar;
        this.l = d;
        this.m = z;
        this.n = ff00Var;
        this.o = z2;
        this.p = z3;
        this.q = d2;
    }

    @Override // defpackage.x8k
    public final Map a() {
        return rjk.b(new Pair(p9d.Viewed.getKey(), Boolean.valueOf(this.o)));
    }

    @Override // defpackage.gf00, defpackage.x8k
    public final vie b() {
        return this.k;
    }

    @Override // defpackage.gf00, defpackage.x8k
    public final long c() {
        return this.j;
    }

    @Override // defpackage.x8k
    public final Map d() {
        return rjk.b(new Pair(p9d.TrailCount.getKey(), 1));
    }

    @Override // defpackage.gf00, defpackage.x8k
    public final boolean e() {
        return this.m;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ef00) {
            ef00 ef00Var = (ef00) obj;
            if (n9g.a(this.j, ef00Var.j) && Intrinsics.f(this.k, ef00Var.k) && Double.compare(this.l, ef00Var.l) == 0 && this.m == ef00Var.m && this.n == ef00Var.n && this.o == ef00Var.o && this.p == ef00Var.p && n3l.g(this.q, ef00Var.q)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.x8k
    public final Map f() {
        return rjk.b(new Pair(p9d.TrailStatus.getKey(), this.n.name()));
    }

    @Override // defpackage.gf00
    public final double h() {
        return this.l;
    }

    public final int hashCode() {
        return Double.hashCode(this.q) + jg3.b(jg3.b((this.n.hashCode() + jg3.b(jg3.a(this.l, jwo.a(this.k, Long.hashCode(this.j) * 31, 31), 31), 31, this.m)) * 31, 31, this.o), 31, this.p);
    }

    @Override // defpackage.gf00
    public final ff00 i() {
        return this.n;
    }

    public final String toString() {
        String strB = n9g.b(this.j);
        String strR = s9j.R(this.l);
        String strK = n3l.k(this.q);
        StringBuilder sb = new StringBuilder("Route(id=");
        sb.append(strB);
        sb.append(", coordinate=");
        sb.append(this.k);
        sb.append(", popularity=");
        hza.j(strR, ", selected=", ", status=", sb, this.m);
        sb.append(this.n);
        sb.append(", viewed=");
        sb.append(this.o);
        sb.append(", isCompletedTrail=");
        sb.append(this.p);
        sb.append(", distance=");
        sb.append(strK);
        sb.append(")");
        return sb.toString();
    }

    public ef00(long j, vie vieVar, double d, ff00 ff00Var, boolean z, double d2, int i) {
        this(j, vieVar, (i & 4) != 0 ? 0.0d : d, false, ff00Var, false, z, d2);
    }
}
