package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class sd30 {
    public final toy a;
    public final apy b;

    public sd30(toy toyVar, apy apyVar) {
        this.a = toyVar;
        this.b = apyVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sd30)) {
            return false;
        }
        sd30 sd30Var = (sd30) obj;
        return this.a.equals(sd30Var.a) && this.b.equals(sd30Var.b);
    }

    public final int hashCode() {
        return this.b.a.hashCode() + (this.a.a.hashCode() * 31);
    }

    public final String toString() {
        return "Stat(stat=" + this.a + ", description=" + this.b + ")";
    }
}
