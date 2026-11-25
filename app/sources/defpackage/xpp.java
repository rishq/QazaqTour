package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xpp implements ypp {
    public final tfg b;

    public xpp(tfg tfgVar) {
        this.b = tfgVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof xpp) && this.b.equals(((xpp) obj).b);
    }

    public final int hashCode() {
        return this.b.b.hashCode();
    }

    public final String toString() {
        return cy3.j(this.b, "Ready(sections=", ")");
    }
}
