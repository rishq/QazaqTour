package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class dut extends l3 {
    public int d;
    public int e;
    public final /* synthetic */ eut f;

    public dut(eut eutVar) {
        this.f = eutVar;
        this.d = eutVar.f;
        this.e = eutVar.e;
    }

    @Override // defpackage.l3
    public final void a() {
        int i = this.d;
        if (i == 0) {
            this.b = (byte) 2;
            return;
        }
        eut eutVar = this.f;
        Object[] objArr = eutVar.c;
        int i2 = this.e;
        this.c = objArr[i2];
        this.b = (byte) 1;
        this.e = (i2 + 1) % eutVar.d;
        this.d = i - 1;
    }
}
