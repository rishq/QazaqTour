package defpackage;

import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class df00 extends gf00 {
    public final long j;
    public final vie k;
    public final double l;
    public final boolean m;
    public final ff00 n;
    public final boolean o;
    public final List p;
    public final List q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public df00(long j, vie vieVar, double d, boolean z, ff00 ff00Var, boolean z2, List list, List list2) {
        super(j, vieVar, c9k.TrailHeadPin, ff00Var, d, z);
        vieVar.getClass();
        ff00Var.getClass();
        list.getClass();
        this.j = j;
        this.k = vieVar;
        this.l = d;
        this.m = z;
        this.n = ff00Var;
        this.o = z2;
        this.p = list;
        this.q = list2;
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
        return rjk.b(new Pair(p9d.TrailCount.getKey(), Integer.valueOf(this.p.size() + this.q.size())));
    }

    @Override // defpackage.gf00, defpackage.x8k
    public final boolean e() {
        return this.m;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof df00) {
            df00 df00Var = (df00) obj;
            if (n9g.a(this.j, df00Var.j) && Intrinsics.f(this.k, df00Var.k) && Double.compare(this.l, df00Var.l) == 0 && this.m == df00Var.m && this.n == df00Var.n && this.o == df00Var.o && Intrinsics.f(this.p, df00Var.p) && this.q.equals(df00Var.q)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.x8k
    public final Map f() {
        String key = p9d.TrailHeadTrails.getKey();
        t8h t8hVar = u8h.d;
        t8hVar.getClass();
        return sjk.e(new Pair(key, t8hVar.c(new a52(v30.Companion.serializer(), (byte) 0), this.q)), new Pair(p9d.TrailStatus.getKey(), this.n.name()));
    }

    @Override // defpackage.gf00
    public final double h() {
        return this.l;
    }

    public final int hashCode() {
        return this.q.hashCode() + fbu.b(jg3.b((this.n.hashCode() + jg3.b(jg3.a(this.l, jwo.a(this.k, Long.hashCode(this.j) * 31, 31), 31), 31, this.m)) * 31, 31, this.o), 31, this.p);
    }

    @Override // defpackage.gf00
    public final ff00 i() {
        return this.n;
    }

    public final String toString() {
        String strB = n9g.b(this.j);
        String strR = s9j.R(this.l);
        StringBuilder sb = new StringBuilder("Head(id=");
        sb.append(strB);
        sb.append(", coordinate=");
        sb.append(this.k);
        sb.append(", popularity=");
        hza.j(strR, ", selected=", ", status=", sb, this.m);
        sb.append(this.n);
        sb.append(", viewed=");
        sb.append(this.o);
        sb.append(", customRouteMapIds=");
        sb.append(this.p);
        sb.append(", trailIds=");
        sb.append(this.q);
        sb.append(")");
        return sb.toString();
    }
}
