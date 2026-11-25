package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class e60 {
    public final d00 a;
    public final i9p b;

    public e60(d00 d00Var, i9p i9pVar) {
        this.a = d00Var;
        this.b = i9pVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e60)) {
            return false;
        }
        e60 e60Var = (e60) obj;
        return this.a.equals(e60Var.a) && this.b.equals(e60Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "QazaqTourParkWithDownload(park=" + this.a + ", download=" + this.b + ")";
    }
}
