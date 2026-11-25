package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class vgp implements ehp {
    public final String a;
    public final String b;
    public final String c;
    public final wgp d = wgp.ParkPass;

    public vgp(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vgp)) {
            return false;
        }
        vgp vgpVar = (vgp) obj;
        return this.a.equals(vgpVar.a) && this.b.equals(vgpVar.b) && this.c.equals(vgpVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.a(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        String strS = tsi.S(this.a);
        String strS2 = thj.S(this.b);
        return u.p(rr4.w("ParkPass(title=", strS, ", subtitle=", strS2, ", href="), uf30.J(this.c), ")");
    }
}
