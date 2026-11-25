package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class bnp implements jnp {
    public final gnp a;
    public final boolean b;

    public bnp(boolean z) {
        gnp gnpVar = gnp.Divider;
        gnpVar.getClass();
        this.a = gnpVar;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bnp)) {
            return false;
        }
        bnp bnpVar = (bnp) obj;
        return this.a == bnpVar.a && this.b == bnpVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Divider(sectionType=" + this.a + ", padding=" + this.b + ")";
    }
}
