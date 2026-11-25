package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class va60 extends d760 {
    public final tb60 a;

    public va60(tb60 tb60Var) {
        this.a = tb60Var;
    }

    @Override // defpackage.d760
    public final boolean a() {
        return ((we60) this.a.d).C() != qf60.RAW;
    }

    public final boolean equals(Object obj) {
        we60 we60Var = (we60) this.a.d;
        if (!(obj instanceof va60)) {
            return false;
        }
        tb60 tb60Var = ((va60) obj).a;
        qf60 qf60VarC = we60Var.C();
        we60 we60Var2 = (we60) tb60Var.d;
        return qf60VarC.equals(we60Var2.C()) && we60Var.E().equals(we60Var2.E()) && we60Var.D().equals(we60Var2.D());
    }

    public final int hashCode() {
        tb60 tb60Var = this.a;
        return Objects.hash((we60) tb60Var.d, (qg60) tb60Var.c);
    }

    public final String toString() {
        String str;
        we60 we60Var = (we60) this.a.d;
        String strE = we60Var.E();
        int iOrdinal = we60Var.C().ordinal();
        if (iOrdinal == 1) {
            str = "TINK";
        } else if (iOrdinal == 2) {
            str = "LEGACY";
        } else if (iOrdinal != 3) {
            str = iOrdinal != 4 ? "UNKNOWN" : "CRUNCHY";
        } else {
            str = "RAW";
        }
        return u.k("(typeUrl=", strE, ", outputPrefixType=", str, ")");
    }
}
