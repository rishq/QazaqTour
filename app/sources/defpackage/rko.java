package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rko implements tko {
    public final String a;
    public final double b;

    public rko(String str, double d) {
        this.a = str;
        this.b = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof rko) {
            rko rkoVar = (rko) obj;
            return this.a.equals(rkoVar.a) && Double.compare(this.b, rkoVar.b) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Double.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return u.k("SetOpacity(id=", iho.a(this.a), ", opacity=", qio.a(this.b), ")");
    }
}
