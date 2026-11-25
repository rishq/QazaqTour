package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class xa60 {
    public final y660 a;
    public final int b;
    public final String c;
    public final String d;

    public /* synthetic */ xa60(y660 y660Var, int i, String str, String str2) {
        this.a = y660Var;
        this.b = i;
        this.c = str;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof xa60)) {
            return false;
        }
        xa60 xa60Var = (xa60) obj;
        return this.a == xa60Var.a && this.b == xa60Var.b && this.c.equals(xa60Var.c) && this.d.equals(xa60Var.d);
    }

    public final int hashCode() {
        return Objects.hash(this.a, Integer.valueOf(this.b), this.c, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("(status=");
        sb.append(this.a);
        sb.append(", keyId=");
        sb.append(this.b);
        sb.append(", keyType='");
        return rr4.r(sb, this.c, "', keyPrefix='", this.d, "')");
    }
}
