package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qmf {
    public final bmf a;
    public final ymf b;
    public final tfg c;
    public final tfg d;

    public qmf(bmf bmfVar, ymf ymfVar) {
        tfg tfgVarC0 = isg.c0(bmf.getEntries());
        tfg tfgVarC1 = isg.c0(ymf.getEntries());
        bmfVar.getClass();
        ymfVar.getClass();
        this.a = bmfVar;
        this.b = ymfVar;
        this.c = tfgVarC0;
        this.d = tfgVarC1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qmf)) {
            return false;
        }
        qmf qmfVar = (qmf) obj;
        return this.a == qmfVar.a && this.b == qmfVar.b && this.c.equals(qmfVar.c) && this.d.equals(qmfVar.d);
    }

    public final int hashCode() {
        return this.d.b.hashCode() + fbu.b((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c.b);
    }

    public final String toString() {
        return "HeatmapMapKeyViewState(selectedActivity=" + this.a + ", selectedTimeRange=" + this.b + ", activities=" + this.c + ", timeRanges=" + this.d + ")";
    }
}
