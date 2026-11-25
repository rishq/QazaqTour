package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.r;
import androidx.fragment.app.x;
import androidx.fragment.app.y;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lfxd;", "Lvwl;", "Lgxd;", "a", "navigation-fragment_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@twl("fragment")
public class fxd extends vwl {
    public final Context c;
    public final y d;
    public final int e;
    public final LinkedHashSet f;
    public final ArrayList g;
    public final cxd h;
    public final ojd i;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final class a extends bl20 {
        public WeakReference c;

        @Override // defpackage.bl20
        public final void A6() {
            WeakReference weakReference = this.c;
            if (weakReference == null) {
                Intrinsics.l("completeTransition");
                throw null;
            }
            Function0 function0 = (Function0) weakReference.get();
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    public fxd(Context context, y yVar, int i) {
        context.getClass();
        yVar.getClass();
        this.c = context;
        this.d = yVar;
        this.e = i;
        this.f = new LinkedHashSet();
        this.g = new ArrayList();
        this.h = new cxd(this, (byte) 0);
        this.i = new ojd(this, (byte) 3);
    }

    public static void k(fxd fxdVar, String str, int i) {
        boolean z = (i & 2) == 0;
        boolean z2 = (i & 4) != 0;
        ArrayList arrayList = fxdVar.g;
        if (z2) {
            oz4.A(arrayList, new zac(str, (byte) 5));
        }
        arrayList.add(new Pair(str, Boolean.valueOf(z)));
    }

    public static boolean n() {
        return Log.isLoggable("FragmentManager", 2) || Log.isLoggable("FragmentNavigator", 2);
    }

    @Override // defpackage.vwl
    public final enl a() {
        return new gxd(this);
    }

    @Override // defpackage.vwl
    public final void d(List list, nol nolVar) {
        list.getClass();
        y yVar = this.d;
        if (yVar.T()) {
            Log.i("FragmentNavigator", "Ignoring navigate() call: FragmentManager has already saved its state");
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            nml nmlVar = (nml) it.next();
            boolean zIsEmpty = ((List) b().e.b.getValue()).isEmpty();
            if (nolVar == null || zIsEmpty || !nolVar.b || !this.f.remove(nmlVar.g)) {
                androidx.fragment.app.a aVarM = m(nmlVar, nolVar);
                String str = nmlVar.g;
                if (!zIsEmpty) {
                    nml nmlVar2 = (nml) CollectionsKt.f0((List) b().e.b.getValue());
                    if (nmlVar2 != null) {
                        k(this, nmlVar2.g, 6);
                    }
                    k(this, str, 6);
                    aVarM.d(str);
                }
                aVarM.g();
                if (n()) {
                    Log.v("FragmentNavigator", "Calling pushWithTransition via navigate() on entry " + nmlVar);
                }
                b().h(nmlVar);
            } else {
                yVar.x(new x(yVar, nmlVar.g, (byte) 0), false);
                b().h(nmlVar);
            }
        }
    }

    @Override // defpackage.vwl
    public final void e(final sml smlVar) {
        this.a = smlVar;
        this.b = true;
        if (n()) {
            Log.v("FragmentNavigator", "onAttach");
        }
        txd txdVar = new txd() { // from class: exd
            @Override // defpackage.txd
            public final void a(y yVar, Fragment fragment) {
                Object objPrevious;
                yVar.getClass();
                sml smlVar2 = smlVar;
                List list = (List) smlVar2.e.b.getValue();
                ListIterator listIterator = list.listIterator(list.size());
                do {
                    if (!listIterator.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator.previous();
                } while (!((nml) objPrevious).g.equals(fragment.getTag()));
                nml nmlVar = (nml) objPrevious;
                boolean zN = fxd.n();
                fxd fxdVar = this;
                if (zN) {
                    Log.v("FragmentNavigator", "Attaching fragment " + fragment + " associated with entry " + nmlVar + " to FragmentManager " + fxdVar.d);
                }
                if (nmlVar != null) {
                    fragment.getViewLifecycleOwnerLiveData().e(fragment, new ixd(new gd8((Object) fxdVar, (Object) fragment, (Object) nmlVar, (byte) 15), (byte) 0));
                    fragment.getLifecycle().a(fxdVar.h);
                    fxdVar.l(fragment, nmlVar, smlVar2);
                }
            }
        };
        y yVar = this.d;
        yVar.q.add(txdVar);
        yVar.o.add(new hxd(smlVar, this));
    }

    @Override // defpackage.vwl
    public final void f(nml nmlVar) {
        String str = nmlVar.g;
        y yVar = this.d;
        if (yVar.T()) {
            Log.i("FragmentNavigator", "Ignoring onLaunchSingleTop() call: FragmentManager has already saved its state");
            return;
        }
        androidx.fragment.app.a aVarM = m(nmlVar, null);
        List list = (List) b().e.b.getValue();
        if (list.size() > 1) {
            nml nmlVar2 = (nml) CollectionsKt.W(list.size() - 2, list);
            if (nmlVar2 != null) {
                k(this, nmlVar2.g, 6);
            }
            k(this, str, 4);
            yVar.x(new wwd(yVar, str, -1, 1), false);
            k(this, str, 2);
            aVarM.d(str);
        }
        aVarM.g();
        b().c(nmlVar);
    }

    @Override // defpackage.vwl
    public final void g(Bundle bundle) {
        ArrayList<String> stringArrayList = bundle.getStringArrayList("androidx-nav-fragment:navigator:savedIds");
        if (stringArrayList != null) {
            LinkedHashSet linkedHashSet = this.f;
            linkedHashSet.clear();
            oz4.w(linkedHashSet, stringArrayList);
        }
    }

    @Override // defpackage.vwl
    public final Bundle h() {
        LinkedHashSet linkedHashSet = this.f;
        if (linkedHashSet.isEmpty()) {
            return null;
        }
        return ut3.X(new Pair("androidx-nav-fragment:navigator:savedIds", new ArrayList(linkedHashSet)));
    }

    @Override // defpackage.vwl
    public final void i(nml nmlVar, boolean z) {
        Iterator it;
        int i;
        y yVar = this.d;
        if (yVar.T()) {
            Log.i("FragmentNavigator", "Ignoring popBackStack() call: FragmentManager has already saved its state");
            return;
        }
        List list = (List) b().e.b.getValue();
        int iIndexOf = list.indexOf(nmlVar);
        List listSubList = list.subList(iIndexOf, list.size());
        nml nmlVar2 = (nml) CollectionsKt.U(list);
        nml nmlVar3 = (nml) CollectionsKt.W(iIndexOf - 1, list);
        if (nmlVar3 != null) {
            k(this, nmlVar3.g, 6);
        }
        List list2 = listSubList;
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list2.iterator();
        while (true) {
            int i2 = 0;
            if (!it2.hasNext()) {
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    k(this, ((nml) it3.next()).g, 4);
                }
                if (z) {
                    for (nml nmlVar4 : CollectionsKt.v0(list2)) {
                        if (Intrinsics.f(nmlVar4, nmlVar2)) {
                            Log.i("FragmentNavigator", "FragmentManager cannot save the state of the initial destination " + nmlVar4);
                        } else {
                            yVar.x(new x(yVar, nmlVar4.g, (byte) 1), false);
                            this.f.add(nmlVar4.g);
                        }
                    }
                } else {
                    yVar.x(new wwd(yVar, nmlVar.g, -1, 1), false);
                }
                if (n()) {
                    Log.v("FragmentNavigator", "Calling popWithTransition via popBackStack() on entry " + nmlVar + " with savedState " + z);
                }
                b().e(nmlVar, z);
                return;
            }
            Object next = it2.next();
            nml nmlVar5 = (nml) next;
            xo00 xo00VarO = zlv.o(new rz4(this.g, (byte) 0), new awc((byte) 28));
            String str = nmlVar5.g;
            Iterator it4 = xo00VarO.a.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    it = it2;
                    i = -1;
                    break;
                }
                it = it2;
                Object objInvoke = xo00VarO.b.invoke(it4.next());
                if (i2 < 0) {
                    iz4.p();
                    throw null;
                }
                if (str.equals(objInvoke)) {
                    i = i2;
                    break;
                } else {
                    i2++;
                    it2 = it;
                }
            }
            if (i >= 0 || !nmlVar5.g.equals(nmlVar2.g)) {
                arrayList.add(next);
            }
            it2 = it;
        }
    }

