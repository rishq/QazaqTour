package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class tmo implements wmo {
    public final ehy a;

    public tmo(ehy ehyVar) {
        this.a = ehyVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof tmo) && this.a == ((tmo) obj).a;
    }

    public final int hashCode() {
        ehy ehyVar = this.a;
        if (ehyVar == null) {
            return 0;
        }
        return ehyVar.hashCode();
    }

    public final String toString() {
        return "NullStateViewed(errorType=" + this.a + ")";
    }
}
