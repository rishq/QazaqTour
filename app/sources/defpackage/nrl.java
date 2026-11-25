package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class nrl extends oul {
    public static final mrl Companion = new mrl();
    public static final xvh[] d;
    public final mg0 b;
    public final cc7 c;

    static {
        f2i f2iVar = f2i.PUBLICATION;
        d = new xvh[]{myh.a(f2iVar, new guk((byte) 25)), myh.a(f2iVar, new guk((byte) 26))};
    }

    public /* synthetic */ nrl(int i, mg0 mg0Var, cc7 cc7Var) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, lrl.a.getDescriptor());
            throw null;
        }
        this.b = mg0Var;
        this.c = cc7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nrl)) {
            return false;
        }
        nrl nrlVar = (nrl) obj;
        return this.b == nrlVar.b && Intrinsics.f(this.c, nrlVar.c);
    }

    public final int hashCode() {
        int iHashCode = this.b.hashCode() * 31;
        cc7 cc7Var = this.c;
        return iHashCode + (cc7Var == null ? 0 : cc7Var.hashCode());
    }

    public final String toString() {
        return "CustomRouteEditor(entryPoint=" + this.b + ", action=" + this.c + ")";
    }

    public nrl(mg0 mg0Var, xb7 xb7Var) {
        mg0Var.getClass();
        this.b = mg0Var;
        this.c = xb7Var;
    }
}
