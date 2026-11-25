package defpackage;

import androidx.viewpager2.widget.ViewPager2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class dm20 extends pjs {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dm20(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.pjs
    public final void a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ViewPager2 viewPager2 = (ViewPager2) obj;
                viewPager2.f = true;
                viewPager2.m.l = true;
                break;
            default:
                ((euw) obj).A();
                break;
        }
    }

    @Override // defpackage.pjs
    public final void b(int i, int i2) {
        a();
    }

    @Override // defpackage.pjs
    public final void c(int i, int i2, Object obj) {
        a();
    }

    @Override // defpackage.pjs
    public final void d(int i, int i2) {
        a();
    }

    @Override // defpackage.pjs
    public final void e(int i, int i2) {
        a();
    }

    @Override // defpackage.pjs
    public final void f(int i, int i2) {
        a();
    }
}
