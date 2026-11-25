package defpackage;

import androidx.viewpager2.widget.ViewPager2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class em20 extends hm20 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ViewPager2 b;

    public /* synthetic */ em20(ViewPager2 viewPager2, byte b) {
        this.a = b;
        this.b = viewPager2;
    }

    @Override // defpackage.hm20
    public void a(int i) {
        switch (this.a) {
            case 0:
                if (i == 0) {
                    this.b.f();
                }
                break;
        }
    }

    @Override // defpackage.hm20
    public final void c(int i) {
        byte b = this.a;
        ViewPager2 viewPager2 = this.b;
        switch (b) {
            case 0:
                if (viewPager2.e != i) {
                    viewPager2.e = i;
                    viewPager2.u.A();
                }
                break;
            default:
                viewPager2.clearFocus();
                if (viewPager2.hasFocus()) {
                    viewPager2.k.requestFocus(2);
                }
                break;
        }
    }
}
