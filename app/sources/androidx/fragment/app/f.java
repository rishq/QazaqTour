package androidx.fragment.app;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import defpackage.els;
import defpackage.g74;
import defpackage.h1;
import defpackage.ig5;
import defpackage.iww;
import defpackage.j52;
import defpackage.jk20;
import defpackage.jz4;
import defpackage.k51;
import defpackage.mww;
import defpackage.n8o;
import defpackage.nzd;
import defpackage.om8;
import defpackage.ox2;
import defpackage.szd;
import defpackage.tj20;
import defpackage.tzd;
import defpackage.uzd;
import defpackage.xq8;
import defpackage.yq8;
import defpackage.zq8;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class f extends iww {
    public final ArrayList c;
    public final f0 d;
    public final f0 e;
    public final uzd f;
    public final Object g;
    public final ArrayList h;
    public final ArrayList i;
    public final j52 j;
    public final ArrayList k;
    public final ArrayList l;
    public final j52 m;
    public final j52 n;
    public final boolean o;
    public final g74 p;
    public Object q;
    public boolean r;

    public f(ArrayList arrayList, f0 f0Var, f0 f0Var2, uzd uzdVar, Object obj, ArrayList arrayList2, ArrayList arrayList3, j52 j52Var, ArrayList arrayList4, ArrayList arrayList5, j52 j52Var2, j52 j52Var3, boolean z) {
        arrayList4.getClass();
        this.c = arrayList;
        this.d = f0Var;
        this.e = f0Var2;
        this.f = uzdVar;
        this.g = obj;
        this.h = arrayList2;
        this.i = arrayList3;
        this.j = j52Var;
        this.k = arrayList4;
        this.l = arrayList5;
        this.m = j52Var2;
        this.n = j52Var3;
        this.o = z;
        this.p = new g74();
    }

    public static void h(View view, ArrayList arrayList) {
        if (!(view instanceof ViewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(view);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int i = jk20.a;
        if (viewGroup.isTransitionGroup()) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(view);
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if (childAt.getVisibility() == 0) {
                h(childAt, arrayList);
            }
        }
    }

    @Override // defpackage.iww
    public final boolean b() {
        Object obj;
        uzd uzdVar = this.f;
        if (!uzdVar.l()) {
            return false;
        }
        ArrayList<zq8> arrayList = this.c;
        if (!arrayList.isEmpty()) {
            for (zq8 zq8Var : arrayList) {
                if (Build.VERSION.SDK_INT < 34 || (obj = zq8Var.b) == null || !uzdVar.m(obj)) {
                    return false;
                }
            }
        }
        Object obj2 = this.g;
        return obj2 == null || uzdVar.m(obj2);
    }

    @Override // defpackage.iww
    public final void c(ViewGroup viewGroup) {
        viewGroup.getClass();
        this.p.a();
    }

    @Override // defpackage.iww
    public final void d(ViewGroup viewGroup) {
        viewGroup.getClass();
        boolean zIsLaidOut = viewGroup.isLaidOut();
        ArrayList<zq8> arrayList = this.c;
        if (!zIsLaidOut || this.r) {
            for (zq8 zq8Var : arrayList) {
                f0 f0Var = zq8Var.a;
                if (y.P(2)) {
                    if (this.r) {
                        Log.v("FragmentManager", "SpecialEffectsController: TransitionSeekController was not created. Completing operation " + f0Var);
                    } else {
                        Log.v("FragmentManager", "SpecialEffectsController: Container " + viewGroup + " has not been laid out. Completing operation " + f0Var);
                    }
                }
                zq8Var.a.c(this);
            }
            this.r = false;
            return;
        }
        Object obj = this.q;
        uzd uzdVar = this.f;
        f0 f0Var2 = this.e;
        f0 f0Var3 = this.d;
        if (obj != null) {
            uzdVar.c(obj);
            if (y.P(2)) {
                Log.v("FragmentManager", "Ending execution of operations from " + f0Var3 + " to " + f0Var2);
                return;
            }
            return;
        }
        Pair pairI = i(viewGroup, f0Var2, f0Var3);
        ArrayList arrayList2 = (ArrayList) pairI.b;
        Object obj2 = pairI.c;
        ArrayList<f0> arrayList3 = new ArrayList(jz4.q(10, arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList3.add(((zq8) it.next()).a);
        }
        for (f0 f0Var4 : arrayList3) {
            uzdVar.u(f0Var4.c, obj2, this.p, new xq8(f0Var4, this, (byte) 1));
        }
        k(arrayList2, viewGroup, new yq8(this, viewGroup, obj2));
        if (y.P(2)) {
            Log.v("FragmentManager", "Completed executing operations from " + f0Var3 + " to " + f0Var2);
        }
    }

    @Override // defpackage.iww
    public final void e(ox2 ox2Var, ViewGroup viewGroup) {
        viewGroup.getClass();
        Object obj = this.q;
        if (obj != null) {
            this.f.r(obj, ox2Var.c);
        }
    }

    @Override // defpackage.iww
    public final void f(ViewGroup viewGroup) {
        Object obj;
        viewGroup.getClass();
        boolean zIsLaidOut = viewGroup.isLaidOut();
        ArrayList arrayList = this.c;
        if (!zIsLaidOut) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                f0 f0Var = ((zq8) it.next()).a;
                if (y.P(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Container " + viewGroup + " has not been laid out. Skipping onStart for operation " + f0Var);
                }
            }
            return;
        }
        boolean zJ = j();
        f0 f0Var2 = this.e;
        f0 f0Var3 = this.d;
        if (zJ && (obj = this.g) != null && !b()) {
            Log.i("FragmentManager", "Ignoring shared elements transition " + obj + " between " + f0Var3 + " and " + f0Var2 + " as neither fragment has set a Transition. In order to run a SharedElementTransition, you must also set either an enter or exit transition on a fragment involved in the transaction. The sharedElementTransition will run after the back gesture has been committed.");
        }
        if (b() && j()) {
            els elsVar = new els();
            Pair pairI = i(viewGroup, f0Var2, f0Var3);
            ArrayList arrayList2 = (ArrayList) pairI.b;
            Object obj2 = pairI.c;
            ArrayList<f0> arrayList3 = new ArrayList(jz4.q(10, arrayList));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList3.add(((zq8) it2.next()).a);
            }
            for (f0 f0Var4 : arrayList3) {
                ig5 ig5Var = new ig5(elsVar, (byte) 9);
                Fragment fragment = f0Var4.c;
                this.f.v(obj2, this.p, ig5Var, new xq8(f0Var4, this, (byte) 0));
            }
            k(arrayList2, viewGroup, new k51(this, viewGroup, obj2, elsVar, (byte) 1));
        }
    }

    public final Pair i(ViewGroup viewGroup, f0 f0Var, f0 f0Var2) {
        ArrayList arrayList;
        ArrayList arrayList2;
        Object obj;
        uzd uzdVar;
        Object obj2;
        ArrayList arrayList3;
        f0Var = f0Var;
        View view = new View(viewGroup.getContext());
        Rect rect = new Rect();
        ArrayList arrayList4 = this.c;
        Iterator it = arrayList4.iterator();
        View view2 = null;
        boolean z = false;
        while (true) {
            boolean zHasNext = it.hasNext();
            arrayList = this.i;
            arrayList2 = this.h;
            obj = this.g;
            uzdVar = this.f;
            if (!zHasNext) {
                break;
            }
            if (((zq8) it.next()).d != null && f0Var2 != null && f0Var != null && !this.j.isEmpty() && obj != null) {
                Fragment fragment = f0Var.c;
                Fragment fragment2 = f0Var2.c;
                szd szdVar = nzd.a;
                if (this.o) {
                    fragment2.getEnterTransitionCallback();
                } else {
                    fragment.getEnterTransitionCallback();
                }
                n8o.a(viewGroup, new h1(f0Var, f0Var2, this, HttpConstants.CR));
                j52 j52Var = this.m;
                arrayList2.addAll(j52Var.values());
                ArrayList arrayList5 = this.l;
                if (!arrayList5.isEmpty()) {
                    Object obj3 = arrayList5.get(0);
                    obj3.getClass();
                    View view3 = (View) j52Var.get((String) obj3);
                    uzdVar.s(view3, obj);
                    view2 = view3;
                }
                j52 j52Var2 = this.n;
                arrayList.addAll(j52Var2.values());
                ArrayList arrayList6 = this.k;
                if (!arrayList6.isEmpty()) {
                    Object obj4 = arrayList6.get(0);
                    obj4.getClass();
                    View view4 = (View) j52Var2.get((String) obj4);
                    if (view4 != null) {
                        n8o.a(viewGroup, new om8(uzdVar, view4, rect, (byte) 4));
                        z = true;
                    }
                }
                uzdVar.w(obj, view, arrayList2);
                Object obj5 = this.g;
                uzdVar.q(obj5, null, null, obj5, arrayList);
            }
            arrayList4 = arrayList4;
        }
        ArrayList arrayList7 = arrayList4;
        ArrayList arrayList8 = arrayList;
        ArrayList arrayList9 = new ArrayList();
        Iterator it2 = arrayList7.iterator();
        Object objO = null;
        Object objO2 = null;
        while (true) {
            arrayList8 = arrayList8;
            if (!it2.hasNext()) {
                break;
            }
            zq8 zq8Var = (zq8) it2.next();
            it2 = it2;
            f0 f0Var3 = zq8Var.a;
            z = z;
            Object objH = uzdVar.h(zq8Var.b);
            if (objH != null) {
                ArrayList arrayList10 = arrayList2;
                ArrayList arrayList11 = new ArrayList();
                Object obj6 = obj;
                Fragment fragment3 = f0Var3.c;
                Object obj7 = objO2;
                View view5 = fragment3.mView;
                view5.getClass();
                h(view5, arrayList11);
                if (obj6 != null && (f0Var3 == f0Var2 || f0Var3 == f0Var)) {
                    if (f0Var3 == f0Var2) {
                        arrayList11.removeAll(CollectionsKt.Q0(arrayList10));
                    } else {
                        arrayList11.removeAll(CollectionsKt.Q0(arrayList8));
                    }
                }
                if (arrayList11.isEmpty()) {
                    uzdVar.a(view, objH);
                    obj2 = objH;
                    arrayList3 = arrayList11;
                } else {
                    uzdVar.b(objH, arrayList11);
                    uzdVar.q(objH, objH, arrayList11, null, null);
                    obj2 = objH;
                    arrayList3 = arrayList11;
                    if (f0Var3.a == mww.GONE) {
                        f0Var3.i = false;
                        ArrayList arrayList12 = new ArrayList(arrayList3);
                        arrayList12.remove(fragment3.mView);
                        uzdVar.p(obj2, fragment3.mView, arrayList12);
                        n8o.a(viewGroup, new ig5(arrayList3, (byte) 10));
                    }
                }
                if (f0Var3.a == mww.VISIBLE) {
                    arrayList9.addAll(arrayList3);
                    if (z) {
                        uzdVar.t(obj2, rect);
                    }
                    if (y.P(2)) {
                        Log.v("FragmentManager", "Entering Transition: " + obj2);
                        Log.v("FragmentManager", ">>>>> EnteringViews <<<<<");
                        for (Object obj8 : arrayList3) {
                            obj8.getClass();
                            Log.v("FragmentManager", "View: " + ((View) obj8));
                        }
                    }
                } else {
                    uzdVar.s(view2, obj2);
                    if (y.P(2)) {
                        Log.v("FragmentManager", "Exiting Transition: " + obj2);
                        Log.v("FragmentManager", ">>>>> ExitingViews <<<<<");
                        for (Object obj9 : arrayList3) {
                            obj9.getClass();
                            Log.v("FragmentManager", "View: " + ((View) obj9));
                        }
                    }
                }
                if (zq8Var.c) {
                    objO = uzdVar.o(objO, obj2);
                    arrayList2 = arrayList10;
                    obj = obj6;
                    objO2 = obj7;
                } else {
                    objO2 = uzdVar.o(obj7, obj2);
                    arrayList2 = arrayList10;
                    obj = obj6;
                }
            }
        }
        Object objN = uzdVar.n(objO, objO2, obj);
        if (y.P(2)) {
            Log.v("FragmentManager", "Final merged transition: " + objN + " for container " + viewGroup);
        }
        return new Pair(arrayList9, objN);
    }

    public final boolean j() {
        ArrayList arrayList = this.c;
        if (arrayList.isEmpty()) {
            return true;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (!((zq8) it.next()).a.c.mTransitioning) {
                return false;
            }
        }
        return true;
    }

    public final void k(ArrayList arrayList, ViewGroup viewGroup, Function0 function0) {
        nzd.b(4, arrayList);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = this.i;
        int size = arrayList3.size();
        for (int i = 0; i < size; i++) {
            View view = (View) arrayList3.get(i);
            WeakHashMap weakHashMap = tj20.a;
            arrayList2.add(view.getTransitionName());
            view.setTransitionName(null);
        }
        boolean zP = y.P(2);
        ArrayList arrayList4 = this.h;
        if (zP) {
            Log.v("FragmentManager", ">>>>> Beginning transition <<<<<");
            Log.v("FragmentManager", ">>>>> SharedElementFirstOutViews <<<<<");
            for (Object obj : arrayList4) {
                obj.getClass();
                View view2 = (View) obj;
                StringBuilder sb = new StringBuilder("View: ");
                sb.append(view2);
                sb.append(" Name: ");
                WeakHashMap weakHashMap2 = tj20.a;
                sb.append(view2.getTransitionName());
                Log.v("FragmentManager", sb.toString());
            }
            Log.v("FragmentManager", ">>>>> SharedElementLastInViews <<<<<");
            for (Object obj2 : arrayList3) {
                obj2.getClass();
                View view3 = (View) obj2;
                StringBuilder sb2 = new StringBuilder("View: ");
                sb2.append(view3);
                sb2.append(" Name: ");
                WeakHashMap weakHashMap3 = tj20.a;
                sb2.append(view3.getTransitionName());
                Log.v("FragmentManager", sb2.toString());
            }
        }
        function0.invoke();
        int size2 = arrayList3.size();
        ArrayList arrayList5 = new ArrayList();
        for (int i2 = 0; i2 < size2; i2++) {
            View view4 = (View) arrayList4.get(i2);
            WeakHashMap weakHashMap4 = tj20.a;
            String transitionName = view4.getTransitionName();
            arrayList5.add(transitionName);
            if (transitionName != null) {
                view4.setTransitionName(null);
                String str = (String) this.j.get(transitionName);
                for (int i3 = 0; i3 < size2; i3++) {
                    if (str.equals(arrayList2.get(i3))) {
                        ((View) arrayList3.get(i3)).setTransitionName(transitionName);
                        break;
                    }
                }
            }
        }
        n8o.a(viewGroup, new tzd(size2, arrayList3, arrayList2, arrayList4, arrayList5));
        nzd.b(0, arrayList);
        this.f.x(this.g, arrayList4, arrayList3);
    }
}
