package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class u860 extends v760 {
    public final int a;
    public final t860 b;

    public u860(int i, t860 t860Var) {
        this.a = i;
        this.b = t860Var;
    }

    @Override // defpackage.d760
    public final boolean a() {
        return this.b != t860.f;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof u860)) {
            return false;
        }
        u860 u860Var = (u860) obj;
        return u860Var.a == this.a && u860Var.b == this.b;
    }

    public final int hashCode() {
        return Objects.hash(u860.class, Integer.valueOf(this.a), this.b);
    }

    public final String toString() {
        return d6e.q(u.u("AesGcmSiv Parameters (variant: ", String.valueOf(this.b), ", "), "-byte key)", this.a);
    }
}
