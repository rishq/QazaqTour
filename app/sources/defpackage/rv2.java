package defpackage;

import java.util.StringJoiner;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class rv2 {
    public final ww a;
    public final chg b;
    public final short c;

    /* JADX WARN: Multi-variable type inference failed */
    public rv2(ww wwVar, chg chgVar, int i) {
        if (wwVar == null) {
            k530.j("Null aggregation");
            throw null;
        }
        this.a = wwVar;
        if (chgVar == null) {
            k530.j("Null attributesProcessor");
            throw null;
        }
        this.b = chgVar;
        this.c = i;
    }

    public static fj20 a() {
        fj20 fj20Var = new fj20();
        fj20Var.a = mk8.a;
        fj20Var.b = chg.o;
        fj20Var.c = (short) 2000;
        return fj20Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof rv2)) {
            return false;
        }
        rv2 rv2Var = (rv2) obj;
        return this.a.equals(rv2Var.a) && this.b.equals(rv2Var.b) && this.c == rv2Var.c;
    }

    public final int hashCode() {
        return this.c ^ ((((((1000003 * 1000003) * 1000003) ^ this.a.hashCode()) * 1000003) ^ this.b.hashCode()) * 1000003);
    }

    public final String toString() {
        StringJoiner stringJoiner = new StringJoiner(", ", "View{", "}");
        stringJoiner.add("aggregation=" + this.a);
        stringJoiner.add("attributesProcessor=" + this.b);
        stringJoiner.add("cardinalityLimit=" + ((int) this.c));
        return stringJoiner.toString();
    }
}
