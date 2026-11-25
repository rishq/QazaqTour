package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class b5s {
    public final cpy a;
    public final tfg b;

    public b5s(tfg tfgVar, cpy cpyVar) {
        this.a = cpyVar;
        this.b = tfgVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b5s)) {
            return false;
        }
        b5s b5sVar = (b5s) obj;
        return this.a.equals(b5sVar.a) && this.b.equals(b5sVar.b);
    }

    public final int hashCode() {
        return this.b.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "RecentlyViewedTrailsState(title=" + this.a + ", trails=" + this.b + ")";
    }
}
