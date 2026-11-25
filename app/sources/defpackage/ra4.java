package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ra4 implements ta4 {
    public final String a;
    public final sa4 b;

    public ra4(String str, sa4 sa4Var) {
        sa4Var.getClass();
        this.a = str;
        this.b = sa4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ra4)) {
            return false;
        }
        ra4 ra4Var = (ra4) obj;
        return this.a.equals(ra4Var.a) && this.b == ra4Var.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 961);
    }

    public final String toString() {
        return "Image(url=" + this.a + ", contentDescription=null, scrim=" + this.b + ")";
    }
}
