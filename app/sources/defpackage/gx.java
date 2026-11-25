package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gx extends x0 {
    public final long d;
    public final int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gx(long j, int i) {
        super(ax8.m, (byte) 2);
        zfx.a.getClass();
        mx8 mx8Var = mx8.a;
        this.d = j;
        this.e = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gx)) {
            return false;
        }
        gx gxVar = (gx) obj;
        return this.d == gxVar.d && this.e == gxVar.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + (Long.hashCode(this.d) * 31);
    }

    @Override // defpackage.x0
    public final String toString() {
        StringBuilder sbN = yjx.n(this.d, "TrialBanner(timeLeft=", ", stringRes=", this.e);
        sbN.append(")");
        return sbN.toString();
    }
}
