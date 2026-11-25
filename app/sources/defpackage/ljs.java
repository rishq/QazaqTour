package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ljs {
    public final /* synthetic */ RecyclerView a;

    public /* synthetic */ ljs(RecyclerView recyclerView) {
        this.a = recyclerView;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001d  */
    public void a(h hVar, xm xmVar, xm xmVar2) {
        boolean zG;
        hVar.setIsRecyclable(false);
        RecyclerView recyclerView = this.a;
        eo8 eo8Var = (eo8) recyclerView.N;
        if (xmVar != null) {
            eo8Var.getClass();
            int i = xmVar.a;
            int i2 = xmVar2.a;
            if (i == i2 && xmVar.b == xmVar2.b) {
                eo8Var.l(hVar);
                hVar.itemView.setAlpha(0.0f);
                eo8Var.i.add(hVar);
                zG = true;
            } else {
                zG = eo8Var.g(hVar, i, xmVar.b, i2, xmVar2.b);
            }
        } else {
            eo8Var.l(hVar);
            hVar.itemView.setAlpha(0.0f);
            eo8Var.i.add(hVar);
            zG = true;
        }
        if (zG) {
            recyclerView.a0();
        }
    }

    public void b(h hVar, xm xmVar, xm xmVar2) {
        boolean zG;
        RecyclerView recyclerView = this.a;
        recyclerView.d.l(hVar);
        recyclerView.h(hVar);
        hVar.setIsRecyclable(false);
        eo8 eo8Var = (eo8) recyclerView.N;
        eo8Var.getClass();
        int i = xmVar.a;
        int i2 = xmVar.b;
        View view = hVar.itemView;
        int left = xmVar2 == null ? view.getLeft() : xmVar2.a;
        int top = xmVar2 == null ? view.getTop() : xmVar2.b;
        if (hVar.isRemoved() || (i == left && i2 == top)) {
            eo8Var.l(hVar);
            eo8Var.h.add(hVar);
            zG = true;
        } else {
            view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
            zG = eo8Var.g(hVar, i, i2, left, top);
        }
        if (zG) {
            recyclerView.a0();
        }
    }

    public void c(int i) {
        RecyclerView recyclerView = this.a;
        View childAt = recyclerView.getChildAt(i);
        if (childAt != null) {
            recyclerView.r(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i);
    }
}
