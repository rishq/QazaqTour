package androidx.recyclerview.widget;

import defpackage.dq;
import defpackage.jjs;
import defpackage.pjs;
import defpackage.tj20;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class g extends pjs {
    public final /* synthetic */ RecyclerView a;

    public g(RecyclerView recyclerView) {
        this.a = recyclerView;
    }

    @Override // defpackage.pjs
    public final void a() {
        RecyclerView recyclerView = this.a;
        recyclerView.k(null);
        recyclerView.F1.f = true;
        recyclerView.c0(true);
        if (recyclerView.f.g()) {
            return;
        }
        recyclerView.requestLayout();
    }

    @Override // defpackage.pjs
    public final void c(int i, int i2, Object obj) {
        RecyclerView recyclerView = this.a;
        recyclerView.k(null);
        dq dqVar = recyclerView.f;
        ArrayList arrayList = dqVar.b;
        if (i2 < 1) {
            return;
        }
        arrayList.add(dqVar.h(obj, 4, i, i2));
        dqVar.f |= 4;
        if (arrayList.size() == 1) {
            h();
        }
    }

    @Override // defpackage.pjs
    public final void d(int i, int i2) {
        RecyclerView recyclerView = this.a;
        recyclerView.k(null);
        dq dqVar = recyclerView.f;
        ArrayList arrayList = dqVar.b;
        if (i2 < 1) {
            return;
        }
        arrayList.add(dqVar.h(null, 1, i, i2));
        dqVar.f |= 1;
        if (arrayList.size() == 1) {
            h();
        }
    }

    @Override // defpackage.pjs
    public final void e(int i, int i2) {
        RecyclerView recyclerView = this.a;
        recyclerView.k(null);
        dq dqVar = recyclerView.f;
        ArrayList arrayList = dqVar.b;
        if (i == i2) {
            return;
        }
        arrayList.add(dqVar.h(null, 8, i, i2));
        dqVar.f |= 8;
        if (arrayList.size() == 1) {
            h();
        }
    }

    @Override // defpackage.pjs
    public final void f(int i, int i2) {
        RecyclerView recyclerView = this.a;
        recyclerView.k(null);
        dq dqVar = recyclerView.f;
        ArrayList arrayList = dqVar.b;
        if (i2 < 1) {
            return;
        }
        arrayList.add(dqVar.h(null, 2, i, i2));
        dqVar.f |= 2;
        if (arrayList.size() == 1) {
            h();
        }
    }

    @Override // defpackage.pjs
    public final void g() {
        c cVar;
        RecyclerView recyclerView = this.a;
        if (recyclerView.e == null || (cVar = recyclerView.n) == null || !cVar.canRestoreState()) {
            return;
        }
        recyclerView.requestLayout();
    }

    public final void h() {
        boolean z = RecyclerView.d2;
        RecyclerView recyclerView = this.a;
        if (!z || !recyclerView.u || !recyclerView.t) {
            recyclerView.B = true;
            recyclerView.requestLayout();
        } else {
            jjs jjsVar = recyclerView.j;
            WeakHashMap weakHashMap = tj20.a;
            recyclerView.postOnAnimation(jjsVar);
        }
    }
}
