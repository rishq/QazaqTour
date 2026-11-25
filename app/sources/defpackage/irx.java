package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class irx implements mrx {
    public final xf4 a;

    public irx(xf4 xf4Var) {
        this.a = xf4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof irx) && this.a.equals(((irx) obj).a);
    }

    @Override // defpackage.mrx
    public final String getKey() {
        return "challenges";
    }

    public final int hashCode() {
        return this.a.a.hashCode();
    }

    public final String toString() {
        return "Challenges(viewState=" + this.a + ")";
    }
}
