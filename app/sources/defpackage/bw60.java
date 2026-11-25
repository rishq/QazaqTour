package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class bw60 implements Runnable {
    public final long b;
    public final long c;
    public final /* synthetic */ dw60 d;

    public bw60(dw60 dw60Var, long j, long j2) {
        this.d = dw60Var;
        this.b = j;
        this.c = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        dn60 dn60VarM = ((vv60) this.d.c).m();
        kd50 kd50Var = new kd50((byte) 25);
        kd50Var.c = this;
        dn60VarM.d2(kd50Var);
    }
}
