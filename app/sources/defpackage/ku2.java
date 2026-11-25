package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ku2 {
    public final xx9 a;
    public final xx9 b;
    public final int c;
    public final ArrayList d;

    public ku2(xx9 xx9Var, xx9 xx9Var2, int i, ArrayList arrayList) {
        this.a = xx9Var;
        this.b = xx9Var2;
        this.c = i;
        this.d = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ku2) {
            ku2 ku2Var = (ku2) obj;
            if (this.a == ku2Var.a && this.b == ku2Var.b && this.c == ku2Var.c && this.d.equals(ku2Var.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.d.hashCode() ^ ((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("In{edge=");
        sb.append(this.a);
        sb.append(", postviewEdge=");
        sb.append(this.b);
        sb.append(", inputFormat=");
        sb.append(this.c);
        sb.append(", outputFormats=");
        return jwo.k("}", sb, this.d);
    }
}
