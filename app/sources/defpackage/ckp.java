package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ckp implements qkp {
    public final String a;
    public final bkp b;
    public final String c;
    public final String d;
    public final int e;

    public ckp(String str, bkp bkpVar, String str2, String str3, int i) {
        bkpVar.getClass();
        this.a = str;
        this.b = bkpVar;
        this.c = str2;
        this.d = str3;
        this.e = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ckp)) {
            return false;
        }
        ckp ckpVar = (ckp) obj;
        return this.a.equals(ckpVar.a) && this.b == ckpVar.b && this.c.equals(ckpVar.c) && this.d.equals(ckpVar.d) && this.e == ckpVar.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + fbu.a(fbu.a((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AlertBanner(title=");
        sb.append(this.a);
        sb.append(", type=");
        sb.append(this.b);
        sb.append(", heading=");
        rr4.B(sb, this.c, ", subHeading=", this.d, ", alertCount=");
        return d6e.q(sb, ")", this.e);
    }
}
