package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class hg6 extends kg6 {
    public final riz b;

    public hg6(riz rizVar) {
        super(rizVar.a);
        this.b = rizVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof hg6) && this.b.equals(((hg6) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "TrailCardV2(trailCardUiModelV2=" + this.b + ")";
    }
}
