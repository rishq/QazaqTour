package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class dpt implements thy {
    public final String b;

    public dpt(String str) {
        this.b = str;
    }

    @Override // defpackage.thy
    public final String G() {
        return thy.H(this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof dpt) && this.b.equals(((dpt) obj).b);
    }

    @Override // defpackage.thy
    public final String getName() {
        return "reviewstar_component";
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return d6e.B("ReviewStarTestTagParams(additionalContext=", this.b, ")");
    }
}
