package defpackage;

import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class mpw extends xjs {
    public RecyclerView a;
    public final lpw b = new lpw(this);

    public final void a(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.a;
        if (recyclerView2 == recyclerView) {
            return;
        }
        lpw lpwVar = this.b;
        if (recyclerView2 != null) {
            recyclerView2.h0(lpwVar);
            this.a.setOnFlingListener(null);
        }
        this.a = recyclerView;
        if (recyclerView != null) {
            if (recyclerView.getOnFlingListener() != null) {
                k530.f("An instance of OnFlingListener already set.");
                return;
            }
            this.a.j(lpwVar);
            this.a.setOnFlingListener(this);
            new Scroller(this.a.getContext(), new DecelerateInterpolator());
            f();
        }
    }

    public abstract int[] b(e eVar, View view);

    public wci c(e eVar) {
        if (eVar instanceof eks) {
            return new zzo(this, this.a.getContext(), (byte) 1);
        }
        return null;
    }

    public abstract View d(e eVar);

    public abstract int e(e eVar, int i, int i2);

    public final void f() {
        e layoutManager;
        View viewD;
        RecyclerView recyclerView = this.a;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null || (viewD = d(layoutManager)) == null) {
            return;
        }
        int[] iArrB = b(layoutManager, viewD);
        int i = iArrB[0];
        if (i == 0 && iArrB[1] == 0) {
            return;
        }
        this.a.o0(i, iArrB[1], false);
    }
}
