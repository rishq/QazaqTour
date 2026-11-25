package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class j570 extends x570 implements Comparable {
    public final int f;
    public final int g;

    public j570(int i, ri40 ri40Var, int i2, t570 t570Var, int i3) {
        int i4;
        super(i, ri40Var, i2);
        this.f = v060.b(i3, t570Var.p) ? 1 : 0;
        r670 r670Var = this.e;
        int i5 = r670Var.t;
        int i6 = -1;
        if (i5 != -1 && (i4 = r670Var.u) != -1) {
            i6 = i5 * i4;
        }
        this.g = i6;
    }

    @Override // defpackage.x570
    public final int a() {
        return this.f;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.g, ((j570) obj).g);
    }
}
