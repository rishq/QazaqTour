package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class mu2 extends bcr {
    public final Integer a;

    public mu2(Integer num) {
        this.a = num;
    }

    @Override // defpackage.bcr
    public final Integer a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof bcr)) {
            return false;
        }
        return this.a.equals(((mu2) ((bcr) obj)).a);
    }

    public final int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return jwo.l(new StringBuilder("ProductData{productId="), this.a, "}");
    }
}
