package androidx.fragment.app;

import android.animation.AnimatorSet;
import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.qazaqtour.qazaqtour.R;
import defpackage.cy3;
import defpackage.fbu;
import defpackage.gp;
import defpackage.iww;
import defpackage.j52;
import defpackage.jww;
import defpackage.kvd;
import defpackage.kww;
import defpackage.mww;
import defpackage.nzd;
import defpackage.om8;
import defpackage.oz4;
import defpackage.s39;
import defpackage.tj20;
import defpackage.uzd;
import defpackage.wg3;
import defpackage.z21;
import defpackage.zq8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.WeakHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class g {
    public final ViewGroup a;
    public final ArrayList b;
    public final ArrayList c;
    public boolean d;
    public boolean e;
    public boolean f;

    public g(ViewGroup viewGroup) {
        viewGroup.getClass();
        this.a = viewGroup;
        this.b = new ArrayList();
        this.c = new ArrayList();
    }

    public static void f(j52 j52Var, View view) {
        WeakHashMap weakHashMap = tj20.a;
        String transitionName = view.getTransitionName();
        if (transitionName != null) {
            j52Var.put(transitionName, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt.getVisibility() == 0) {
                    f(j52Var, childAt);
                }
            }
        }
    }

    public static final g j(ViewGroup viewGroup, y yVar) {
        viewGroup.getClass();
        yVar.getClass();
        yVar.N().getClass();
        Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
        if (tag instanceof g) {
            return (g) tag;
        }
        g gVar = new g(viewGroup);
        viewGroup.setTag(R.id.special_effects_controller_view_tag, gVar);
        return gVar;
    }

    public static boolean k(ArrayList arrayList) {
        boolean z;
        Iterator it = arrayList.iterator();
        loop0: while (true) {
            z = true;
            while (true) {
                if (!it.hasNext()) {
                    break loop0;
                }
                f0 f0Var = (f0) it.next();
                if (!f0Var.k.isEmpty()) {
                    ArrayList arrayList2 = f0Var.k;
                    if (!arrayList2.isEmpty()) {
                        Iterator it2 = arrayList2.iterator();
                        do {
                            if (!it2.hasNext()) {
                                break;
                            }
                        } while (((iww) it2.next()).b());
                    } else {
                        break;
                    }
                }
                z = false;
            }
        }
        if (z) {
            ArrayList arrayList3 = new ArrayList();
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                oz4.w(arrayList3, ((f0) it3.next()).k);
            }
            if (!arrayList3.isEmpty()) {
                return true;
            }
        }
        return false;
    }

    public final void a(f0 f0Var) {
        f0Var.getClass();
        if (f0Var.i) {
            mww mwwVar = f0Var.a;
            View viewRequireView = f0Var.c.requireView();
            viewRequireView.getClass();
            mwwVar.applyState(viewRequireView, this.a);
            f0Var.i = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:122:0x03f6 A[LOOP:7: B:120:0x03f0->B:122:0x03f6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:126:0x0413  */
    /* JADX WARN: Code duplicated, block: B:139:0x0462  */
    /* JADX WARN: Code duplicated, block: B:140:0x0466  */
    /* JADX WARN: Code duplicated, block: B:145:0x047e  */
    /* JADX WARN: Code duplicated, block: B:189:0x042b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:190:0x0435 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:191:0x0431 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:192:0x045c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:193:0x0445 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:194:0x043f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:196:0x040d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:198:0x040d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:202:0x04a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:203:0x0492 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:204:0x048c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:205:0x04c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:206:0x04af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:207:0x04a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:210:0x0478 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:212:0x0478 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x00eb  */
    public final void b(ArrayList arrayList, boolean z) {
        Object next;
        Object objPrevious;
        boolean z2;
        Object obj;
        ArrayList<c> arrayList2;
        int i;
        boolean z3;
        Pair pair;
        ArrayList<c> arrayList3;
        ArrayList arrayList4;
        Iterator it;
        boolean zIsEmpty;
        boolean z4;
        f0 f0Var;
        Fragment fragment;
        f0 f0Var2;
        s39 s39VarB;
        Fragment fragment2;
        int i2 = 2;
        if (y.P(2)) {
            Log.v("FragmentManager", "Collecting Effects");
        }
        Iterator it2 = arrayList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            f0 f0Var3 = (f0) next;
            kww kwwVar = mww.Companion;
            View view = f0Var3.c.mView;
            view.getClass();
            kwwVar.getClass();
            mww mwwVarA = kww.a(view);
            mww mwwVar = mww.VISIBLE;
            if (mwwVarA == mwwVar && f0Var3.a != mwwVar) {
                break;
            }
        }
        f0 f0Var4 = (f0) next;
        ListIterator listIterator = arrayList.listIterator(arrayList.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
            f0 f0Var5 = (f0) objPrevious;
            kww kwwVar2 = mww.Companion;
            View view2 = f0Var5.c.mView;
            view2.getClass();
            kwwVar2.getClass();
            mww mwwVarA2 = kww.a(view2);
            mww mwwVar2 = mww.VISIBLE;
            if (mwwVarA2 != mwwVar2 && f0Var5.a == mwwVar2) {
                break;
            }
        }
        f0 f0Var6 = (f0) objPrevious;
        if (y.P(2)) {
            Log.v("FragmentManager", "Executing operations from " + f0Var4 + " to " + f0Var6);
        }
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        Fragment fragment3 = ((f0) CollectionsKt.d0(arrayList)).c;
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            kvd kvdVar = ((f0) it3.next()).c.mAnimationInfo;
            kvd kvdVar2 = fragment3.mAnimationInfo;
            kvdVar.b = kvdVar2.b;
            kvdVar.c = kvdVar2.c;
            kvdVar.d = kvdVar2.d;
            kvdVar.e = kvdVar2.e;
        }
        Iterator it4 = arrayList.iterator();
        while (true) {
            z2 = false;
            if (!it4.hasNext()) {
                break;
            }
            f0 f0Var7 = (f0) it4.next();
            arrayList5.add(new c(f0Var7, z));
            if (z) {
                if (f0Var7 == f0Var4) {
                    z2 = true;
                }
            } else if (f0Var7 == f0Var6) {
                z2 = true;
            }
            arrayList6.add(new zq8(f0Var7, z, z2));
            f0Var7.d.add(new om8(this, f0Var7, (byte) 3));
        }
        ArrayList arrayList7 = new ArrayList();
        for (Object obj2 : arrayList6) {
            if (!((zq8) obj2).a()) {
                arrayList7.add(obj2);
            }
        }
        ArrayList<zq8> arrayList8 = new ArrayList();
        for (Object obj3 : arrayList7) {
            if (((zq8) obj3).b() != null) {
                arrayList8.add(obj3);
            }
        }
        uzd uzdVar = null;
        for (zq8 zq8Var : arrayList8) {
            uzd uzdVarB = zq8Var.b();
            if (uzdVar != null && uzdVarB != uzdVar) {
                StringBuilder sb = new StringBuilder("Mixing framework transitions and AndroidX transitions is not allowed. Fragment ");
                sb.append(zq8Var.a.c);
                sb.append(" returned Transition ");
                wg3.l(cy3.n(sb, " which uses a different Transition type than other Fragments.", zq8Var.b));
                return;
            }
            uzdVar = uzdVarB;
        }
        if (uzdVar != null) {
            ArrayList arrayList9 = new ArrayList();
            ArrayList arrayList10 = arrayList8;
            ArrayList arrayList11 = new ArrayList();
            j52 j52Var = new j52(0);
            ArrayList<String> arrayList12 = new ArrayList<>();
            ArrayList<String> arrayList13 = new ArrayList<>();
            ArrayList<String> arrayList14 = arrayList12;
            j52 j52Var2 = new j52(0);
            ArrayList<String> arrayList15 = arrayList13;
            j52 j52Var3 = new j52(0);
            Iterator it5 = arrayList10.iterator();
            loop10: while (true) {
                obj = null;
                while (true) {
                    if (!it5.hasNext()) {
                        break loop10;
                    }
                    int i3 = i2;
                    Object obj4 = ((zq8) it5.next()).d;
                    if (obj4 == null || f0Var4 == null) {
                        z3 = z2;
                    } else {
                        Fragment fragment4 = f0Var4.c;
                        if (f0Var6 != null) {
                            Fragment fragment5 = f0Var6.c;
                            Object objY = uzdVar.y(uzdVar.h(obj4));
                            arrayList5 = arrayList5;
                            ArrayList<String> sharedElementSourceNames = fragment5.getSharedElementSourceNames();
                            sharedElementSourceNames.getClass();
                            uzdVar = uzdVar;
                            ArrayList<String> sharedElementSourceNames2 = fragment4.getSharedElementSourceNames();
                            sharedElementSourceNames2.getClass();
                            arrayList9 = arrayList9;
                            ArrayList<String> sharedElementTargetNames = fragment4.getSharedElementTargetNames();
                            sharedElementTargetNames.getClass();
                            arrayList11 = arrayList11;
                            int size = sharedElementTargetNames.size();
                            arrayList10 = arrayList10;
                            int i4 = 0;
                            while (i4 < size) {
                                int i5 = size;
                                int iIndexOf = sharedElementSourceNames.indexOf(sharedElementTargetNames.get(i4));
                                ArrayList<String> arrayList16 = sharedElementTargetNames;
                                if (iIndexOf != -1) {
                                    sharedElementSourceNames.set(iIndexOf, sharedElementSourceNames2.get(i4));
                                }
                                i4++;
                                size = i5;
                                sharedElementTargetNames = arrayList16;
                            }
                            ArrayList<String> sharedElementTargetNames2 = fragment5.getSharedElementTargetNames();
                            sharedElementTargetNames2.getClass();
                            if (z) {
                                fragment4.getEnterTransitionCallback();
                                fragment5.getExitTransitionCallback();
                                pair = new Pair(null, null);
                            } else {
                                fragment4.getExitTransitionCallback();
                                fragment5.getEnterTransitionCallback();
                                pair = new Pair(null, null);
                            }
                            fbu.u(pair.b);
                            fbu.u(pair.c);
                            int i6 = 0;
                            for (int size2 = sharedElementSourceNames.size(); i6 < size2; size2 = size2) {
                                String str = sharedElementSourceNames.get(i6);
                                str.getClass();
                                String str2 = str;
                                String str3 = sharedElementTargetNames2.get(i6);
                                str3.getClass();
                                j52Var.put(str2, str3);
                                i6++;
                            }
                            if (y.P(i3)) {
                                Log.v("FragmentManager", ">>> entering view names <<<");
                                for (Iterator<String> it6 = sharedElementTargetNames2.iterator(); it6.hasNext(); it6 = it6) {
                                    Log.v("FragmentManager", "Name: " + it6.next());
                                }
                                Log.v("FragmentManager", ">>> exiting view names <<<");
                                for (Iterator<String> it7 = sharedElementSourceNames.iterator(); it7.hasNext(); it7 = it7) {
                                    Log.v("FragmentManager", "Name: " + it7.next());
                                }
                            }
                            View view3 = fragment4.mView;
                            view3.getClass();
                            f(j52Var2, view3);
                            j52Var2.o(sharedElementSourceNames);
                            j52Var.o(j52Var2.keySet());
                            View view4 = fragment5.mView;
                            view4.getClass();
                            f(j52Var3, view4);
                            j52Var3.o(sharedElementTargetNames2);
                            j52Var3.o(j52Var.values());
                            nzd.a(j52Var, j52Var3);
                            byte b = 17;
                            oz4.y(j52Var2.entrySet(), new gp(j52Var.keySet(), b), false);
                            oz4.y(j52Var3.entrySet(), new gp(j52Var.values(), b), false);
                            if (j52Var.isEmpty()) {
                                Log.i("FragmentManager", "Ignoring shared elements transition " + objY + " between " + f0Var4 + " and " + f0Var6 + " as there are no matching elements in both the entering and exiting fragment. In order to run a SharedElementTransition, both fragments involved must have the element.");
                                arrayList9.clear();
                                arrayList11.clear();
                                arrayList15 = sharedElementSourceNames;
                                z2 = false;
                                arrayList14 = sharedElementTargetNames2;
                                i2 = i3;
                                arrayList5 = arrayList5;
                                uzdVar = uzdVar;
                                arrayList9 = arrayList9;
                                arrayList11 = arrayList11;
                                arrayList10 = arrayList10;
                            } else {
                                arrayList15 = sharedElementSourceNames;
                                z2 = false;
                                arrayList14 = sharedElementTargetNames2;
                                obj = objY;
                            }
                        } else {
                            z3 = false;
                        }
                        i2 = i3;
                        arrayList5 = arrayList5;
                        uzdVar = uzdVar;
                        arrayList9 = arrayList9;
                        arrayList11 = arrayList11;
                        arrayList10 = arrayList10;
                    }
                    z2 = z3;
                    i2 = i3;
                    arrayList5 = arrayList5;
                    uzdVar = uzdVar;
                    arrayList9 = arrayList9;
                    arrayList11 = arrayList11;
                    arrayList10 = arrayList10;
                }
            }
            arrayList2 = arrayList5;
            uzd uzdVar2 = uzdVar;
            ArrayList arrayList17 = arrayList9;
            ArrayList arrayList18 = arrayList11;
            ArrayList arrayList19 = arrayList10;
            i = i2;
            if (obj == null) {
                if (!arrayList19.isEmpty()) {
                    Iterator it8 = arrayList19.iterator();
                    while (true) {
                        if (it8.hasNext()) {
                            if (((zq8) it8.next()).b == null) {
                            }
                        }
                    }
                }
            }
            f fVar = new f(arrayList19, f0Var4, f0Var6, uzdVar2, obj, arrayList17, arrayList18, j52Var, arrayList14, arrayList15, j52Var2, j52Var3, z);
            Iterator it9 = arrayList19.iterator();
            while (it9.hasNext()) {
                ((zq8) it9.next()).a.j.add(fVar);
            }
            arrayList3 = new ArrayList();
            arrayList4 = new ArrayList();
            it = arrayList2.iterator();
            while (it.hasNext()) {
                oz4.w(arrayList4, ((c) it.next()).a.k);
            }
            zIsEmpty = arrayList4.isEmpty();
            z4 = false;
            for (c cVar : arrayList2) {
                Context context = this.a.getContext();
                f0Var2 = cVar.a;
                context.getClass();
                s39VarB = cVar.b(context);
                if (s39VarB != null) {
                    if (((AnimatorSet) s39VarB.d) == null) {
                        arrayList3.add(cVar);
                    } else {
                        fragment2 = f0Var2.c;
                        if (!f0Var2.k.isEmpty()) {
                            if (f0Var2.a == mww.GONE) {
                                f0Var2.i = false;
                            }
                            f0Var2.j.add(new d(cVar));
                            z4 = true;
                        } else if (y.P(i)) {
                            Log.v("FragmentManager", "Ignoring Animator set on " + fragment2 + " as this Fragment was involved in a Transition.");
                        }
                    }
                }
            }
            for (c cVar2 : arrayList3) {
                f0Var = cVar2.a;
                fragment = f0Var.c;
                if (zIsEmpty) {
                    if (z4) {
                        f0Var.j.add(new b(cVar2));
                    } else if (y.P(i)) {
                        Log.v(r2, "Ignoring Animation set on " + fragment + " as Animations cannot run alongside Animators.");
                    }
                } else if (y.P(i)) {
                    Log.v(r2, "Ignoring Animation set on " + fragment + " as Animations cannot run alongside Transitions.");
                }
            }
        }
        arrayList2 = arrayList5;
        i = 2;
        arrayList3 = new ArrayList();
        arrayList4 = new ArrayList();
        it = arrayList2.iterator();
        while (it.hasNext()) {
            oz4.w(arrayList4, ((c) it.next()).a.k);
        }
        zIsEmpty = arrayList4.isEmpty();
        z4 = false;
        while (r3.hasNext()) {
            Context context2 = this.a.getContext();
            f0Var2 = cVar.a;
            context2.getClass();
            s39VarB = cVar.b(context2);
            if (s39VarB != null) {
                if (((AnimatorSet) s39VarB.d) == null) {
                    arrayList3.add(cVar);
                } else {
                    fragment2 = f0Var2.c;
                    if (!f0Var2.k.isEmpty()) {
                        if (f0Var2.a == mww.GONE) {
                            f0Var2.i = false;
                        }
                        f0Var2.j.add(new d(cVar));
                        z4 = true;
                    } else if (y.P(i)) {
                        Log.v("FragmentManager", "Ignoring Animator set on " + fragment2 + " as this Fragment was involved in a Transition.");
                    }
                }
            }
        }
        while (r0.hasNext()) {
            f0Var = cVar2.a;
            fragment = f0Var.c;
            if (zIsEmpty) {
                if (y.P(i)) {
                    Log.v(r2, "Ignoring Animation set on " + fragment + " as Animations cannot run alongside Transitions.");
                }
            } else if (z4) {
                f0Var.j.add(new b(cVar2));
            } else if (y.P(i)) {
                Log.v(r2, "Ignoring Animation set on " + fragment + " as Animations cannot run alongside Animators.");
            }
        }
    }

    public final void c(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            oz4.w(arrayList2, ((f0) it.next()).k);
        }
        List listM0 = CollectionsKt.M0(CollectionsKt.Q0(arrayList2));
        int size = listM0.size();
        for (int i = 0; i < size; i++) {
            ((iww) listM0.get(i)).d(this.a);
        }
        int size2 = arrayList.size();
        for (int i2 = 0; i2 < size2; i2++) {
            a((f0) arrayList.get(i2));
        }
        List listM1 = CollectionsKt.M0(arrayList);
        int size3 = listM1.size();
        for (int i3 = 0; i3 < size3; i3++) {
            f0 f0Var = (f0) listM1.get(i3);
            if (f0Var.k.isEmpty()) {
                f0Var.b();
            }
        }
    }

    public final void d(mww mwwVar, jww jwwVar, a0 a0Var) {
        synchronized (this.b) {
            try {
                f0 f0VarG = g(a0Var.c);
                if (f0VarG == null) {
                    Fragment fragment = a0Var.c;
                    f0VarG = (fragment.mTransitioning || fragment.mRemoving) ? h(fragment) : null;
                }
                if (f0VarG != null) {
                    f0VarG.d(mwwVar, jwwVar);
                    return;
                }
                final f0 f0Var = new f0(mwwVar, jwwVar, a0Var);
                this.b.add(f0Var);
                f0Var.d.add(new Runnable() { // from class: androidx.fragment.app.e0
                    @Override // java.lang.Runnable
                    public final void run() {
                        g gVar = this.b;
                        ArrayList arrayList = gVar.b;
                        f0 f0Var2 = f0Var;
                        if (arrayList.contains(f0Var2)) {
                            mww mwwVar2 = f0Var2.a;
                            View view = f0Var2.c.mView;
                            view.getClass();
                            mwwVar2.applyState(view, gVar.a);
                        }
                    }
                });
                f0Var.d.add(new z21(this, f0Var, (byte) 21));
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e() {
        boolean z;
        if (this.f) {
            return;
        }
        if (!this.a.isAttachedToWindow()) {
            i();
            this.e = false;
            return;
        }
        synchronized (this.b) {
            try {
                ArrayList<f0> arrayList = new ArrayList(this.c);
                this.c.clear();
                Iterator it = arrayList.iterator();
                while (true) {
                    z = true;
                    if (!it.hasNext()) {
                        break;
                    }
                    f0 f0Var = (f0) it.next();
                    if (this.b.isEmpty() || !f0Var.c.mTransitioning) {
                        z = false;
                    }
                    f0Var.g = z;
                }
                for (f0 f0Var2 : arrayList) {
                    if (this.d) {
                        if (y.P(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Completing non-seekable operation " + f0Var2);
                        }
                        f0Var2.b();
                    } else {
                        if (y.P(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + f0Var2);
                        }
                        f0Var2.a(this.a);
                    }
                    this.d = false;
                    if (!f0Var2.f) {
                        this.c.add(f0Var2);
                    }
                }
                if (!this.b.isEmpty()) {
                    n();
                    ArrayList arrayList2 = new ArrayList(this.b);
                    if (arrayList2.isEmpty()) {
                        return;
                    }
                    this.b.clear();
                    this.c.addAll(arrayList2);
                    if (y.P(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Executing pending operations");
                    }
                    b(arrayList2, this.e);
                    boolean zK = k(arrayList2);
                    Iterator it2 = arrayList2.iterator();
                    boolean z2 = true;
                    while (it2.hasNext()) {
                        if (!((f0) it2.next()).c.mTransitioning) {
                            z2 = false;
                        }
                    }
                    if (!z2 || zK) {
                        z = false;
                    }
                    this.d = z;
                    if (y.P(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Operation seekable = " + zK + " \ntransition = " + z2);
                    }
                    if (!z2) {
                        m(arrayList2);
                        c(arrayList2);
                    } else if (zK) {
                        m(arrayList2);
                        int size = arrayList2.size();
                        for (int i = 0; i < size; i++) {
                            a((f0) arrayList2.get(i));
                        }
                    }
                    this.e = false;
                    if (y.P(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Finished executing pending operations");
                    }
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final f0 g(Fragment fragment) {
        Object next;
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            next = it.next();
            f0 f0Var = (f0) next;
            if (f0Var.c.equals(fragment) && !f0Var.e) {
                return (f0) next;
            }
        }
        next = null;
        return (f0) next;
    }

    public final f0 h(Fragment fragment) {
        Object next;
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            next = it.next();
            f0 f0Var = (f0) next;
            if (f0Var.c.equals(fragment) && !f0Var.e) {
                return (f0) next;
            }
        }
        next = null;
        return (f0) next;
    }

    public final void i() {
        if (y.P(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Forcing all operations to complete");
        }
        boolean zIsAttachedToWindow = this.a.isAttachedToWindow();
        synchronized (this.b) {
            try {
                n();
                m(this.b);
                ArrayList<f0> arrayList = new ArrayList(this.c);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((f0) it.next()).g = false;
                }
                for (f0 f0Var : arrayList) {
                    if (y.P(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: " + (zIsAttachedToWindow ? "" : "Container " + this.a + " is not attached to window. ") + "Cancelling running operation " + f0Var);
                    }
                    f0Var.a(this.a);
                }
                ArrayList<f0> arrayList2 = new ArrayList(this.b);
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    ((f0) it2.next()).g = false;
                }
                for (f0 f0Var2 : arrayList2) {
                    if (y.P(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: " + (zIsAttachedToWindow ? "" : "Container " + this.a + " is not attached to window. ") + "Cancelling pending operation " + f0Var2);
                    }
                    f0Var2.a(this.a);
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void l() {
        Object objPrevious;
        synchronized (this.b) {
            try {
                n();
                ArrayList arrayList = this.b;
                ListIterator listIterator = arrayList.listIterator(arrayList.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator.previous();
                    f0 f0Var = (f0) objPrevious;
                    kww kwwVar = mww.Companion;
                    View view = f0Var.c.mView;
                    view.getClass();
                    kwwVar.getClass();
                    mww mwwVarA = kww.a(view);
                    mww mwwVar = f0Var.a;
                    mww mwwVar2 = mww.VISIBLE;
                    if (mwwVar == mwwVar2 && mwwVarA != mwwVar2) {
                        break;
                    }
                }
                f0 f0Var2 = (f0) objPrevious;
                Fragment fragment = f0Var2 != null ? f0Var2.c : null;
                this.f = fragment != null ? fragment.isPostponed() : false;
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void m(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            f0 f0Var = (f0) arrayList.get(i);
            a0 a0Var = f0Var.l;
            Fragment fragment = a0Var.c;
            if (!f0Var.h) {
                f0Var.h = true;
                jww jwwVar = f0Var.b;
                if (jwwVar == jww.ADDING) {
                    View viewFindFocus = fragment.mView.findFocus();
                    if (viewFindFocus != null) {
                        fragment.setFocusedView(viewFindFocus);
                        if (y.P(2)) {
                            Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + fragment);
                        }
                    }
                    View viewRequireView = f0Var.c.requireView();
                    viewRequireView.getClass();
                    if (viewRequireView.getParent() == null) {
                        if (y.P(2)) {
                            Log.v("FragmentManager", "Adding fragment " + fragment + " view " + viewRequireView + " to container in onStart");
                        }
                        a0Var.b();
                        viewRequireView.setAlpha(0.0f);
                    }
                    if (viewRequireView.getAlpha() == 0.0f && viewRequireView.getVisibility() == 0) {
                        if (y.P(2)) {
                            Log.v("FragmentManager", "Making view " + viewRequireView + " INVISIBLE in onStart");
                        }
                        viewRequireView.setVisibility(4);
                    }
                    viewRequireView.setAlpha(fragment.getPostOnViewCreatedAlpha());
                    if (y.P(2)) {
                        Log.v("FragmentManager", "Setting view alpha to " + fragment.getPostOnViewCreatedAlpha() + " in onStart");
                    }
                } else if (jwwVar == jww.REMOVING) {
                    View viewRequireView2 = fragment.requireView();
                    viewRequireView2.getClass();
                    if (y.P(2)) {
                        Log.v("FragmentManager", "Clearing focus " + viewRequireView2.findFocus() + " on view " + viewRequireView2 + " for Fragment " + fragment);
                    }
                    viewRequireView2.clearFocus();
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            oz4.w(arrayList2, ((f0) it.next()).k);
        }
        List listM0 = CollectionsKt.M0(CollectionsKt.Q0(arrayList2));
        int size2 = listM0.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((iww) listM0.get(i2)).g(this.a);
        }
    }

    public final void n() {
        for (f0 f0Var : this.b) {
            if (f0Var.b == jww.ADDING) {
                View viewRequireView = f0Var.c.requireView();
                viewRequireView.getClass();
                kww kwwVar = mww.Companion;
                int visibility = viewRequireView.getVisibility();
                kwwVar.getClass();
                f0Var.d(kww.b(visibility), jww.NONE);
            }
        }
    }
}
