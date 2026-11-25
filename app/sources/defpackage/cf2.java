package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cf2 extends nf2 {
    public final mm2 b;

    public cf2(mm2 mm2Var) {
        this.b = mm2Var;
    }

    public final mm2 a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof cf2) && this.b.equals(((cf2) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "ThirdPartyAssociatedAccount(thirdParty=" + this.b + ")";
    }
}
