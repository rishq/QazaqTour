package androidx.fragment.app;

import android.util.Log;
import defpackage.c4o;
import defpackage.ig5;
import defpackage.iww;
import defpackage.mzd;
import defpackage.ox2;
import defpackage.oz4;
import defpackage.uwd;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class v extends c4o {
    public final /* synthetic */ y d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(y yVar) {
        super(false);
        this.d = yVar;
    }

    @Override // defpackage.c4o
    public final void a() {
        boolean zP = y.P(3);
        y yVar = this.d;
        if (zP) {
            Log.d("FragmentManager", "handleOnBackCancelled. PREDICTIVE_BACK = true fragment manager " + yVar);
        }
        if (y.P(3)) {
            Log.d("FragmentManager", "cancelBackStackTransition for transition " + yVar.h);
        }
        a aVar = yVar.h;
        if (aVar != null) {
            aVar.s = false;
            aVar.f();
            a aVar2 = yVar.h;
            ig5 ig5Var = new ig5((Object) yVar, (byte) 29);
            ArrayList arrayList = aVar2.q;
            if (arrayList == null) {
                arrayList = new ArrayList();
                aVar2.q = arrayList;
            }
            arrayList.add(ig5Var);
            yVar.h.g();
            yVar.i = true;
            yVar.z(true);
            yVar.I();
            yVar.i = false;
            yVar.h = null;
        }
    }

    @Override // defpackage.c4o
    public final void b() {
        boolean zP = y.P(3);
        y yVar = this.d;
        if (zP) {
            Log.d("FragmentManager", "handleOnBackPressed. PREDICTIVE_BACK = true fragment manager " + yVar);
        }
        v vVar = yVar.j;
        ArrayList<uwd> arrayList = yVar.o;
        yVar.i = true;
        yVar.z(true);
        yVar.i = false;
        if (yVar.h == null) {
            if (vVar.b) {
                if (y.P(3)) {
                    Log.d("FragmentManager", "Calling popBackStackImmediate via onBackPressed callback");
                }
                yVar.Y();
                return;
            } else {
                if (y.P(3)) {
                    Log.d("FragmentManager", "Calling onBackPressed via onBackPressed callback");
                }
                yVar.g.c();
                return;
            }
        }
        if (!arrayList.isEmpty()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(y.J(yVar.h));
            for (uwd uwdVar : arrayList) {
                Iterator it = linkedHashSet.iterator();
                while (it.hasNext()) {
                    uwdVar.a((Fragment) it.next(), true);
                }
            }
        }
        Iterator it2 = yVar.h.a.iterator();
        while (it2.hasNext()) {
            Fragment fragment = ((mzd) it2.next()).b;
            if (fragment != null) {
                fragment.mTransitioning = false;
            }
        }
        for (g gVar : yVar.f(new ArrayList(Collections.singletonList(yVar.h)), 0, 1)) {
            ArrayList arrayList2 = gVar.c;
            if (y.P(3)) {
                Log.d("FragmentManager", "SpecialEffectsController: Completing Back ");
            }
            gVar.m(arrayList2);
            gVar.c(arrayList2);
        }
        Iterator it3 = yVar.h.a.iterator();
        while (it3.hasNext()) {
            Fragment fragment2 = ((mzd) it3.next()).b;
            if (fragment2 != null && fragment2.mContainer == null) {
                yVar.g(fragment2).k();
            }
        }
        yVar.h = null;
        yVar.r0();
        if (y.P(3)) {
            Log.d("FragmentManager", "Op is being set to null");
            Log.d("FragmentManager", "OnBackPressedCallback enabled=" + vVar.b + " for  FragmentManager " + yVar);
        }
    }

    @Override // defpackage.c4o
    public final void c(ox2 ox2Var) {
        boolean zP = y.P(2);
        y yVar = this.d;
        if (zP) {
            Log.v("FragmentManager", "handleOnBackProgressed. PREDICTIVE_BACK = true fragment manager " + yVar);
        }
        if (yVar.h != null) {
            for (g gVar : yVar.f(new ArrayList(Collections.singletonList(yVar.h)), 0, 1)) {
                gVar.getClass();
                if (y.P(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Processing Progress " + ox2Var.a());
                }
                ArrayList arrayList = gVar.c;
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    oz4.w(arrayList2, ((f0) it.next()).k);
                }
                List listM0 = CollectionsKt.M0(CollectionsKt.Q0(arrayList2));
                int size = listM0.size();
                for (int i = 0; i < size; i++) {
                    ((iww) listM0.get(i)).e(ox2Var, gVar.a);
                }
            }
            Iterator it2 = yVar.o.iterator();
            while (it2.hasNext()) {
                ((uwd) it2.next()).getClass();
            }
        }
    }

    @Override // defpackage.c4o
    public final void d(ox2 ox2Var) {
        boolean zP = y.P(3);
        y yVar = this.d;
        if (zP) {
            Log.d("FragmentManager", "handleOnBackStarted. PREDICTIVE_BACK = true fragment manager " + yVar);
        }
        yVar.w();
        yVar.x(new w(yVar), false);
    }
}
