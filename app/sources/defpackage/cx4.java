package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cx4 {
    public final boolean a;
    public final int b;
    public final int c;
    public final String d;
    public final String e;

    public cx4(int i, int i2, String str, String str2, boolean z) {
        this.a = z;
        this.b = i;
        this.c = i2;
        this.d = str;
        this.e = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cx4)) {
            return false;
        }
        cx4 cx4Var = (cx4) obj;
        return this.a == cx4Var.a && this.b == cx4Var.b && this.c == cx4Var.c && this.d.equals(cx4Var.d) && this.e.equals(cx4Var.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + fbu.a(d6e.a(this.c, d6e.a(this.b, Boolean.hashCode(this.a) * 31, 31), 31), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CollaboratorPageInfo(hasNextPage=");
        sb.append(this.a);
        sb.append(", itemCount=");
        sb.append(this.b);
        sb.append(", totalItemCount=");
        jwo.n(this.c, ", prevCursor=", this.d, ", nextCursor=", sb);
        return u.p(sb, this.e, ")");
    }
}
