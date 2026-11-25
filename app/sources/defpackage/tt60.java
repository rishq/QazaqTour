package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class tt60 implements Runnable {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ mj60 g;

    public tt60(uq60 uq60Var, zp60 zp60Var, long j, boolean z, zp60 zp60Var2) {
        this.e = zp60Var;
        this.c = j;
        this.d = z;
        this.f = zp60Var2;
        this.g = uq60Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        mj60 mj60Var = this.g;
        switch (b) {
            case 0:
                uq60 uq60Var = (uq60) mj60Var;
                zp60 zp60Var = (zp60) obj2;
                uq60Var.m2(zp60Var);
                uq60.o2(uq60Var, zp60Var, this.c, false, this.d);
                uq60.p2(uq60Var, zp60Var, (zp60) obj);
                break;
            default:
                ((cu60) mj60Var).f2((du60) obj2, (du60) obj, this.c, this.d, null);
                break;
        }
    }

    public tt60(cu60 cu60Var, du60 du60Var, du60 du60Var2, long j, boolean z) {
        this.e = du60Var;
        this.f = du60Var2;
        this.c = j;
        this.d = z;
        this.g = cu60Var;
    }
}
