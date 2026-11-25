package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class gr30 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ir30 c;

    public /* synthetic */ gr30(ir30 ir30Var, long j, int i) {
        this.b = (byte) 1;
        this.c = ir30Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        ir30 ir30Var = this.c;
        switch (b) {
            case 0:
                int i = vi50.a;
                ow60 ow60Var = ir30Var.b.b.s;
                ow60Var.i(ow60Var.l(), 1016, new e060((byte) 11));
                break;
            case 1:
                int i2 = vi50.a;
                ow60 ow60Var2 = ir30Var.b.b.s;
                ow60Var2.i(ow60Var2.j((z270) ow60Var2.d.g), 1021, new t360((byte) 10));
                break;
            case 2:
                int i3 = vi50.a;
                ow60 ow60Var3 = ir30Var.b.b.s;
                ow60Var3.i(ow60Var3.l(), 1030, new y060((byte) 9));
                break;
            case 3:
                int i4 = vi50.a;
                ow60 ow60Var4 = ir30Var.b.b.s;
                ow60Var4.i(ow60Var4.l(), 1015, new fz50((byte) 11));
                break;
            default:
                int i5 = vi50.a;
                ow60 ow60Var5 = ir30Var.b.b.s;
                ow60Var5.i(ow60Var5.l(), 1019, new bz50((byte) 10));
                break;
        }
    }

    public /* synthetic */ gr30(ir30 ir30Var, Object obj, byte b) {
        this.b = b;
        this.c = ir30Var;
    }

    public /* synthetic */ gr30(ir30 ir30Var, String str, long j, long j2) {
        this.b = (byte) 0;
        this.c = ir30Var;
    }
}
