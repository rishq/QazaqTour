package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class gsl extends oul {
    public static final fsl Companion = new fsl();
    public static final xvh[] e;
    public final bi6 b;
    public final String c;
    public final bpg d;

    static {
        f2i f2iVar = f2i.PUBLICATION;
        e = new xvh[]{myh.a(f2iVar, new prl((byte) 3)), null, myh.a(f2iVar, new prl((byte) 4))};
    }

    public /* synthetic */ gsl(int i, bi6 bi6Var, String str, bpg bpgVar) {
        if (7 != (i & 7)) {
            waj.j0(i, 7, esl.a.getDescriptor());
            throw null;
        }
        this.b = bi6Var;
        this.c = str;
        this.d = bpgVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gsl)) {
            return false;
        }
        gsl gslVar = (gsl) obj;
        return this.b == gslVar.b && Intrinsics.f(this.c, gslVar.c) && this.d == gslVar.d;
    }

    public final int hashCode() {
        return this.d.hashCode() + fbu.a(this.b.hashCode() * 31, 31, this.c);
    }

    public final String toString() {
        return "InspirationalContent(source=" + this.b + ", slug=" + this.c + ", location=" + this.d + ")";
    }

    public gsl(bi6 bi6Var, String str, bpg bpgVar) {
        bi6Var.getClass();
        str.getClass();
        bpgVar.getClass();
        this.b = bi6Var;
        this.c = str;
        this.d = bpgVar;
    }
}
