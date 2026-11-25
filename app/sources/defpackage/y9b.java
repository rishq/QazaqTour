package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class y9b implements z9b {
    public final vrb a;
    public final yo0 b;

    public y9b(vrb vrbVar, yo0 yo0Var) {
        yo0Var.getClass();
        this.a = vrbVar;
        this.b = yo0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y9b)) {
            return false;
        }
        y9b y9bVar = (y9b) obj;
        return this.a.equals(y9bVar.a) && this.b == y9bVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ParkDownloadTapped(park=" + this.a + ", location=" + this.b + ")";
    }
}
