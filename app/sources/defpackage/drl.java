package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class drl extends oul {
    public static final crl Companion = new crl();
    public static final xvh[] d;
    public final tb5 b;
    public final n85 c;

    static {
        f2i f2iVar = f2i.PUBLICATION;
        d = new xvh[]{myh.a(f2iVar, new guk((byte) 20)), myh.a(f2iVar, new guk((byte) 21))};
    }

    public /* synthetic */ drl(int i, tb5 tb5Var, n85 n85Var) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, brl.a.getDescriptor());
            throw null;
        }
        this.b = tb5Var;
        this.c = n85Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof drl)) {
            return false;
        }
        drl drlVar = (drl) obj;
        return Intrinsics.f(this.b, drlVar.b) && this.c == drlVar.c;
    }

    public final int hashCode() {
        int iHashCode = this.b.hashCode() * 31;
        n85 n85Var = this.c;
        return iHashCode + (n85Var == null ? 0 : n85Var.hashCode());
    }

    public final String toString() {
        return "Community(selectedTab=" + this.b + ", fragment=" + this.c + ")";
    }

    public drl(tb5 tb5Var, n85 n85Var) {
        tb5Var.getClass();
        this.b = tb5Var;
        this.c = n85Var;
    }
}
