package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hbp implements ibp {
    public final php a;
    public final int b;

    public hbp(php phpVar, int i) {
        this.a = phpVar;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hbp)) {
            return false;
        }
        hbp hbpVar = (hbp) obj;
        return this.a.equals(hbpVar.a) && this.b == hbpVar.b;
    }

    @Override // defpackage.ibp
    public final php f() {
        return this.a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "InProgress(parkParameters=" + this.a + ", progressPercent=" + this.b + ")";
    }
}
