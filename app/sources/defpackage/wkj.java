package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class wkj extends n7l implements suh {
    public int p;
    public int q;

    @Override // defpackage.suh
    public final nok c(ook ookVar, znk znkVar, long j) {
        long jA;
        znkVar.getClass();
        long jD = e96.d(j, bb20.c(this.p, this.q));
        if (b96.g(j) == Integer.MAX_VALUE && b96.h(j) != Integer.MAX_VALUE) {
            int i = (int) (jD >> 32);
            int i2 = (this.q * i) / this.p;
            jA = e96.a(i, i, i2, i2);
        } else if (b96.h(j) != Integer.MAX_VALUE || b96.g(j) == Integer.MAX_VALUE) {
            int i3 = (int) (jD >> 32);
            int i4 = (int) (jD & 4294967295L);
            jA = e96.a(i3, i3, i4, i4);
        } else {
            int i5 = (int) (jD & 4294967295L);
            int i6 = (this.p * i5) / this.q;
            jA = e96.a(i6, i6, i5, i5);
        }
        jdq jdqVarS = znkVar.S(jA);
        return ook.w0(ookVar, jdqVarS.b, jdqVarS.c, new l31(jdqVarS, (byte) 4));
    }
}
