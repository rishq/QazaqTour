package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class z62 {
    public final long a;
    public final String b;
    public final String c;
    public final vh6 d;

    public z62(long j, String str, String str2, vh6 vh6Var) {
        vh6Var.getClass();
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = vh6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z62)) {
            return false;
        }
        z62 z62Var = (z62) obj;
        return this.a == z62Var.a && this.b.equals(z62Var.b) && this.c.equals(z62Var.c) && this.d == z62Var.d;
    }

    public final int hashCode() {
        return this.d.hashCode() + fbu.a(fbu.a(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "AssociatedRecording(remoteId=", ", slug=", this.b);
        sbS.append(", name=");
        sbS.append(this.c);
        sbS.append(", contentPrivacy=");
        sbS.append(this.d);
        sbS.append(")");
        return sbS.toString();
    }
}
