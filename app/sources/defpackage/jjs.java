package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d;
import androidx.recyclerview.widget.h;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class jjs implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ RecyclerView c;

    public /* synthetic */ jjs(RecyclerView recyclerView, byte b) {
        this.b = b;
        this.c = recyclerView;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0118  */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        boolean z;
        byte b = this.b;
        RecyclerView recyclerView = this.c;
        switch (b) {
            case 0:
                if (recyclerView.v && !recyclerView.isLayoutRequested()) {
                    if (!recyclerView.t) {
                        recyclerView.requestLayout();
                    } else if (recyclerView.y) {
                        recyclerView.x = true;
                    } else {
                        recyclerView.p();
                    }
                    break;
                }
                break;
            default:
                d dVar = recyclerView.N;
                if (dVar != null) {
                    eo8 eo8Var = (eo8) dVar;
                    long j = eo8Var.d;
                    ArrayList<h> arrayList = eo8Var.h;
                    boolean zIsEmpty = arrayList.isEmpty();
                    ArrayList arrayList2 = eo8Var.j;
                    boolean zIsEmpty2 = arrayList2.isEmpty();
                    ArrayList arrayList3 = eo8Var.k;
                    boolean zIsEmpty3 = arrayList3.isEmpty();
                    ArrayList arrayList4 = eo8Var.i;
                    boolean zIsEmpty4 = arrayList4.isEmpty();
                    if (zIsEmpty && zIsEmpty2 && zIsEmpty4 && zIsEmpty3) {
                        z = false;
                    } else {
                        for (h hVar : arrayList) {
                            View view = hVar.itemView;
                            ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                            eo8Var.q.add(hVar);
                            viewPropertyAnimatorAnimate.setDuration(j).alpha(0.0f).setListener(new zn8(eo8Var, hVar, viewPropertyAnimatorAnimate, view)).start();
                            arrayList = arrayList;
                            zIsEmpty = zIsEmpty;
                        }
                        boolean z2 = zIsEmpty;
                        arrayList.clear();
                        byte b2 = 4;
                        if (!zIsEmpty2) {
                            ArrayList arrayList5 = new ArrayList();
                            arrayList5.addAll(arrayList2);
                            eo8Var.m.add(arrayList5);
                            arrayList2.clear();
                            a6e a6eVar = new a6e(eo8Var, arrayList5, false, b2);
                            if (z2) {
                                a6eVar.run();
                            } else {
                                View view2 = ((do8) arrayList5.get(0)).a.itemView;
                                WeakHashMap weakHashMap = tj20.a;
                                view2.postOnAnimationDelayed(a6eVar, j);
                            }
                        }
                        if (!zIsEmpty3) {
                            ArrayList arrayList6 = new ArrayList();
                            arrayList6.addAll(arrayList3);
                            eo8Var.n.add(arrayList6);
                            arrayList3.clear();
                            b6e b6eVar = new b6e(eo8Var, arrayList6, false, b2);
                            if (z2) {
                                b6eVar.run();
                            } else {
                                View view3 = ((co8) arrayList6.get(0)).a.itemView;
                                WeakHashMap weakHashMap2 = tj20.a;
                                view3.postOnAnimationDelayed(b6eVar, j);
                            }
                        }
                        if (zIsEmpty4) {
                            z = false;
                        } else {
                            ArrayList arrayList7 = new ArrayList();
                            arrayList7.addAll(arrayList4);
                            eo8Var.l.add(arrayList7);
                            arrayList4.clear();
                            d660 d660Var = new d660(eo8Var, arrayList7, false, b2);
                            if (z2 && zIsEmpty2 && zIsEmpty3) {
                                d660Var.run();
                                z = false;
                            } else {
                                if (z2) {
                                    j = 0;
                                }
                                long jMax = Math.max(!zIsEmpty2 ? eo8Var.e : 0L, zIsEmpty3 ? 0L : eo8Var.f) + j;
                                z = false;
                                View view4 = ((h) arrayList7.get(0)).itemView;
                                WeakHashMap weakHashMap3 = tj20.a;
                                view4.postOnAnimationDelayed(d660Var, jMax);
                            }
                        }
                    }
                } else {
                    z = false;
                }
                recyclerView.L1 = z;
                break;
        }
    }
}
