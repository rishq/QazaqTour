package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class pmb implements qmb {
    public final k6a a;
    public final lmb b;
    public final jmb c;
    public final imb d;

    public pmb(k6a k6aVar, lmb lmbVar, jmb jmbVar, imb imbVar) {
        this.a = k6aVar;
        this.b = lmbVar;
        this.c = jmbVar;
        this.d = imbVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pmb)) {
            return false;
        }
        pmb pmbVar = (pmb) obj;
        return this.a.equals(pmbVar.a) && this.b.equals(pmbVar.b) && this.c.equals(pmbVar.c) && this.d.equals(pmbVar.d);
    }

    public final int hashCode() {
        return this.d.a.a.hashCode() + ((this.c.a.hashCode() + ((this.b.a.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Visible(banner=" + this.a + ", onShown=" + this.b + ", onDismiss=" + this.c + ", onCtaClick=" + this.d + ")";
    }
}
