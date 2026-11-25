package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fdi {
    public final String a;
    public final String b;
    public final String c;
    public final ddi d;

    public fdi(String str, String str2, String str3, ddi ddiVar) {
        ddiVar.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = ddiVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fdi)) {
            return false;
        }
        fdi fdiVar = (fdi) obj;
        return this.a.equals(fdiVar.a) && this.b.equals(fdiVar.b) && this.c.equals(fdiVar.c) && this.d == fdiVar.d;
    }

    public final int hashCode() {
        return this.d.hashCode() + fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("Link(title=", this.a, ", description=", this.b, ", href=");
        sbW.append(this.c);
        sbW.append(", type=");
        sbW.append(this.d);
        sbW.append(")");
        return sbW.toString();
    }
}
