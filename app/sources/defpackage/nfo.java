package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class nfo implements pfo {
    public final lb10 a;
    public final float b;

    public nfo(lb10 lb10Var) {
        this.a = lb10Var;
        this.b = (float) lb10Var.getValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof nfo) && this.a.equals(((nfo) obj).a);
    }

    @Override // defpackage.pfo
    public final float getValue() {
        return this.b;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SnowDepth(depth=" + this.a + ")";
    }
}
