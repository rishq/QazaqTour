package defpackage;

import android.util.SparseIntArray;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.h;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class v7f extends c implements y7f {
    public final ArrayList b = new ArrayList();
    public ub3 c;
    public final un8 d;
    public final a72 e;

    public v7f() {
        un8 un8Var = new un8((Object) this, (byte) 20);
        this.d = un8Var;
        this.e = new a72(un8Var);
        new SparseIntArray();
        new SparseIntArray();
    }

    public final void a(t7f t7fVar) {
        if (t7fVar == null) {
            k530.m("Group cannot be null");
            return;
        }
        ArrayList arrayList = this.b;
        int iG = yg8.G(arrayList);
        t7fVar.g(this);
        arrayList.add(t7fVar);
        notifyItemRangeInserted(iG, t7fVar.a());
    }

    @Override // defpackage.y7f
    public final void b(t7f t7fVar, int i, int i2, Object obj) {
        notifyItemRangeChanged(g(t7fVar) + i, i2, obj);
    }

    @Override // defpackage.y7f
    public final void c(t7f t7fVar, int i, Object obj) {
        notifyItemChanged(g(t7fVar) + i, obj);
    }

    @Override // defpackage.y7f
    public final void e(t7f t7fVar, int i) {
        notifyItemChanged(g(t7fVar) + i);
    }

    @Override // defpackage.y7f
    public final void f(d8v d8vVar, int i, int i2) {
        notifyItemRangeRemoved(g(d8vVar) + i, i2);
    }

    public final int g(t7f t7fVar) {
        ArrayList arrayList = this.b;
        int iIndexOf = arrayList.indexOf(t7fVar);
        if (iIndexOf == -1) {
            return -1;
        }
        int iA = 0;
        for (int i = 0; i < iIndexOf; i++) {
            iA += ((t7f) arrayList.get(i)).a();
        }
        return iA;
    }

    @Override // androidx.recyclerview.widget.c
    public final int getItemCount() {
        return yg8.G(this.b);
    }

    @Override // androidx.recyclerview.widget.c
    public final long getItemId(int i) {
        return yg8.F(i, this.b).c;
    }

    @Override // androidx.recyclerview.widget.c
    public final int getItemViewType(int i) {
        ub3 ub3VarF = yg8.F(i, this.b);
        this.c = ub3VarF;
        if (ub3VarF != null) {
            return ub3VarF.j();
        }
        k530.m(fbu.f(i, "Invalid position "));
        return 0;
    }

    @Override // defpackage.y7f
    public final void h(t7f t7fVar, int i, int i2) {
        int iG = g(t7fVar);
        notifyItemMoved(i + iG, iG + i2);
    }

    public final void i(Collection collection) {
        ArrayList arrayList = this.b;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((t7f) it.next()).i(this);
        }
        arrayList.clear();
        arrayList.addAll(collection);
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            ((t7f) it2.next()).g(this);
        }
    }

    @Override // defpackage.y7f
    public final void j(d8v d8vVar, int i, int i2) {
        notifyItemRangeInserted(g(d8vVar) + i, i2);
    }

    public final void k(Collection collection, boolean z) {
        ke9 ke9VarV = oo3.v(new ge9(new ArrayList(this.b), collection), z);
        i(collection);
        ke9VarV.b(this.d);
    }

    public final void l(List list) {
        ArrayList arrayList = this.b;
        if (arrayList.isEmpty()) {
            k(list, true);
            return;
        }
        ge9 ge9Var = new ge9(new ArrayList(arrayList), list);
        a72 a72Var = this.e;
        a72Var.c = list;
        int i = a72Var.b + 1;
        a72Var.b = i;
        new he9(a72Var, ge9Var, i).execute(new Void[0]);
    }

    @Override // androidx.recyclerview.widget.c
    public final void onBindViewHolder(h hVar, int i, List list) {
        o8f o8fVar = (o8f) hVar;
        ub3 ub3VarF = yg8.F(i, this.b);
        ub3VarF.getClass();
        o8fVar.a = ub3VarF;
        ub3VarF.c(o8fVar.b, i, list);
    }

    @Override // androidx.recyclerview.widget.c
    public final h onCreateViewHolder(ViewGroup viewGroup, int i) {
        ub3 ub3Var;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        ub3 ub3Var2 = this.c;
        if (ub3Var2 == null || ub3Var2.j() != i) {
            int i2 = 0;
            while (true) {
                ArrayList arrayList = this.b;
                if (i2 >= yg8.G(arrayList)) {
                    k530.f(fbu.f(i, "Could not find model for view type: "));
                    return null;
                }
                ub3 ub3VarF = yg8.F(i2, arrayList);
                if (ub3VarF.j() == i) {
                    ub3Var = ub3VarF;
                } else {
                    i2++;
                }
            }
        } else {
            ub3Var = this.c;
        }
        return ub3Var.d(layoutInflaterFrom.inflate(ub3Var.j(), viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.c
    public final boolean onFailedToRecycleView(h hVar) {
        ((o8f) hVar).a.getClass();
        return true;
    }

    @Override // androidx.recyclerview.widget.c
    public final void onViewAttachedToWindow(h hVar) {
        o8f o8fVar = (o8f) hVar;
        super.onViewAttachedToWindow(o8fVar);
        o8fVar.a.n(o8fVar);
    }

    @Override // androidx.recyclerview.widget.c
    public final void onViewDetachedFromWindow(h hVar) {
        o8f o8fVar = (o8f) hVar;
        super.onViewDetachedFromWindow(o8fVar);
        o8fVar.a.o(o8fVar);
    }

    @Override // androidx.recyclerview.widget.c
    public final void onViewRecycled(h hVar) {
        o8f o8fVar = (o8f) hVar;
        o8fVar.a.p(o8fVar);
    }
}
