package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c;
import ru.tinkoff.scrollingpagerindicator.ScrollingPagerIndicator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class mks extends zjs {
    public final /* synthetic */ byte a = 1;
    public final Object b;
    public final Object c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public mks(e230 e230Var, pks pksVar) {
        this(e230Var, pksVar, false);
        e230Var.getClass();
    }

    @Override // defpackage.zjs
    public void a(RecyclerView recyclerView, int i) {
        int iB;
        switch (this.a) {
            case 0:
                ScrollingPagerIndicator scrollingPagerIndicator = (ScrollingPagerIndicator) this.b;
                il8 il8Var = (il8) this.c;
                if (i == 0 && il8Var.b() != -1 && (iB = il8Var.b()) != -1) {
                    scrollingPagerIndicator.setDotCount(((c) il8Var.f).getItemCount());
                    if (iB < ((c) il8Var.f).getItemCount()) {
                        scrollingPagerIndicator.setCurrentPosition(iB);
                    }
                    break;
                }
                break;
        }
    }

    @Override // defpackage.zjs
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 0:
                ((il8) this.c).g();
                break;
            default:
                if (recyclerView.computeHorizontalScrollOffset() > 0) {
                    ((pks) this.c).a(((e230) this.b).e);
                }
                break;
        }
    }

    public mks(il8 il8Var, ScrollingPagerIndicator scrollingPagerIndicator) {
        this.c = il8Var;
        this.b = scrollingPagerIndicator;
    }

    public mks(e230 e230Var, pks pksVar, boolean z) {
        this.b = e230Var;
        this.c = pksVar;
    }
}
