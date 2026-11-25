package defpackage;

import androidx.recyclerview.widget.c;
import androidx.viewpager2.widget.ViewPager2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class j5y {
    public final x4y a;
    public final ViewPager2 b;
    public final boolean c = true;
    public final boolean d = true;
    public final g5y e;
    public c f;
    public boolean g;

    public j5y(x4y x4yVar, ViewPager2 viewPager2, g5y g5yVar, int i) {
        this.a = x4yVar;
        this.b = viewPager2;
        this.e = g5yVar;
    }

    public final void a() {
        if (this.g) {
            k530.f("TabLayoutMediator is already attached");
            return;
        }
        ViewPager2 viewPager2 = this.b;
        c adapter = viewPager2.getAdapter();
        this.f = adapter;
        if (adapter == null) {
            k530.f("TabLayoutMediator attached before ViewPager2 has an adapter");
            return;
        }
        this.g = true;
        x4y x4yVar = this.a;
        viewPager2.b(new h5y(x4yVar));
        x4yVar.a(new i5y(viewPager2, this.d));
        if (this.c) {
            this.f.registerAdapterDataObserver(new j35(this, (byte) 3));
        }
        b();
        x4yVar.m(viewPager2.getCurrentItem(), 0.0f, true, true);
    }

    public final void b() {
        x4y x4yVar = this.a;
        x4yVar.j();
        c cVar = this.f;
        if (cVar != null) {
            int itemCount = cVar.getItemCount();
            for (int i = 0; i < itemCount; i++) {
                t4y t4yVarH = x4yVar.h();
                this.e.b(t4yVarH, i);
                x4yVar.b(t4yVarH, false);
            }
            if (itemCount > 0) {
                int iMin = Math.min(this.b.getCurrentItem(), x4yVar.getTabCount() - 1);
                if (iMin != x4yVar.getSelectedTabPosition()) {
                    x4yVar.k(x4yVar.g(iMin), true);
                }
            }
        }
    }
}
