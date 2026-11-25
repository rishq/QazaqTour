package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class a0m extends f0m {
    public final a0a b;
    public final Double c;
    public final Long d;
    public final Long e;
    public final o3l f;
    public final String g;
    public final wu9 h;

    public a0m(a0a a0aVar, Double d, Long l, Long l2, o3l o3lVar, String str, wu9 wu9Var) {
        a0aVar.getClass();
        this.b = a0aVar;
        this.c = d;
        this.d = l;
        this.e = l2;
        this.f = o3lVar;
        this.g = str;
        this.h = wu9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0m)) {
            return false;
        }
        a0m a0mVar = (a0m) obj;
        return Intrinsics.f(this.b, a0mVar.b) && Intrinsics.f(this.c, a0mVar.c) && Intrinsics.f(this.d, a0mVar.d) && Intrinsics.f(this.e, a0mVar.e) && Intrinsics.f(this.f, a0mVar.f) && this.g.equals(a0mVar.g) && Intrinsics.f(this.h, a0mVar.h);
    }

    public final int hashCode() {
        int iHashCode = this.b.hashCode() * 31;
        Double d = this.c;
        int iHashCode2 = (iHashCode + (d == null ? 0 : d.hashCode())) * 31;
        Long l = this.d;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.e;
        int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
        o3l o3lVar = this.f;
        int iA = fbu.a((iHashCode4 + (o3lVar == null ? 0 : Double.hashCode(o3lVar.a))) * 31, 31, this.g);
        wu9 wu9Var = this.h;
        return iA + (wu9Var != null ? Long.hashCode(wu9Var.b) : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("UpdateStats(elapsedTimeInfo=");
        sb.append(this.b);
        sb.append(", distance=");
        sb.append(this.c);
        sb.append(", elevationGain=");
        coi.t(sb, this.d, ", elevationLoss=", this.e, ", speedAverage=");
        sb.append(this.f);
        sb.append(", etr=");
        sb.append(this.g);
        sb.append(", etrRaw=");
        sb.append(this.h);
        sb.append(")");
        return sb.toString();
    }
}
