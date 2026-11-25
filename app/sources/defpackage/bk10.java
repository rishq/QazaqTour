package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class bk10 extends xk10 {
    public final int e;
    public final int f;
    public final kl10 g;

    public bk10(int i, int i2, kl10 kl10Var) {
        super(i, i2, null, kl10Var);
        this.e = i;
        this.f = i2;
        this.g = kl10Var;
    }

    @Override // defpackage.xk10
    public final int a() {
        return this.e;
    }

    @Override // defpackage.xk10
    public final kl10 b() {
        return this.g;
    }

    @Override // defpackage.xk10
    public final int c() {
        return this.f;
    }
}
