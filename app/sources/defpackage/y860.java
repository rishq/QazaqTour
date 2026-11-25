package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class y860 extends v760 {
    public final x860 a;

    public y860(x860 x860Var) {
        this.a = x860Var;
    }

    @Override // defpackage.d760
    public final boolean a() {
        return this.a != x860.f;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof y860) && ((y860) obj).a == this.a;
    }

    public final int hashCode() {
        return Objects.hash(y860.class, this.a);
    }

    public final String toString() {
        return d6e.B("ChaCha20Poly1305 Parameters (variant: ", this.a.c, ")");
    }
}
