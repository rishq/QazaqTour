package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class xsv {
    public final String a;
    public final String b;
    public final long c;
    public final lbr d;
    public final boolean e;
    public final f7i f;
    public final int g;
    public final int h;

    public xsv(String str, String str2, long j, lbr lbrVar, boolean z, f7i f7iVar, int i, int i2) {
        lbrVar.getClass();
        f7iVar.getClass();
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = lbrVar;
        this.e = z;
        this.f = f7iVar;
        this.g = i;
        this.h = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xsv)) {
            return false;
        }
        xsv xsvVar = (xsv) obj;
        return this.a.equals(xsvVar.a) && this.b.equals(xsvVar.b) && this.c == xsvVar.c && this.d == xsvVar.d && this.e == xsvVar.e && this.f == xsvVar.f && this.g == xsvVar.g && this.h == xsvVar.h;
    }

    public final int hashCode() {
        return Integer.hashCode(this.h) + d6e.a(this.g, (this.f.hashCode() + jg3.b((this.d.hashCode() + u.b(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c)) * 31, 31, this.e)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("SessionPartToken(sessionPartId=", this.a, ", userSessionId=", this.b, ", startTime=");
        sbW.append(this.c);
        sbW.append(", processState=");
        sbW.append(this.d);
        sbW.append(", isColdStart=");
        sbW.append(this.e);
        sbW.append(", startType=");
        sbW.append(this.f);
        fbu.r(this.g, this.h, ", userSessionPartIndex=", ", sessionPartNumber=", sbW);
        sbW.append(")");
        return sbW.toString();
    }
}
