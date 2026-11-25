package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cmf {
    public final bmf a;
    public final ymf b;

    public cmf(bmf bmfVar, ymf ymfVar) {
        bmfVar.getClass();
        ymfVar.getClass();
        this.a = bmfVar;
        this.b = ymfVar;
    }

    public static cmf a(cmf cmfVar, bmf bmfVar, ymf ymfVar, int i) {
        if ((i & 1) != 0) {
            bmfVar = cmfVar.a;
        }
        if ((i & 2) != 0) {
            ymfVar = cmfVar.b;
        }
        cmfVar.getClass();
        bmfVar.getClass();
        ymfVar.getClass();
        return new cmf(bmfVar, ymfVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cmf)) {
            return false;
        }
        cmf cmfVar = (cmf) obj;
        return this.a == cmfVar.a && this.b == cmfVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "HeatmapFilter(activity=" + this.a + ", timeRange=" + this.b + ")";
    }

    public /* synthetic */ cmf() {
        this(bmf.All, ymf.PastYear);
    }
}
