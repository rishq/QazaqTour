package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ekp implements gkp {
    public final String a;
    public final String b;
    public final x8g c;
    public final e9g d;

    public ekp(String str, String str2, x8g x8gVar, e9g e9gVar) {
        this.a = str;
        this.b = str2;
        this.c = x8gVar;
        this.d = e9gVar;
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
        if (!(obj instanceof ekp)) {
            return false;
        }
        ekp ekpVar = (ekp) obj;
        return this.a.equals(ekpVar.a) && this.b.equals(ekpVar.b) && this.c.equals(ekpVar.c) && this.d.equals(ekpVar.d);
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
        return this.d.hashCode() + ((this.c.hashCode() + fbu.a(this.a.hashCode() * 31, 31, this.b)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("LowCellService(title=", this.a, ", subtitle=", this.b, ", icon=");
        sbW.append(this.c);
        sbW.append(", iconStyle=");
        sbW.append(this.d);
        sbW.append(")");
        return sbW.toString();
    }
}
