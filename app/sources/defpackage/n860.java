package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class n860 extends v760 {
    public final int a;
    public final m860 b;

    public n860(int i, m860 m860Var) {
        this.a = i;
        this.b = m860Var;
    }

    @Override // defpackage.d760
    public final boolean a() {
        return this.b != m860.f;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof n860)) {
            return false;
        }
        n860 n860Var = (n860) obj;
        return n860Var.a == this.a && n860Var.b == this.b;
    }

    public final int hashCode() {
        return Objects.hash(n860.class, Integer.valueOf(this.a), 12, 16, this.b);
    }

    public final String toString() {
        return d6e.q(u.u("AesGcm Parameters (variant: ", String.valueOf(this.b), ", 12-byte IV, 16-byte tag, and "), "-byte key)", this.a);
    }
}
