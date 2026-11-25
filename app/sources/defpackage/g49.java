package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class g49 extends bog implements suh {
    public g430 r;
    public sh20 s;
    public g430 t;

    @Override // defpackage.suh
    public final nok c(ook ookVar, znk znkVar, long j) {
        int iA;
        sh20 sh20Var = this.s;
        g430 g430Var = this.t;
        switch (sh20Var.b) {
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                iA = g430Var.a(ookVar);
                break;
            default:
                iA = g430Var.c(ookVar);
                break;
        }
        int i = iA;
        if (i == 0) {
            return ook.w0(ookVar, 0, 0, new xb8((byte) 29));
        }
        jdq jdqVarS = znkVar.S(b96.a(j, 0, 0, i, i, 3));
        return ook.w0(ookVar, jdqVarS.b, i, new c53(jdqVarS, (byte) 7));
    }

    @Override // defpackage.bog
    public final void d1() {
        this.t = new rza(this.r, this.p);
        super.d1();
        a930.H(this);
    }
}
