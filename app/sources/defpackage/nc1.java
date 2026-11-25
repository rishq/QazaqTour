package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class nc1 extends dzg {
    public cp00 q;
    public uhl r;
    public qc1 s;
    public long t;

    @Override // defpackage.n7l
    public final void W0() {
        this.t = -9223372034707292160L;
    }

    @Override // defpackage.dzg, defpackage.suh
    public final nok c(ook ookVar, znk znkVar, long j) {
        long j2;
        jdq jdqVarS = znkVar.S(j);
        if (ookVar.H()) {
            j2 = (((long) jdqVarS.b) << 32) | (((long) jdqVarS.c) & 4294967295L);
        } else {
            cp00 cp00Var = this.q;
            int i = jdqVarS.b;
            if (cp00Var == null) {
                j2 = (((long) i) << 32) | (((long) jdqVarS.c) & 4294967295L);
                this.t = j2;
            } else {
                long j3 = (((long) jdqVarS.c) & 4294967295L) | (((long) i) << 32);
                bp00 bp00VarA = cp00Var.a(new mc1(this, j3, (byte) 0), new mc1(this, j3, (byte) 1));
                this.s.f = bp00VarA;
                j2 = ((uug) bp00VarA.getValue()).a;
                this.t = ((uug) bp00VarA.getValue()).a;
            }
        }
        return ook.w0(ookVar, (int) (j2 >> 32), (int) (4294967295L & j2), new lc1(this, jdqVarS, j2));
    }
}
