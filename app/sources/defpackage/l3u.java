package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class l3u implements fhm {
    public final sgm b;

    public l3u(sgm sgmVar) {
        sgmVar.getClass();
        this.b = sgmVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l3u) && this.b == ((l3u) obj).b;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "CalculatingRoute(mapLoadSource=" + this.b + ")";
    }
}
