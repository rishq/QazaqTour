package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ueh extends tb20 {
    public final tb20 i;
    public final xeh j;
    public final int k;
    public final tb20 l;

    public ueh(tb20 tb20Var, xeh xehVar, int i, tb20 tb20Var2) {
        tb20Var.getClass();
        xehVar.getClass();
        tb20Var2.getClass();
        this.i = tb20Var;
        this.j = xehVar;
        this.k = i;
        this.l = tb20Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ueh)) {
            return false;
        }
        ueh uehVar = (ueh) obj;
        return Intrinsics.f(this.i, uehVar.i) && Intrinsics.f(this.j, uehVar.j) && this.k == uehVar.k && Intrinsics.f(this.l, uehVar.l);
    }

    public final int hashCode() {
        return this.l.hashCode() + d6e.a(this.k, (this.j.hashCode() + (this.i.hashCode() * 31)) * 31, 31);
    }

    public final String toString() {
        return "Node(left=" + this.i + ", value=" + this.j + ", dimension=" + this.k + ", right=" + this.l + ")";
    }
}
