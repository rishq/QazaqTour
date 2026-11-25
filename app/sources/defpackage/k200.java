package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class k200 {
    public final float a;
    public final cso b;
    public final cso c;
    public final j200 d;

    public k200(float f, cso csoVar, cso csoVar2, j200 j200Var) {
        this.a = f;
        this.b = csoVar;
        this.c = csoVar2;
        this.d = j200Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k200)) {
            return false;
        }
        k200 k200Var = (k200) obj;
        return Float.compare(this.a, k200Var.a) == 0 && this.b.equals(k200Var.b) && this.c.equals(k200Var.c) && this.d.equals(k200Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (Float.hashCode(this.a) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "TrailDetailsStaticMapStyle(aspectRatio=" + this.a + ", buttonRowPadding=" + this.b + ", expandOnlyPadding=" + this.c + ", overlayCta=" + this.d + ")";
    }
}
