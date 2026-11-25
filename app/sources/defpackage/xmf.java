package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xmf {
    public static final xmf c = new xmf(new vmf(new umf(48, 229, 253), 10.0d, 12.0d, 0.8d, iz4.j(new wmf(0.0d, 4.0d), new wmf(3.0d, 4.0d), new wmf(6.0d, 3.0d), new wmf(12.0d, 2.0d), new wmf(16.0d, 2.5d)), iz4.j(new wmf(0.0d, 4.0d), new wmf(3.0d, 4.0d), new wmf(6.0d, 3.0d), new wmf(12.0d, 2.0d), new wmf(16.0d, 1.0d)), iz4.j(new wmf(0.0d, 1.0d), new wmf(3.0d, 1.0d), new wmf(6.0d, 1.0d), new wmf(12.0d, 1.0d), new wmf(16.0d, 1.0d))), new vmf(new umf(12, 82, 126), 6.0d, 6.0d, 0.8d, iz4.j(new wmf(0.0d, 4.0d), new wmf(3.0d, 4.0d), new wmf(6.0d, 3.0d), new wmf(12.0d, 2.0d), new wmf(16.0d, 1.5d)), iz4.j(new wmf(0.0d, 1.0d), new wmf(3.0d, 4.0d), new wmf(6.0d, 3.0d), new wmf(12.0d, 2.0d), new wmf(16.0d, 1.0d)), iz4.j(new wmf(0.0d, 1.0d), new wmf(3.0d, 1.0d), new wmf(6.0d, 1.0d), new wmf(12.0d, 1.0d), new wmf(16.0d, 4.0d))));
    public static final xmf d = new xmf(new vmf(new umf(12, 82, 126), 10.0d, 14.0d, 0.9d, iz4.j(new wmf(0.0d, 4.0d), new wmf(3.0d, 4.0d), new wmf(6.0d, 3.0d), new wmf(12.0d, 3.0d), new wmf(16.0d, 2.5d)), iz4.j(new wmf(0.0d, 4.0d), new wmf(3.0d, 4.0d), new wmf(6.0d, 3.0d), new wmf(12.0d, 2.0d), new wmf(16.0d, 1.0d)), iz4.j(new wmf(0.0d, 1.0d), new wmf(3.0d, 1.0d), new wmf(6.0d, 1.0d), new wmf(12.0d, 4.0d), new wmf(16.0d, 4.0d))), new vmf(new umf(48, 229, 253), 6.0d, 8.0d, 0.9d, iz4.j(new wmf(0.0d, 4.0d), new wmf(3.0d, 4.0d), new wmf(6.0d, 3.0d), new wmf(12.0d, 3.0d), new wmf(16.0d, 2.0d)), iz4.j(new wmf(0.0d, 1.0d), new wmf(3.0d, 4.0d), new wmf(6.0d, 3.0d), new wmf(12.0d, 2.0d), new wmf(16.0d, 1.0d)), iz4.j(new wmf(0.0d, 1.0d), new wmf(3.0d, 1.0d), new wmf(6.0d, 1.0d), new wmf(12.0d, 4.0d), new wmf(16.0d, 4.0d))));
    public final vmf a;
    public final vmf b;

    public xmf(vmf vmfVar, vmf vmfVar2) {
        this.a = vmfVar;
        this.b = vmfVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xmf)) {
            return false;
        }
        xmf xmfVar = (xmf) obj;
        return this.a.equals(xmfVar.a) && this.b.equals(xmfVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "HeatmapPolylineStyle(glow=" + this.a + ", core=" + this.b + ")";
    }
}
