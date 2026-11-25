package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class s960 extends v760 {
    public final d860 a;

    public s960(d860 d860Var) {
        this.a = d860Var;
    }

    @Override // defpackage.d760
    public final boolean a() {
        return this.a != d860.i;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof s960) && ((s960) obj).a == this.a;
    }

    public final int hashCode() {
        return Objects.hash(s960.class, this.a);
    }

    public final String toString() {
        return d6e.B("XChaCha20Poly1305 Parameters (variant: ", this.a.c, ")");
    }
}
