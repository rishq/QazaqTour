package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class it4 {
    public final String a;
    public final String b;
    public final ay c;

    public it4(String str, String str2, ay ayVar) {
        this.a = str;
        this.b = str2;
        this.c = ayVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof it4)) {
            return false;
        }
        it4 it4Var = (it4) obj;
        return this.a.equals(it4Var.a) && this.b.equals(it4Var.b) && this.c == it4Var.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.a(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("CollabListAlertDialog(title=", this.a, ", description=", this.b, ", type=");
        sbW.append(this.c);
        sbW.append(")");
        return sbW.toString();
    }
}
