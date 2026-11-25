package defpackage;

import java.security.GeneralSecurityException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class p960 extends v760 {
    public final c860 a;
    public final int b;

    public p960(c860 c860Var, int i) {
        this.a = c860Var;
        this.b = i;
    }

    public static p960 b(c860 c860Var, int i) throws GeneralSecurityException {
        if (i >= 8 && i <= 12) {
            return new p960(c860Var, i);
        }
        vf30.h("Salt size must be between 8 and 12 bytes");
        return null;
    }

    @Override // defpackage.d760
    public final boolean a() {
        return this.a != c860.j;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof p960)) {
            return false;
        }
        p960 p960Var = (p960) obj;
        return p960Var.a == this.a && p960Var.b == this.b;
    }

    public final int hashCode() {
        return Objects.hash(p960.class, this.a, Integer.valueOf(this.b));
    }

    public final String toString() {
        return d6e.q(u.u("X-AES-GCM Parameters (variant: ", this.a.c, "salt_size_bytes: "), ")", this.b);
    }
}
