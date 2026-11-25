package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class jtt implements ktt {
    public final tfg a;
    public final qa5 b;

    public jtt(tfg tfgVar, qa5 qa5Var) {
        this.a = tfgVar;
        this.b = qa5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jtt)) {
            return false;
        }
        jtt jttVar = (jtt) obj;
        return this.a.equals(jttVar.a) && Intrinsics.f(this.b, jttVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.b.hashCode() * 31;
        qa5 qa5Var = this.b;
        return iHashCode + (qa5Var == null ? 0 : qa5Var.hashCode());
    }

    public final String toString() {
        return "Ready(reviews=" + this.a + ", communityRating=" + this.b + ")";
    }
}
