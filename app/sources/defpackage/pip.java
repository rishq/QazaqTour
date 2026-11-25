package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class pip {
    public static final pip e = new pip(0, "", "", "");
    public final String a;
    public final String b;
    public final String c;
    public final long d;

    public pip(long j, String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof pip) {
            pip pipVar = (pip) obj;
            return this.a.equals(pipVar.a) && this.b.equals(pipVar.b) && this.c.equals(pipVar.c) && this.d == pipVar.d;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        String strS = tsi.S(this.a);
        String strS2 = ml6.S(this.b);
        return rr4.r(rr4.w("ParkPhoto(title=", strS, ", description=", strS2, ", photoHash="), d6e.B("PhotoHash(value=", this.c, ")"), ", id=", pjf.W(this.d), ")");
    }
}
