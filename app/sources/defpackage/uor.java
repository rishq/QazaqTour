package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class uor {
    public static final uor c = new uor(isg.H(new joh[0]));
    public final tfg a;
    public final boolean b;

    public uor(tfg tfgVar) {
        this.a = tfgVar;
        this.b = !tfgVar.b.isEmpty();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof uor) && this.a.equals(((uor) obj).a);
    }

    public final int hashCode() {
        return this.a.b.hashCode();
    }

    public final String toString() {
        return cy3.j(this.a, "PublicLandsLegendViewState(selectedManagers=", ")");
    }
}
