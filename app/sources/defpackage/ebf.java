package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ebf {
    public final long a;
    public final String b;
    public final String c;
    public final dbf d;

    public ebf(long j, String str, String str2, dbf dbfVar) {
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = dbfVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ebf)) {
            return false;
        }
        ebf ebfVar = (ebf) obj;
        return this.a == ebfVar.a && this.b.equals(ebfVar.b) && this.c.equals(ebfVar.c) && this.d.equals(ebfVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + fbu.a(fbu.a(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "GuidePhoto(id=", ", createdAt=", this.b);
        sbS.append(", imgUrl=");
        sbS.append(this.c);
        sbS.append(", user=");
        sbS.append(this.d);
        sbS.append(")");
        return sbS.toString();
    }
}
