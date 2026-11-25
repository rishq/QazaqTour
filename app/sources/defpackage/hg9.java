package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class hg9 extends u39 {
    public int m;

    public hg9(t230 t230Var) {
        super(t230Var);
        if (t230Var instanceof y0g) {
            this.e = t39.HORIZONTAL_DIMENSION;
        } else {
            this.e = t39.VERTICAL_DIMENSION;
        }
    }

    @Override // defpackage.u39
    public final void d(int i) {
        if (this.j) {
            return;
        }
        this.j = true;
        this.g = i;
        for (q39 q39Var : this.k) {
            q39Var.a(q39Var);
        }
    }
}
