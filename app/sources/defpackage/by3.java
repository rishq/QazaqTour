package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class by3 implements d72, vpi {
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ by3(int i, int i2, Object obj) {
        this.d = obj;
        this.b = i;
        this.c = i2;
    }

    @Override // defpackage.d72
    /* JADX INFO: renamed from: apply */
    public lpi mo567apply(Object obj) {
        vz3 vz3Var = ((ky3) this.d).o;
        int i = this.b;
        int i2 = this.c;
        return k4q.T(new jz3(vz3Var.g(i, i2, 1), (dmv) vz3Var.g, i2));
    }

    @Override // defpackage.vpi
    public void invoke(Object obj) {
        ((gz0) obj).h((fz0) this.d, this.b, this.c);
    }
}
