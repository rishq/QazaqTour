package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class d960 extends v760 {
    public final String a;
    public final tx9 b;

    public d960(String str, tx9 tx9Var) {
        this.a = str;
        this.b = tx9Var;
    }

    @Override // defpackage.d760
    public final boolean a() {
        return this.b != tx9.g;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d960) {
            d960 d960Var = (d960) obj;
            return d960Var.a.equals(this.a) && d960Var.b == this.b;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(d960.class, this.a, this.b);
    }

    public final String toString() {
        return rr4.r(new StringBuilder("LegacyKmsAead Parameters (keyUri: "), this.a, ", variant: ", this.b.c, ")");
    }
}
