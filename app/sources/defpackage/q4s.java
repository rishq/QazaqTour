package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class q4s {
    public final apy a;
    public final tfg b;

    public q4s(apy apyVar, tfg tfgVar) {
        this.a = apyVar;
        this.b = tfgVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q4s)) {
            return false;
        }
        q4s q4sVar = (q4s) obj;
        return this.a.equals(q4sVar.a) && this.b.equals(q4sVar.b);
    }

    public final int hashCode() {
        return this.b.b.hashCode() + (this.a.a.hashCode() * 31);
    }

    public final String toString() {
        return "RecentTrailsViewState(title=" + this.a + ", trails=" + this.b + ")";
    }
}
