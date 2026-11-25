package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class q0c {
    public final cv6 a;
    public final wc5 b;

    public q0c(cv6 cv6Var, wc5 wc5Var) {
        cv6Var.getClass();
        wc5Var.getClass();
        this.a = cv6Var;
        this.b = wc5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q0c)) {
            return false;
        }
        q0c q0cVar = (q0c) obj;
        return Intrinsics.f(this.a, q0cVar.a) && Intrinsics.f(this.b, q0cVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "SearchResultsUpdate(searchResult=" + this.a + ", systemList=" + this.b + ")";
    }
}
