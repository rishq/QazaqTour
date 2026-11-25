package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class g2w implements q2w {
    public final vyv a;
    public final int b;

    public g2w(int i, vyv vyvVar) {
        this.a = vyvVar;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g2w)) {
            return false;
        }
        g2w g2wVar = (g2w) obj;
        return this.a.equals(g2wVar.a) && this.b == g2wVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "OnAssetActionClick(destination=" + this.a + ", page=" + this.b + ")";
    }
}
