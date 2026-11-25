package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class p87 implements v87 {
    public final cpy a;
    public final i99 b;

    public p87(apy apyVar, i99 i99Var) {
        this.a = apyVar;
        this.b = i99Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p87)) {
            return false;
        }
        p87 p87Var = (p87) obj;
        return Intrinsics.f(this.a, p87Var.a) && this.b.equals(p87Var.b);
    }

    public final int hashCode() {
        cpy cpyVar = this.a;
        return this.b.hashCode() + ((cpyVar == null ? 0 : cpyVar.hashCode()) * 31);
    }

    public final String toString() {
        return "Info(routeDescription=" + this.a + ", routeStatsViewState=" + this.b + ")";
    }
}
