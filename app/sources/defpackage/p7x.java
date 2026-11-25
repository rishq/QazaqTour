package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class p7x implements q7x {
    public final String a;
    public final i99 b;

    public p7x(String str, i99 i99Var) {
        str.getClass();
        this.a = str;
        this.b = i99Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p7x)) {
            return false;
        }
        p7x p7xVar = (p7x) obj;
        return Intrinsics.f(this.a, p7xVar.a) && this.b.equals(p7xVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Ready(description=" + this.a + ", detailsStatsViewState=" + this.b + ")";
    }
}
