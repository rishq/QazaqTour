package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class gzg extends dzg {
    public czg q;
    public boolean r;

    @Override // defpackage.dzg, defpackage.suh
    public final int O(ckj ckjVar, znk znkVar, int i) {
        return this.q == czg.Min ? znkVar.G(i) : znkVar.M(i);
    }

    @Override // defpackage.dzg
    public final long c1(znk znkVar, long j) {
        int iG = this.q == czg.Min ? znkVar.G(b96.g(j)) : znkVar.M(b96.g(j));
        if (iG < 0) {
            iG = 0;
        }
        if (iG < 0) {
            img.a("width must be >= 0");
        }
        return e96.h(iG, iG, 0, Integer.MAX_VALUE);
    }

    @Override // defpackage.dzg
    public final boolean d1() {
        return this.r;
    }

    @Override // defpackage.dzg, defpackage.suh
    public final int g(ckj ckjVar, znk znkVar, int i) {
        return this.q == czg.Min ? znkVar.G(i) : znkVar.M(i);
    }
}
