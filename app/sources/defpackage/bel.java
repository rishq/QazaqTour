package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class bel implements fel {
    public final tfg a;
    public final cc10 b;

    public bel(tfg tfgVar, cc10 cc10Var) {
        this.a = tfgVar;
        this.b = cc10Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bel)) {
            return false;
        }
        bel belVar = (bel) obj;
        return this.a.equals(belVar.a) && this.b.equals(belVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.b.hashCode() * 31);
    }

    public final String toString() {
        return "Ready(trails=" + this.a + ", formatter=" + this.b + ")";
    }
}
