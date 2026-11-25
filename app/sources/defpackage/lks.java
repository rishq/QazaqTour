package defpackage;

import androidx.recyclerview.widget.c;
import ru.tinkoff.scrollingpagerindicator.ScrollingPagerIndicator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class lks extends pjs {
    public final /* synthetic */ ScrollingPagerIndicator a;
    public final /* synthetic */ il8 b;

    public lks(il8 il8Var, ScrollingPagerIndicator scrollingPagerIndicator) {
        this.b = il8Var;
        this.a = scrollingPagerIndicator;
    }

    @Override // defpackage.pjs
    public final void a() {
        il8 il8Var = this.b;
        this.a.setDotCount(((c) il8Var.f).getItemCount());
        il8Var.g();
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
