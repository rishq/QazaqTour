package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ud30 implements xd30 {
    public final tfg a;

    public ud30(tfg tfgVar) {
        this.a = tfgVar;
    }

    @Override // defpackage.xd30
    public final tfg a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ud30) && this.a.equals(((ud30) obj).a);
    }

    public final int hashCode() {
        return this.a.b.hashCode();
    }

    public final String toString() {
        return cy3.j(this.a, "Cluster(stamps=", ")");
    }
}
