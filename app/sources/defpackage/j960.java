package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class j960 extends v760 {
    public final y660 a;
    public final String b;
    public final i960 c;
    public final v760 d;

    public j960(y660 y660Var, String str, i960 i960Var, v760 v760Var) {
        this.a = y660Var;
        this.b = str;
        this.c = i960Var;
        this.d = v760Var;
    }

    @Override // defpackage.d760
    public final boolean a() {
        return this.a != y660.h;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j960) {
            j960 j960Var = (j960) obj;
            return j960Var.c == this.c && j960Var.d.equals(this.d) && j960Var.b.equals(this.b) && j960Var.a == this.a;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(j960.class, this.b, this.c, this.d, this.a);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.c);
        String strValueOf2 = String.valueOf(this.d);
        String strValueOf3 = String.valueOf(this.a);
        StringBuilder sb = new StringBuilder("LegacyKmsEnvelopeAead Parameters (kekUri: ");
        rr4.B(sb, this.b, ", dekParsingStrategy: ", strValueOf, ", dekParametersForNewKeys: ");
        return rr4.r(sb, strValueOf2, ", variant: ", strValueOf3, ")");
    }
}
