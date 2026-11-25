package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qms implements p73 {
    public final mm6 b;
    public final String c;

    public qms(mm6 mm6Var, String str) {
        mm6Var.getClass();
        this.b = mm6Var;
        this.c = str;
    }

    public static qms c(qms qmsVar, mm6 mm6Var, String str, int i) {
        if ((i & 1) != 0) {
            mm6Var = qmsVar.b;
        }
        if ((i & 2) != 0) {
            str = qmsVar.c;
        }
        mm6Var.getClass();
        str.getClass();
        return new qms(mm6Var, str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qms)) {
            return false;
        }
        qms qmsVar = (qms) obj;
        return this.b == qmsVar.b && this.c.equals(qmsVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        return "ReferralInviteViewState(copyLinkButtonState=" + this.b + ", referralLink=" + this.c + ")";
    }
}
