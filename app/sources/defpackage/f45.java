package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class f45 implements p73 {
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    public f45(boolean z, boolean z2, boolean z3, boolean z4) {
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.e = z4;
    }

    public static f45 c(f45 f45Var, boolean z, boolean z2, boolean z3, boolean z4, int i) {
        if ((i & 1) != 0) {
            z = f45Var.b;
        }
        if ((i & 2) != 0) {
            z2 = f45Var.c;
        }
        if ((i & 4) != 0) {
            z3 = f45Var.d;
        }
        if ((i & 8) != 0) {
            z4 = f45Var.e;
        }
        f45Var.getClass();
        return new f45(z, z2, z3, z4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f45)) {
            return false;
        }
        f45 f45Var = (f45) obj;
        return this.b == f45Var.b && this.c == f45Var.c && this.d == f45Var.d && this.e == f45Var.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + jg3.b(jg3.b(Boolean.hashCode(this.b) * 31, 31, this.c), 31, this.d);
    }

    public final String toString() {
        return rr4.m(", showLoadPreviousCommentsButton=", ")", phd.e("CommentsViewState(canCreateComment=", this.b, ", isProcessingComment=", this.c, ", showCommentsHeader="), this.d, this.e);
    }
}
