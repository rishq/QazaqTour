package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class mqg implements nqg {
    public final tfg a;
    public final boolean b;

    public mqg(tfg tfgVar, boolean z) {
        this.a = tfgVar;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mqg)) {
            return false;
        }
        mqg mqgVar = (mqg) obj;
        return this.a.equals(mqgVar.a) && this.b == mqgVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.b.hashCode() * 31);
    }

    public final String toString() {
        return "TrailSection(trailEntries=" + this.a + ", isNumbered=" + this.b + ")";
    }
}
