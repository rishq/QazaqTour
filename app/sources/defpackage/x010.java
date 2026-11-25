package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class x010 implements c110 {
    public final n03 b;
    public final n03 c;

    public x010(n03 n03Var, n03 n03Var2) {
        this.b = n03Var;
        this.c = n03Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x010)) {
            return false;
        }
        x010 x010Var = (x010) obj;
        return this.b.equals(x010Var.b) && this.c.equals(x010Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        return "LoadingBannerSwipeDismissed(key=" + this.b + ", nextKey=" + this.c + ")";
    }
}
