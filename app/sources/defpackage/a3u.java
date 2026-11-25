package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class a3u implements d3u {
    public final sgm a;

    public a3u(sgm sgmVar) {
        sgmVar.getClass();
        this.a = sgmVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a3u) && this.a == ((a3u) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "CalculatingRoute(mapLoadSource=" + this.a + ")";
    }
}
