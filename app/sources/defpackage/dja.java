package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class dja {
    public static final cja Companion = new cja();
    public static final xvh[] c;
    public final lj1 a;
    public final jj1 b;

    static {
        f2i f2iVar = f2i.PUBLICATION;
        c = new xvh[]{myh.a(f2iVar, new qba((byte) 16)), myh.a(f2iVar, new qba((byte) 17))};
    }

    public /* synthetic */ dja(int i, jj1 jj1Var, lj1 lj1Var) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, bja.a.getDescriptor());
            throw null;
        }
        this.a = lj1Var;
        this.b = jj1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dja)) {
            return false;
        }
        dja djaVar = (dja) obj;
        return this.a == djaVar.a && this.b == djaVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Request(groupName=" + this.a + ", context=" + this.b + ")";
    }

    public dja(lj1 lj1Var, jj1 jj1Var) {
        lj1Var.getClass();
        jj1Var.getClass();
        this.a = lj1Var;
        this.b = jj1Var;
    }
}
