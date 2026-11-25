package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nf4 {
    public static final tjf c;
    public static final nf4 d;
    public final tfg a;
    public final l3w b;

    static {
        tjf tjfVar = new tjf(new bpy(R.string.challenges_share_share_achievement_title), null, tjf.d);
        c = tjfVar;
        d = new nf4(isg.H(new jf4[0]), new j3w(tjfVar));
    }

    public nf4(tfg tfgVar, l3w l3wVar) {
        this.a = tfgVar;
        this.b = l3wVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nf4)) {
            return false;
        }
        nf4 nf4Var = (nf4) obj;
        return this.a.equals(nf4Var.a) && this.b.equals(nf4Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.b.hashCode() * 31);
    }

    public final String toString() {
        return "ChallengeShareViewState(items=" + this.a + ", shareViewState=" + this.b + ")";
    }
}
