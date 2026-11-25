package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class inp implements jnp {
    public final gnp a;
    public final String b;
    public final String c;
    public final boolean d;

    public inp(String str, String str2, boolean z) {
        gnp gnpVar = gnp.TextBlockExpandable;
        gnpVar.getClass();
        this.a = gnpVar;
        this.b = str;
        this.c = str2;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof inp)) {
            return false;
        }
        inp inpVar = (inp) obj;
        return this.a == inpVar.a && this.b.equals(inpVar.b) && this.c.equals(inpVar.c) && this.d == inpVar.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        return "TextBlockExpandable(sectionType=" + this.a + ", title=" + tsi.S(this.b) + ", description=" + ml6.S(this.c) + ", expanded=" + this.d + ")";
    }
}
