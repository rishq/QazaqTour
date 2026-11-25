package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ayw extends byw {
    public final String a;
    public final String b;
    public final int c;
    public final String d;

    public ayw(String str, int i, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ayw)) {
            return false;
        }
        ayw aywVar = (ayw) obj;
        return this.a.equals(aywVar.a) && this.b.equals(aywVar.b) && this.c == aywVar.c && this.d.equals(aywVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + d6e.a(this.c, fbu.a(this.a.hashCode() * 31, 31, this.b), 31);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("SplitsModel(formattedCount=", this.a, ", formattedPace=", this.b, ", progress=");
        sbW.append(this.c);
        sbW.append(", formattedGain=");
        sbW.append(this.d);
        sbW.append(")");
        return sbW.toString();
    }
}