    public final void l(Fragment fragment, nml nmlVar, sml smlVar) {
        fragment.getClass();
        ll20 viewModelStore = fragment.getViewModelStore();
        viewModelStore.getClass();
        swf swfVar = new swf((byte) 1);
        awc awcVar = new awc((byte) 29);
        uos uosVar = tos.a;
        swfVar.w(uosVar.b(a.class), awcVar);
        kk kkVarX = swfVar.x();
        fw6 fw6Var = fw6.b;
        fw6Var.getClass();
        ((a) euw.m(new euw(viewModelStore, kkVarX, fw6Var), uosVar.b(a.class))).c = new WeakReference(new p2a(nmlVar, smlVar, this, fragment));
    }

    public final androidx.fragment.app.a m(nml nmlVar, nol nolVar) {
        enl enlVar = nmlVar.c;
        enlVar.getClass();
        Bundle bundleB = nmlVar.i.b();
        String str = ((gxd) enlVar).h;
        if (str == null) {
            k530.f("Fragment class was not set");
            return null;
        }
        char cCharAt = str.charAt(0);
        Context context = this.c;
        if (cCharAt == '.') {
            str = context.getPackageName() + str;
        }
        y yVar = this.d;
        r rVarM = yVar.M();
        context.getClassLoader();
        Fragment fragmentA = rVarM.a(str);
        fragmentA.getClass();
        fragmentA.setArguments(bundleB);
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(yVar);
        int i = nolVar != null ? nolVar.f : -1;
        int i2 = nolVar != null ? nolVar.g : -1;
        int i3 = nolVar != null ? nolVar.h : -1;
        int i4 = nolVar != null ? nolVar.i : -1;
        if (i != -1 || i2 != -1 || i3 != -1 || i4 != -1) {
            if (i == -1) {
                i = 0;
            }
            if (i2 == -1) {
                i2 = 0;
            }
            if (i3 == -1) {
                i3 = 0;
            }
            aVar.o(i, i2, i3, i4 != -1 ? i4 : 0);
        }
        aVar.n(this.e, fragmentA, nmlVar.g);
        aVar.q(fragmentA);
        aVar.p = true;
        return aVar;
    }
}
