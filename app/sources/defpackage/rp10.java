package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rp10 implements sp10 {
    public final tfg b;
    public final bm10 c;
    public final np10 d;

    public rp10(tfg tfgVar, bm10 bm10Var, np10 np10Var) {
        this.b = tfgVar;
        this.c = bm10Var;
        this.d = np10Var;
    }

    public static rp10 c(rp10 rp10Var, tfg tfgVar, bm10 bm10Var, np10 np10Var, int i) {
        if ((i & 1) != 0) {
            tfgVar = rp10Var.b;
        }
        if ((i & 2) != 0) {
            bm10Var = rp10Var.c;
        }
        if ((i & 4) != 0) {
            np10Var = rp10Var.d;
        }
        rp10Var.getClass();
        bm10Var.getClass();
        np10Var.getClass();
        return new rp10(tfgVar, bm10Var, np10Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rp10)) {
            return false;
        }
        rp10 rp10Var = (rp10) obj;
        return this.b.equals(rp10Var.b) && this.c.equals(rp10Var.c) && this.d.equals(rp10Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + (this.b.b.hashCode() * 31)) * 31);
    }

    @Override // defpackage.sp10
    public final tfg i() {
        return this.b;
    }

    @Override // defpackage.sp10
    public final np10 l() {
        return this.d;
    }

    public final String toString() {
        return "MiniSheet(inlineComponents=" + this.b + ", footer=" + this.c + ", displayOptions=" + this.d + ")";
    }
}
