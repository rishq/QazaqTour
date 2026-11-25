package defpackage;

import androidx.viewpager2.widget.ViewPager2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class z5z extends hm20 {
    public final /* synthetic */ al5 a;
    public final /* synthetic */ w5z b;
    public final /* synthetic */ ViewPager2 c;

    public z5z(al5 al5Var, w5z w5zVar, ViewPager2 viewPager2) {
        this.a = al5Var;
        this.b = w5zVar;
        this.c = viewPager2;
    }

    @Override // defpackage.hm20
    public final void c(int i) {
        al5 al5Var = this.a;
        al5Var.d();
        w5z w5zVar = this.b;
        qhn qhnVarQ = w5zVar.e.q(new s3x(new ng2(i, (byte) 17), (byte) 17));
        ViewPager2 viewPager2 = this.c;
        vnh vnhVar = new vnh(new b7s(new mbf(viewPager2, w5zVar, i, (byte) 8), (byte) 28), cn1.g, cn1.e);
        qhnVarQ.b(vnhVar);
        al5Var.a(vnhVar);
        viewPager2.postDelayed(new gy3(viewPager2, w5zVar, i), 100L);
    }
}
