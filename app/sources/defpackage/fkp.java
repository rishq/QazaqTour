package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class fkp implements gkp {
    public final String a;
    public final String b;
    public final x8g c;
    public final e9g d;
    public final String e;

    public fkp(String str, String str2, x8g x8gVar, e9g e9gVar, String str3) {
        this.a = str;
        this.b = str2;
        this.c = x8gVar;
        this.d = e9gVar;
        this.e = str3;
    }

    @Override // defpackage.gkp
    public final String a() {
        return this.b;
    }

    @Override // defpackage.gkp
    public final e9g b() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fkp)) {
            return false;
        }
        fkp fkpVar = (fkp) obj;
        return this.a.equals(fkpVar.a) && this.b.equals(fkpVar.b) && this.c.equals(fkpVar.c) && this.d.equals(fkpVar.d) && this.e.equals(fkpVar.e);
    }

    @Override // defpackage.gkp
    public final x8g getIcon() {
        return this.c;
    }

    @Override // defpackage.gkp
    public final String getTitle() {
        return this.a;
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + fbu.a(this.a.hashCode() * 31, 31, this.b)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("ParkPass(title=", this.a, ", subtitle=", this.b, ", icon=");
        sbW.append(this.c);
        sbW.append(", iconStyle=");
        sbW.append(this.d);
        sbW.append(", href=");
        return u.p(sbW, this.e, ")");
    }
}
