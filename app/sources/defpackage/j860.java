package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class j860 extends v760 {
    public final int a;
    public final int b;
    public final i860 c;

    public j860(int i, int i2, i860 i860Var) {
        this.a = i;
        this.b = i2;
        this.c = i860Var;
    }

    @Override // defpackage.d760
    public final boolean a() {
        return this.c != i860.e;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof j860)) {
            return false;
        }
        j860 j860Var = (j860) obj;
        return j860Var.a == this.a && j860Var.b == this.b && j860Var.c == this.c;
    }

    public final int hashCode() {
        return Objects.hash(j860.class, Integer.valueOf(this.a), Integer.valueOf(this.b), 16, this.c);
    }

    public final String toString() {
        StringBuilder sbU = u.u("AesEax Parameters (variant: ", String.valueOf(this.c), ", ");
        sbU.append(this.b);
        sbU.append("-byte IV, 16-byte tag, and ");
        return d6e.q(sbU, "-byte key)", this.a);
    }
}
