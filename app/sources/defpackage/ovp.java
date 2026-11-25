package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ovp {
    public final cpy a;
    public final cpy b;

    public ovp(cpy cpyVar, cpy cpyVar2) {
        this.a = cpyVar;
        this.b = cpyVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ovp)) {
            return false;
        }
        ovp ovpVar = (ovp) obj;
        return this.a.equals(ovpVar.a) && this.b.equals(ovpVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Label(full=" + this.a + ", abbreviation=" + this.b + ")";
    }
}
