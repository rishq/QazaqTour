package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ff20 {
    public boolean a;
    public boolean b;

    public final boolean a() {
        return this.b;
    }

    public final boolean b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ff20)) {
            return false;
        }
        ff20 ff20Var = (ff20) obj;
        return this.a == ff20Var.a && this.b == ff20Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return yjx.k("VerifierAddPointStats(isOffTrack=", this.a, ", verifyStateChanged=", this.b, ")");
    }
}
