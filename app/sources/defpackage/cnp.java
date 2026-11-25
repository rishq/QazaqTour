package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class cnp implements jnp {
    public final gnp a;
    public final String b;

    public cnp(String str) {
        gnp gnpVar = gnp.Header;
        gnpVar.getClass();
        this.a = gnpVar;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cnp)) {
            return false;
        }
        cnp cnpVar = (cnp) obj;
        return this.a == cnpVar.a && this.b.equals(cnpVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Header(sectionType=" + this.a + ", title=" + tsi.S(this.b) + ")";
    }
}
