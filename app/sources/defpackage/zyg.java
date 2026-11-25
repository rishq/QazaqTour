package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class zyg extends dzg {
    public czg q;
    public boolean r;

    @Override // defpackage.dzg, defpackage.suh
    public final int A0(ckj ckjVar, znk znkVar, int i) {
        return this.q == czg.Min ? znkVar.B(i) : znkVar.c(i);
    }

    @Override // defpackage.dzg, defpackage.suh
    public final int G(ckj ckjVar, znk znkVar, int i) {
        return this.q == czg.Min ? znkVar.B(i) : znkVar.c(i);
    }

    @Override // defpackage.dzg
    public final long c1(znk znkVar, long j) {
        int iB = this.q == czg.Min ? znkVar.B(b96.h(j)) : znkVar.c(b96.h(j));
        if (iB < 0) {
            iB = 0;
        }
        if (iB < 0) {
            img.a("height must be >= 0");
        }
        return e96.h(0, Integer.MAX_VALUE, iB, iB);
    }

    @Override // defpackage.dzg
    public final boolean d1() {
        return this.r;
    }
}
