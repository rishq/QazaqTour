package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class o4p {
    public final long a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;

    public o4p(String str, String str2, String str3, String str4, long j) {
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o4p)) {
            return false;
        }
        o4p o4pVar = (o4p) obj;
        return this.a == o4pVar.a && this.b.equals(o4pVar.b) && this.c.equals(o4pVar.c) && this.d.equals(o4pVar.d) && this.e.equals(o4pVar.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + fbu.a(fbu.a(fbu.a(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        String strJ = d6e.j(this.a, "AlertId(value=", ")");
        String strS = tsi.S(this.b);
        String strS2 = ml6.S(this.c);
        String strB = d6e.B("UpdatedDate(value=", this.d, ")");
        String strB2 = d6e.B("UpdatedTime(value=", this.e, ")");
        StringBuilder sbW = rr4.w("ParkAlert(alertId=", strJ, ", title=", strS, ", description=");
        rr4.B(sbW, strS2, ", updatedDate=", strB, ", updatedTime=");
        return u.p(sbW, strB2, ")");
    }
}
