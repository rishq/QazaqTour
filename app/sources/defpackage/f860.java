package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class f860 extends v760 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final d860 e;
    public final c860 f;

    public f860(int i, int i2, int i3, int i4, d860 d860Var, c860 c860Var) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = d860Var;
        this.f = c860Var;
    }

    @Override // defpackage.d760
    public final boolean a() {
        return this.e != d860.f;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof f860)) {
            return false;
        }
        f860 f860Var = (f860) obj;
        return f860Var.a == this.a && f860Var.b == this.b && f860Var.c == this.c && f860Var.d == this.d && f860Var.e == this.e && f860Var.f == this.f;
    }

    public final int hashCode() {
        return Objects.hash(f860.class, Integer.valueOf(this.a), Integer.valueOf(this.b), Integer.valueOf(this.c), Integer.valueOf(this.d), this.e, this.f);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("AesCtrHmacAead Parameters (variant: ", String.valueOf(this.e), ", hashType: ", String.valueOf(this.f), ", ");
        sbW.append(this.c);
        sbW.append("-byte IV, and ");
        sbW.append(this.d);
        sbW.append("-byte tags, and ");
        sbW.append(this.a);
        sbW.append("-byte AES key, and ");
        return d6e.q(sbW, "-byte HMAC key)", this.b);
    }
}
