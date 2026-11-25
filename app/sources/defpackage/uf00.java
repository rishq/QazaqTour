package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class uf00 implements fh00 {
    public final int a;

    public uf00(int i) {
        this.a = i;
    }

    @Override // defpackage.fh00
    public final String a() {
        throw null;
    }

    @Override // defpackage.fh00
    public final int b() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof uf00) && this.a == ((uf00) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return d6e.h(this.a, "TrailCluster(imageResId=", ")");
    }
}
