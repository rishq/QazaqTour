package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class llz implements nlz {
    public final boolean a;
    public final aw0 b;

    public llz(boolean z, aw0 aw0Var) {
        this.a = z;
        this.b = aw0Var;
    }

    @Override // defpackage.nlz
    public final aw0 a() {
        return this.b;
    }

    @Override // defpackage.nlz
    public final boolean b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof llz)) {
            return false;
        }
        llz llzVar = (llz) obj;
        return this.a == llzVar.a && this.b == llzVar.b;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.a) * 31;
        aw0 aw0Var = this.b;
        return iHashCode + (aw0Var == null ? 0 : aw0Var.hashCode());
    }

    public final String toString() {
        return "OpenTrail(isOnFirstInstall=" + this.a + ", actionValue=" + this.b + ")";
    }
}
