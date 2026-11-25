package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class n7e extends s7e {
    public final int a;
    public final Boolean b;

    public n7e(int i, Boolean bool) {
        this.a = i;
        this.b = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n7e)) {
            return false;
        }
        n7e n7eVar = (n7e) obj;
        return this.a == n7eVar.a && this.b.equals(n7eVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "GalleryTourPauseTapped(photoNodes=" + this.a + ", tourObscured=" + this.b + ")";
    }
}
