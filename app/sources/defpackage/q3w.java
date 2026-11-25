package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class q3w implements t3w {
    public final tfg a;
    public final u3w b;

    public q3w(tfg tfgVar, u3w u3wVar) {
        this.a = tfgVar;
        this.b = u3wVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q3w)) {
            return false;
        }
        q3w q3wVar = (q3w) obj;
        return this.a.equals(q3wVar.a) && this.b.equals(q3wVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.b.hashCode() * 31);
    }

    public final String toString() {
        return "PhotoStats(photoUrls=" + this.a + ", card=" + this.b + ")";
    }
}
