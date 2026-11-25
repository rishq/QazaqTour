package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class hci implements jci {
    public final rci a;

    public hci(rci rciVar) {
        this.a = rciVar;
    }

    @Override // defpackage.jci
    public final yl3 a(rk5 rk5Var) {
        wce wceVar = (wce) rk5Var;
        wceVar.F0(-423786476);
        wceVar.w(false);
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof hci) && this.a.equals(((hci) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Brush(brush=" + this.a + ")";
    }
}
