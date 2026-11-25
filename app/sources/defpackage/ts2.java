package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ts2 {
    public final int a;
    public final int b;
    public final tw3 c;

    public ts2(int i, int i2, tw3 tw3Var) {
        this.a = i;
        this.b = i2;
        this.c = tw3Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ts2) {
            ts2 ts2Var = (ts2) obj;
            return this.a == ts2Var.a && this.b == ts2Var.b && this.c == ts2Var.c;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() ^ ((((this.a ^ 1000003) * 1000003) ^ this.b) * 1000003);
    }

    public final String toString() {
        return "PendingSnapshot{jpegQuality=" + this.a + ", rotationDegrees=" + this.b + ", completer=" + this.c + "}";
    }
}
