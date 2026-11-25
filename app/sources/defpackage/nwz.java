package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nwz implements owz {
    public final long a;
    public final gr0 b;

    public nwz(long j, gr0 gr0Var) {
        this.a = j;
        this.b = gr0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nwz)) {
            return false;
        }
        nwz nwzVar = (nwz) obj;
        return v30.b(this.a, nwzVar.a) && this.b == nwzVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Visible(trailRemoteId=" + v30.d(this.a) + ", trailDifficultyChipValue=" + this.b + ")";
    }
}
