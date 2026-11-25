package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class lc60 extends nc60 {
    public final int a;
    public final int b;
    public final kc60 c;
    public final jc60 d;

    public lc60(int i, int i2, kc60 kc60Var, jc60 jc60Var) {
        this.a = i;
        this.b = i2;
        this.c = kc60Var;
        this.d = jc60Var;
    }

    @Override // defpackage.d760
    public final boolean a() {
        return this.c != kc60.e;
    }

    public final int b() {
        kc60 kc60Var = kc60.e;
        int i = this.b;
        kc60 kc60Var2 = this.c;
        if (kc60Var2 == kc60Var) {
            return i;
        }
        if (kc60Var2 == kc60.b || kc60Var2 == kc60.c || kc60Var2 == kc60.d) {
            return i + 5;
        }
        k530.f("Unknown variant");
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof lc60)) {
            return false;
        }
        lc60 lc60Var = (lc60) obj;
        return lc60Var.a == this.a && lc60Var.b() == b() && lc60Var.c == this.c && lc60Var.d == this.d;
    }

    public final int hashCode() {
        return Objects.hash(lc60.class, Integer.valueOf(this.a), Integer.valueOf(this.b), this.c, this.d);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("HMAC Parameters (variant: ", String.valueOf(this.c), ", hashType: ", String.valueOf(this.d), ", ");
        sbW.append(this.b);
        sbW.append("-byte tags, and ");
        return d6e.q(sbW, "-byte key)", this.a);
    }
}
