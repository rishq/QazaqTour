package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class dhm {
    public final long a;
    public final uoy b;
    public final String c;
    public final lb10 d;
    public final lb10 e;
    public final double f;

    public dhm(long j, uoy uoyVar, String str, lb10 lb10Var, lb10 lb10Var2, double d) {
        this.a = j;
        this.b = uoyVar;
        this.c = str;
        this.d = lb10Var;
        this.e = lb10Var2;
        this.f = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dhm)) {
            return false;
        }
        dhm dhmVar = (dhm) obj;
        return v30.b(this.a, dhmVar.a) && this.b.equals(dhmVar.b) && Intrinsics.f(this.c, dhmVar.c) && this.d.equals(dhmVar.d) && this.e.equals(dhmVar.e) && n3l.g(this.f, dhmVar.f);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31;
        String str = this.c;
        return Double.hashCode(this.f) + ((this.e.hashCode() + ((this.d.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "NavigatorMarkTrailAsCompleteViewState(trailRemoteId=" + v30.d(this.a) + ", title=" + this.b + ", imageUrl=" + this.c + ", length=" + this.d + ", elevationGain=" + this.e + ", onTrailDistance=" + n3l.k(this.f) + ")";
    }
}
