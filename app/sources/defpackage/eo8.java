package defpackage;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.d;
import androidx.recyclerview.widget.h;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class eo8 extends d {
    public static TimeInterpolator s;
    public boolean g;
    public ArrayList h;
    public ArrayList i;
    public ArrayList j;
    public ArrayList k;
    public ArrayList l;
    public ArrayList m;
    public ArrayList n;
    public ArrayList o;
    public ArrayList p;
    public ArrayList q;
    public ArrayList r;

    public static void h(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((h) arrayList.get(size)).itemView.animate().cancel();
        }
    }

    @Override // androidx.recyclerview.widget.d
    public final boolean a(h hVar, h hVar2, xm xmVar, xm xmVar2) {
        int i;
        int i2;
        int i3 = xmVar.a;
        int i4 = xmVar.b;
        if (hVar2.shouldIgnore()) {
            int i5 = xmVar.a;
            i2 = xmVar.b;
            i = i5;
        } else {
            i = xmVar2.a;
            i2 = xmVar2.b;
        }
        if (hVar == hVar2) {
            return g(hVar, i3, i4, i, i2);
        }
        float translationX = hVar.itemView.getTranslationX();
        float translationY = hVar.itemView.getTranslationY();
        float alpha = hVar.itemView.getAlpha();
        l(hVar);
        hVar.itemView.setTranslationX(translationX);
        hVar.itemView.setTranslationY(translationY);
        hVar.itemView.setAlpha(alpha);
        l(hVar2);
        hVar2.itemView.setTranslationX(-((int) ((i - i3) - translationX)));
        hVar2.itemView.setTranslationY(-((int) ((i2 - i4) - translationY)));
        hVar2.itemView.setAlpha(0.0f);
        this.k.add(new co8(hVar, hVar2, i3, i4, i, i2));
        return true;
    }

    @Override // androidx.recyclerview.widget.d
    public final void d(h hVar) {
        ArrayList arrayList = this.l;
        ArrayList arrayList2 = this.m;
        ArrayList arrayList3 = this.n;
        View view = hVar.itemView;
        view.animate().cancel();
        ArrayList arrayList4 = this.j;
        int size = arrayList4.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((do8) arrayList4.get(size)).a == hVar) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                c(hVar);
                arrayList4.remove(size);
            }
        }
        j(this.k, hVar);
        if (this.h.remove(hVar)) {
            view.setAlpha(1.0f);
            c(hVar);
        }
        if (this.i.remove(hVar)) {
            view.setAlpha(1.0f);
            c(hVar);
        }
        for (int size2 = arrayList3.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList5 = (ArrayList) arrayList3.get(size2);
            j(arrayList5, hVar);
            if (arrayList5.isEmpty()) {
                arrayList3.remove(size2);
            }
        }
        for (int size3 = arrayList2.size() - 1; size3 >= 0; size3--) {
            ArrayList arrayList6 = (ArrayList) arrayList2.get(size3);
            for (int size4 = arrayList6.size() - 1; size4 >= 0; size4--) {
                if (((do8) arrayList6.get(size4)).a == hVar) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    c(hVar);
                    arrayList6.remove(size4);
                    if (!arrayList6.isEmpty()) {
                        break;
                    }
                    arrayList2.remove(size3);
                    break;
                }
            }
        }
        for (int size5 = arrayList.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList7 = (ArrayList) arrayList.get(size5);
            if (arrayList7.remove(hVar)) {
                view.setAlpha(1.0f);
                c(hVar);
                if (arrayList7.isEmpty()) {
                    arrayList.remove(size5);
                }
            }
        }
        this.q.remove(hVar);
        this.o.remove(hVar);
        this.r.remove(hVar);
        this.p.remove(hVar);
        i();
    }

    @Override // androidx.recyclerview.widget.d
    public final void e() {
        ArrayList arrayList = this.k;
        ArrayList arrayList2 = this.n;
        ArrayList arrayList3 = this.l;
        ArrayList arrayList4 = this.m;
        ArrayList arrayList5 = this.i;
        ArrayList arrayList6 = this.h;
        ArrayList arrayList7 = this.j;
        int size = arrayList7.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            do8 do8Var = (do8) arrayList7.get(size);
            View view = do8Var.a.itemView;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            c(do8Var.a);
            arrayList7.remove(size);
        }
        for (int size2 = arrayList6.size() - 1; size2 >= 0; size2--) {
            c((h) arrayList6.get(size2));
            arrayList6.remove(size2);
        }
        int size3 = arrayList5.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            h hVar = (h) arrayList5.get(size3);
            hVar.itemView.setAlpha(1.0f);
            c(hVar);
            arrayList5.remove(size3);
        }
        for (int size4 = arrayList.size() - 1; size4 >= 0; size4--) {
            co8 co8Var = (co8) arrayList.get(size4);
            h hVar2 = co8Var.a;
            if (hVar2 != null) {
                k(co8Var, hVar2);
            }
            h hVar3 = co8Var.b;
            if (hVar3 != null) {
                k(co8Var, hVar3);
            }
        }
        arrayList.clear();
        if (f()) {
            for (int size5 = arrayList4.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList8 = (ArrayList) arrayList4.get(size5);
                for (int size6 = arrayList8.size() - 1; size6 >= 0; size6--) {
                    do8 do8Var2 = (do8) arrayList8.get(size6);
                    View view2 = do8Var2.a.itemView;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    c(do8Var2.a);
                    arrayList8.remove(size6);
                    if (arrayList8.isEmpty()) {
                        arrayList4.remove(arrayList8);
                    }
                }
            }
            for (int size7 = arrayList3.size() - 1; size7 >= 0; size7--) {
                ArrayList arrayList9 = (ArrayList) arrayList3.get(size7);
                for (int size8 = arrayList9.size() - 1; size8 >= 0; size8--) {
                    h hVar4 = (h) arrayList9.get(size8);
                    hVar4.itemView.setAlpha(1.0f);
                    c(hVar4);
                    arrayList9.remove(size8);
                    if (arrayList9.isEmpty()) {
                        arrayList3.remove(arrayList9);
                    }
                }
            }
            for (int size9 = arrayList2.size() - 1; size9 >= 0; size9--) {
                ArrayList arrayList10 = (ArrayList) arrayList2.get(size9);
                for (int size10 = arrayList10.size() - 1; size10 >= 0; size10--) {
                    co8 co8Var2 = (co8) arrayList10.get(size10);
                    h hVar5 = co8Var2.a;
                    if (hVar5 != null) {
                        k(co8Var2, hVar5);
                    }
                    h hVar6 = co8Var2.b;
                    if (hVar6 != null) {
                        k(co8Var2, hVar6);
                    }
                    if (arrayList10.isEmpty()) {
                        arrayList2.remove(arrayList10);
                    }
                }
            }
            h(this.q);
            h(this.p);
            h(this.o);
            h(this.r);
            ArrayList arrayList11 = this.b;
            if (arrayList11.size() > 0) {
                fbu.u(arrayList11.get(0));
                throw null;
            }
            arrayList11.clear();
        }
    }

    @Override // androidx.recyclerview.widget.d
    public final boolean f() {
        return (this.i.isEmpty() && this.k.isEmpty() && this.j.isEmpty() && this.h.isEmpty() && this.p.isEmpty() && this.q.isEmpty() && this.o.isEmpty() && this.r.isEmpty() && this.m.isEmpty() && this.l.isEmpty() && this.n.isEmpty()) ? false : true;
    }

    public final boolean g(h hVar, int i, int i2, int i3, int i4) {
        View view = hVar.itemView;
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) hVar.itemView.getTranslationY());
        l(hVar);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0 && i6 == 0) {
            c(hVar);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationX(-i5);
        }
        if (i6 != 0) {
            view.setTranslationY(-i6);
        }
        this.j.add(new do8(hVar, translationX, translationY, i3, i4));
        return true;
    }

    public final void i() {
        if (f()) {
            return;
        }
        ArrayList arrayList = this.b;
        if (arrayList.size() <= 0) {
            arrayList.clear();
        } else {
            fbu.u(arrayList.get(0));
            throw null;
        }
    }

    public final void j(ArrayList arrayList, h hVar) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            co8 co8Var = (co8) arrayList.get(size);
            if (k(co8Var, hVar) && co8Var.a == null && co8Var.b == null) {
                arrayList.remove(co8Var);
            }
        }
    }

    public final boolean k(co8 co8Var, h hVar) {
        if (co8Var.b == hVar) {
            co8Var.b = null;
        } else {
            if (co8Var.a != hVar) {
                return false;
            }
            co8Var.a = null;
        }
        hVar.itemView.setAlpha(1.0f);
        hVar.itemView.setTranslationX(0.0f);
        hVar.itemView.setTranslationY(0.0f);
        c(hVar);
        return true;
    }

    public final void l(h hVar) {
        if (s == null) {
            s = new ValueAnimator().getInterpolator();
        }
        hVar.itemView.animate().setInterpolator(s);
        d(hVar);
    }
}
