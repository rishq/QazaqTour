package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class i5x implements l5x {
    public final cpy a;

    public i5x(cpy cpyVar) {
        this.a = cpyVar;
    }

    @Override // defpackage.l5x
    public final String a(rk5 rk5Var) {
        wce wceVar = (wce) rk5Var;
        wceVar.F0(-48148543);
        String strC = this.a.c(wceVar, 0);
        wceVar.w(false);
        return strC;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i5x) && this.a.equals(((i5x) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }

    public final String toString() {
        return sh5.q("Unresolved(text=", this.a, ", label=null)");
    }
}
