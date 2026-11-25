package defpackage;

import androidx.compose.ui.node.Owner;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class w810 extends b1 {
    @Override // defpackage.dr1
    public final void a(int i, int i2, int i3) {
        ((bvh) this.d).M(i, i2, i3);
    }

    @Override // defpackage.dr1
    public final void c(int i, int i2) {
        ((bvh) this.d).T(i, i2);
    }

    @Override // defpackage.dr1
    public final void f(int i, Object obj) {
    }

    @Override // defpackage.dr1
    public final void h() {
        Owner owner = ((bvh) this.c).o;
        if (owner != null) {
            ((a41) owner).w();
        }
    }

    @Override // defpackage.dr1
    public final void k(int i, Object obj) {
        ((bvh) this.d).C(i, (bvh) obj);
    }

    @Override // defpackage.dr1
    public final void m() {
        ((bvh) this.d).e();
    }
}
