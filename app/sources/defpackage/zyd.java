package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.a;
import androidx.fragment.app.y;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.h;
import androidx.viewpager2.widget.ViewPager2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class zyd extends c implements u6x {
    public final m7i b;
    public final y c;
    public final qjj d;
    public final qjj e;
    public final qjj f;
    public yyd g;
    public final pxm h;
    public boolean i;
    public boolean j;

    public zyd(y yVar, m7i m7iVar) {
        this.d = new qjj((Object) null);
        this.e = new qjj((Object) null);
        this.f = new qjj((Object) null);
        pxm pxmVar = new pxm();
        pxmVar.b = new CopyOnWriteArrayList();
        this.h = pxmVar;
        this.i = false;
        this.j = false;
        this.c = yVar;
        this.b = m7iVar;
        setHasStableIds(true);
    }

    public static void a(View view, FrameLayout frameLayout) {
        if (frameLayout.getChildCount() > 1) {
            k530.f("Design assumption violated.");
            return;
        }
        if (view.getParent() == frameLayout) {
            return;
        }
        if (frameLayout.getChildCount() > 0) {
            frameLayout.removeAllViews();
        }
        if (view.getParent() != null) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
        frameLayout.addView(view);
    }

    public final boolean g(long j) {
        return j >= 0 && j < ((long) getItemCount());
    }

    @Override // androidx.recyclerview.widget.c
    public final long getItemId(int i) {
        return i;
    }

    public abstract Fragment i(int i);

    public final void k() {
        qjj qjjVar;
        qjj qjjVar2;
        Fragment fragment;
        View view;
        if (!this.j || this.c.T()) {
            return;
        }
        o52 o52Var = new o52(0);
        int i = 0;
        while (true) {
            qjjVar = this.d;
            int i2 = qjjVar.i();
            qjjVar2 = this.f;
            if (i >= i2) {
                break;
            }
            long jF = qjjVar.f(i);
            if (!g(jF)) {
                o52Var.add(Long.valueOf(jF));
                qjjVar2.h(jF);
            }
            i++;
        }
        if (!this.i) {
            this.j = false;
            for (int i3 = 0; i3 < qjjVar.i(); i3++) {
                long jF2 = qjjVar.f(i3);
                if (!qjjVar2.b(jF2) && ((fragment = (Fragment) qjjVar.c(jF2)) == null || (view = fragment.getView()) == null || view.getParent() == null)) {
                    o52Var.add(Long.valueOf(jF2));
                }
            }
        }
        h52 h52Var = new h52(o52Var);
        while (h52Var.hasNext()) {
            n(((Long) h52Var.next()).longValue());
        }
    }

    public final Long l(int i) {
        int i2 = 0;
        Long lValueOf = null;
        while (true) {
            qjj qjjVar = this.f;
            if (i2 >= qjjVar.i()) {
                return lValueOf;
            }
            if (((Integer) qjjVar.j(i2)).intValue() == i) {
                if (lValueOf != null) {
                    k530.f("Design assumption violated: a ViewHolder can only be bound to one item at a time.");
                    return null;
                }
                lValueOf = Long.valueOf(qjjVar.f(i2));
            }
            i2++;
        }
    }

    public final void m(c0e c0eVar) {
        Fragment fragment = (Fragment) this.d.c(c0eVar.getItemId());
        if (fragment == null) {
            k530.f("Design assumption violated.");
            return;
        }
        FrameLayout frameLayout = (FrameLayout) c0eVar.itemView;
        View view = fragment.getView();
        if (!fragment.isAdded() && view != null) {
            k530.f("Design assumption violated.");
            return;
        }
        boolean zIsAdded = fragment.isAdded();
        y yVar = this.c;
        if (zIsAdded && view == null) {
            yVar.c0(new xyd(this, fragment, frameLayout), false);
            return;
        }
        if (fragment.isAdded() && view.getParent() != null) {
            if (view.getParent() != frameLayout) {
                a(view, frameLayout);
                return;
            }
            return;
        }
        if (fragment.isAdded()) {
            a(view, frameLayout);
            return;
        }
        if (yVar.T()) {
            if (yVar.K) {
                return;
            }
            this.b.a(new pp(this, c0eVar));
            return;
        }
        yVar.c0(new xyd(this, fragment, frameLayout), false);
        pxm pxmVar = this.h;
        pxmVar.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = ((CopyOnWriteArrayList) pxmVar.b).iterator();
        if (it.hasNext()) {
            throw u.e(it);
        }
        try {
            fragment.setMenuVisibility(false);
            a aVar = new a(yVar);
            aVar.j(0, fragment, "f" + c0eVar.getItemId(), 1);
            aVar.p(fragment, k7i.STARTED);
            aVar.i();
            this.g.b(false);
        } finally {
            pxm.n(arrayList);
        }
    }

    public final void n(long j) {
        ViewParent parent;
        qjj qjjVar = this.d;
        Fragment fragment = (Fragment) qjjVar.c(j);
        if (fragment == null) {
            return;
        }
        if (fragment.getView() != null && (parent = fragment.getView().getParent()) != null) {
            ((FrameLayout) parent).removeAllViews();
        }
        boolean zG = g(j);
        qjj qjjVar2 = this.e;
        if (!zG) {
            qjjVar2.h(j);
        }
        if (!fragment.isAdded()) {
            qjjVar.h(j);
            return;
        }
        y yVar = this.c;
        if (yVar.T()) {
            this.j = true;
            return;
        }
        boolean zIsAdded = fragment.isAdded();
        pxm pxmVar = this.h;
        if (zIsAdded && g(j)) {
            pxmVar.getClass();
            ArrayList arrayList = new ArrayList();
            Iterator it = ((CopyOnWriteArrayList) pxmVar.b).iterator();
            if (it.hasNext()) {
                throw u.e(it);
            }
            Fragment.SavedState savedStateH0 = yVar.h0(fragment);
            pxm.n(arrayList);
            qjjVar2.g(j, savedStateH0);
        }
        pxmVar.getClass();
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = ((CopyOnWriteArrayList) pxmVar.b).iterator();
        if (it2.hasNext()) {
            throw u.e(it2);
        }
        try {
            a aVar = new a(yVar);
            aVar.m(fragment);
            aVar.i();
            qjjVar.h(j);
        } finally {
            pxm.n(arrayList2);
        }
    }

    @Override // androidx.recyclerview.widget.c
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        byte b = 1;
        oo3.x(this.g == null);
        yyd yydVar = new yyd(this);
        this.g = yydVar;
        ViewPager2 viewPager2A = yyd.a(recyclerView);
        yydVar.e = viewPager2A;
        kl5 kl5Var = new kl5(yydVar, b);
        yydVar.b = kl5Var;
        viewPager2A.b(kl5Var);
        j35 j35Var = new j35(yydVar, b);
        yydVar.c = j35Var;
        registerAdapterDataObserver(j35Var);
        el5 el5Var = new el5(yydVar, (byte) 2);
        yydVar.d = el5Var;
        this.b.a(el5Var);
    }

    @Override // androidx.recyclerview.widget.c
    public final void onBindViewHolder(h hVar, int i) {
        c0e c0eVar = (c0e) hVar;
        long itemId = c0eVar.getItemId();
        int id = ((FrameLayout) c0eVar.itemView).getId();
        Long l = l(id);
        qjj qjjVar = this.f;
        if (l != null && l.longValue() != itemId) {
            n(l.longValue());
            qjjVar.h(l.longValue());
        }
        qjjVar.g(itemId, Integer.valueOf(id));
        long j = i;
        qjj qjjVar2 = this.d;
        if (!qjjVar2.b(j)) {
            Fragment fragmentI = i(i);
            fragmentI.setInitialSavedState((Fragment.SavedState) this.e.c(j));
            qjjVar2.g(j, fragmentI);
        }
        FrameLayout frameLayout = (FrameLayout) c0eVar.itemView;
        WeakHashMap weakHashMap = tj20.a;
        if (frameLayout.isAttachedToWindow()) {
            m(c0eVar);
        }
        k();
    }

    @Override // androidx.recyclerview.widget.c
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        yyd yydVar = this.g;
        yydVar.getClass();
        ViewPager2 viewPager2A = yyd.a(recyclerView);
        ((ArrayList) viewPager2A.d.b).remove((kl5) yydVar.b);
        zyd zydVar = (zyd) yydVar.f;
        zydVar.unregisterAdapterDataObserver((j35) yydVar.c);
        zydVar.b.c((el5) yydVar.d);
        yydVar.e = null;
        this.g = null;
    }

    @Override // androidx.recyclerview.widget.c
    public final boolean onFailedToRecycleView(h hVar) {
        return true;
    }

    @Override // androidx.recyclerview.widget.c
    public final void onViewAttachedToWindow(h hVar) {
        m((c0e) hVar);
        k();
    }

    @Override // androidx.recyclerview.widget.c
    public final void onViewRecycled(h hVar) {
        Long l = l(((FrameLayout) ((c0e) hVar).itemView).getId());
        if (l != null) {
            n(l.longValue());
            this.f.h(l.longValue());
        }
    }

    public zyd(Fragment fragment) {
        this(fragment.getChildFragmentManager(), fragment.getLifecycle());
    }
}
