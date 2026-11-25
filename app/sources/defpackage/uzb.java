package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class uzb implements vzb {
    public final vrb a;
    public final yo0 b;

    public uzb(vrb vrbVar, yo0 yo0Var) {
        yo0Var.getClass();
        this.a = vrbVar;
        this.b = yo0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uzb)) {
            return false;
        }
        uzb uzbVar = (uzb) obj;
        return this.a.equals(uzbVar.a) && this.b == uzbVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "NavigateToParkDownloadEducation(park=" + this.a + ", parkDownloadLocation=" + this.b + ")";
    }
}
