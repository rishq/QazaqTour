package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class a3v {
    public final cpy a;
    public final tfg b;

    public a3v(tfg tfgVar, cpy cpyVar) {
        this.a = cpyVar;
        this.b = tfgVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a3v)) {
            return false;
        }
        a3v a3vVar = (a3v) obj;
        return this.a.equals(a3vVar.a) && this.b.equals(a3vVar.b);
    }

    public final int hashCode() {
        return this.b.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "SearchHintViewState(staticText=" + this.a + ", spinnerText=" + this.b + ")";
    }
}
