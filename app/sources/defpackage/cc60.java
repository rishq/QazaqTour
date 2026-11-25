package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class cc60 extends nc60 {
    public final int a;
    public final int b;
    public final i860 c;

    public cc60(int i, int i2, i860 i860Var) {
        this.a = i;
        this.b = i2;
        this.c = i860Var;
    }

    @Override // defpackage.d760
    public final boolean a() {
        return this.c != i860.i;
    }

    public final int b() {
        i860 i860Var = i860.i;
        int i = this.b;
        i860 i860Var2 = this.c;
        if (i860Var2 == i860Var) {
            return i;
        }
        if (i860Var2 == i860.f || i860Var2 == i860.g || i860Var2 == i860.h) {
            return i + 5;
        }
        k530.f("Unknown variant");
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof cc60)) {
            return false;
        }
        cc60 cc60Var = (cc60) obj;
        return cc60Var.a == this.a && cc60Var.b() == b() && cc60Var.c == this.c;
    }

    public final int hashCode() {
        return Objects.hash(cc60.class, Integer.valueOf(this.a), Integer.valueOf(this.b), this.c);
    }

    public final String toString() {
        StringBuilder sbU = u.u("AES-CMAC Parameters (variant: ", String.valueOf(this.c), ", ");
        sbU.append(this.b);
        sbU.append("-byte tags, and ");
        return d6e.q(sbU, "-byte key)", this.a);
    }
}
