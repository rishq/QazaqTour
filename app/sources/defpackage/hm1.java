package defpackage;

import android.app.Notification;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d;
import androidx.recyclerview.widget.h;
import androidx.work.impl.foreground.SystemForegroundService;
import com.qazaqtour.qazaqtour.ui.util.behavior.TopSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.ArrayList;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class hm1 implements Runnable {
    public final /* synthetic */ byte b;
    public final int c;
    public final Object d;
    public final Object e;

    public /* synthetic */ hm1(Object obj, int i, Object obj2, byte b) {
        this.b = b;
        this.e = obj;
        this.c = i;
        this.d = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList;
        tw3 tw3Var;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        ArrayList arrayList6;
        byte b = this.b;
        Object obj = this.e;
        int i = this.c;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                ((TextView) obj2).setTypeface((Typeface) obj, i);
                return;
            case 1:
                ((BottomSheetBehavior) obj).I((View) obj2, i, false);
                return;
            case 2:
                ((dw7) obj).c.e(i, (Bundle) obj2);
                return;
            case 3:
                a4h a4hVar = (a4h) obj2;
                h hVar = a4hVar.e;
                f4h f4hVar = (f4h) obj;
                RecyclerView recyclerView = f4hVar.r;
                if (recyclerView == null || !recyclerView.t || a4hVar.k || hVar.getAbsoluteAdapterPosition() == -1) {
                    return;
                }
                d itemAnimator = f4hVar.r.getItemAnimator();
                if (itemAnimator == null || !itemAnimator.f()) {
                    ArrayList arrayList7 = f4hVar.p;
                    int size = arrayList7.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        if (((a4h) arrayList7.get(i2)).l) {
                        }
                    }
                    f4hVar.m.onSwiped(hVar, i);
                    return;
                }
                f4hVar.r.post(this);
                return;
            case 4:
                wgi wgiVar = (wgi) obj;
                lpi lpiVar = (lpi) obj2;
                boolean z = wgiVar.d;
                AtomicInteger atomicInteger = wgiVar.e;
                ArrayList arrayList8 = wgiVar.c;
                if (wgiVar.isDone() || arrayList8 == null) {
                    oo3.D("Future was done before all dependencies completed", z);
                    return;
                }
                try {
                    oo3.D("Tried to set value from future which is not done", lpiVar.isDone());
                    arrayList8.set(i, k4q.S(lpiVar));
                    int iDecrementAndGet = atomicInteger.decrementAndGet();
                    oo3.D("Less than 0 remaining futures", iDecrementAndGet >= 0);
                    if (iDecrementAndGet == 0) {
                        if (arrayList6 != null) {
                            tw3Var = wgiVar.g;
                            arrayList2 = new ArrayList(arrayList6);
                            tw3Var.a(arrayList2);
                            return;
                        }
                        return;
                    }
                    return;
                } catch (ExecutionException e) {
                    if (z) {
                        wgiVar.g.b(e.getCause());
                    }
                    int iDecrementAndGet2 = atomicInteger.decrementAndGet();
                    oo3.D("Less than 0 remaining futures", iDecrementAndGet2 >= 0);
                    if (iDecrementAndGet2 == 0) {
                        if (arrayList5 != null) {
                            tw3Var = wgiVar.g;
                            arrayList2 = new ArrayList(arrayList5);
                        }
                        return;
                    }
                    return;
                } catch (RuntimeException e2) {
                    if (z) {
                        wgiVar.g.b(e2);
                    }
                    int iDecrementAndGet3 = atomicInteger.decrementAndGet();
                    oo3.D("Less than 0 remaining futures", iDecrementAndGet3 >= 0);
                    if (iDecrementAndGet3 == 0) {
                        if (arrayList4 != null) {
                            tw3Var = wgiVar.g;
                            arrayList2 = new ArrayList(arrayList4);
                        }
                        return;
                    }
                    return;
                } catch (Error e3) {
                    wgiVar.g.b(e3);
                    int iDecrementAndGet4 = atomicInteger.decrementAndGet();
                    oo3.D("Less than 0 remaining futures", iDecrementAndGet4 >= 0);
                    if (iDecrementAndGet4 == 0) {
                        if (arrayList3 != null) {
                            tw3Var = wgiVar.g;
                            arrayList2 = new ArrayList(arrayList3);
                        }
                        return;
                    }
                    return;
                } catch (CancellationException unused) {
                    if (z) {
                        wgiVar.cancel(false);
                    }
                    int iDecrementAndGet5 = atomicInteger.decrementAndGet();
                    oo3.D("Less than 0 remaining futures", iDecrementAndGet5 >= 0);
                    if (iDecrementAndGet5 == 0) {
                        if (arrayList != null) {
                            tw3Var = wgiVar.g;
                            arrayList2 = new ArrayList(arrayList);
                        }
                        return;
                    }
                    return;
                } finally {
                    int iDecrementAndGet6 = atomicInteger.decrementAndGet();
                    oo3.D("Less than 0 remaining futures", iDecrementAndGet6 >= 0);
                    if (iDecrementAndGet6 == 0) {
                        ArrayList arrayList9 = wgiVar.c;
                        if (arrayList9 != null) {
                            wgiVar.g.a(new ArrayList(arrayList9));
                        } else {
                            oo3.D(null, wgiVar.isDone());
                        }
                    }
                }
            case 5:
                RecyclerView recyclerView2 = (RecyclerView) obj2;
                recyclerView2.getClass();
                a3j.J(recyclerView2, r2j.H(((jew) obj).e) + i, 1);
                return;
            case 6:
                ((a3y) obj2).b((Intent) obj, i);
                return;
            case 7:
                ((SystemForegroundService) obj).f.notify(i, (Notification) obj2);
                return;
            case 8:
                TopSheetBehavior topSheetBehavior = (TopSheetBehavior) obj;
                gk20 gk20Var = topSheetBehavior.f;
                if (gk20Var == null || !gk20Var.g()) {
                    topSheetBehavior.w(i);
                    return;
                } else {
                    WeakHashMap weakHashMap = tj20.a;
                    ((View) obj2).postOnAnimation(this);
                    return;
                }
            case 9:
                for (h850 h850Var : (CopyOnWriteArraySet) obj2) {
                    g750 g750Var = (g750) obj;
                    if (!h850Var.d) {
                        if (i != -1) {
                            h850Var.b.c(i);
                        }
                        h850Var.c = true;
                        g750Var.mo635a(h850Var.a);
                    }
                }
                return;
            default:
                ((b560) obj2).t(i, (lpi) obj);
                return;
        }
    }

    public /* synthetic */ hm1(Object obj, int i, Object obj2, byte b, boolean z) {
        this.b = b;
        this.d = obj;
        this.c = i;
        this.e = obj2;
    }

    public /* synthetic */ hm1(Object obj, Object obj2, int i, byte b) {
        this.b = b;
        this.d = obj;
        this.e = obj2;
        this.c = i;
    }

    public /* synthetic */ hm1(Object obj, Object obj2, int i, byte b, boolean z) {
        this.b = b;
        this.e = obj;
        this.d = obj2;
        this.c = i;
    }
}
