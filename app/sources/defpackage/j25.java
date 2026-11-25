package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class j25 {
    public final f25 a;
    public final int b;
    public final int c;
    public final int d;

    public j25(f25 f25Var) {
        f25Var.getClass();
        this.a = f25Var;
        this.b = f25Var == f25.OneLine ? 0 : 8;
        this.c = f25Var == f25.TwoLines ? 0 : 8;
        this.d = f25Var == f25.ThreeLines ? 0 : 8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j25) && this.a == ((j25) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "CommentItemShimmerBindingModel(type=" + this.a + ")";
    }
}
