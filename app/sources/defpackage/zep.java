package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zep {
    public final String a;
    public final String b;
    public final yep c;
    public final String d;

    public zep(String str, String str2, yep yepVar, String str3) {
        this.a = str;
        this.b = str2;
        this.c = yepVar;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zep)) {
            return false;
        }
        zep zepVar = (zep) obj;
        return this.a.equals(zepVar.a) && this.b.equals(zepVar.b) && this.c == zepVar.c && this.d.equals(zepVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + fbu.a(this.a.hashCode() * 31, 31, this.b)) * 31);
    }

    public final String toString() {
        String strS = tsi.S(this.a);
        String strS2 = ml6.S(this.b);
        String strJ = uf30.J(this.d);
        StringBuilder sbW = rr4.w("ParkLink(title=", strS, ", description=", strS2, ", rel=");
        sbW.append(this.c);
        sbW.append(", href=");
        sbW.append(strJ);
        sbW.append(")");
        return sbW.toString();
    }
}
