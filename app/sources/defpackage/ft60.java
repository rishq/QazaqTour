package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ft60 implements Runnable {
    public final /* synthetic */ zp60 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ zp60 f;
    public final /* synthetic */ uq60 g;

    public ft60(uq60 uq60Var, zp60 zp60Var, long j, long j2, boolean z, zp60 zp60Var2) {
        this.b = zp60Var;
        this.c = j;
        this.d = j2;
        this.e = z;
        this.f = zp60Var2;
        this.g = uq60Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        uq60 uq60Var = this.g;
        zp60 zp60Var = this.b;
        uq60Var.m2(zp60Var);
        iw60.a();
        if (!((ln60) uq60Var.c).h.e2(null, se40.W0)) {
            uq60Var.d2(this.c, false);
        }
        uq60.o2(uq60Var, zp60Var, this.d, true, this.e);
        uq60.p2(uq60Var, zp60Var, this.f);
    }
}
