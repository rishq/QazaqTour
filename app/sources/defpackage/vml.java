package defpackage;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vml {
    public final m4w A;
    public final dol a;
    public final rml b;
    public unl c;
    public Bundle d;
    public Bundle[] e;
    public final x42 f = new x42();
    public final e6x g;
    public final g1s h;
    public final e6x i;
    public final g1s j;
    public final LinkedHashMap k;
    public final LinkedHashMap l;
    public final LinkedHashMap m;
    public final LinkedHashMap n;
    public l8i o;
    public wml p;
    public final ArrayList q;
    public k7i r;
    public final cxd s;
    public final pjm t;
    public final LinkedHashMap u;
    public Function1 v;
    public m0c w;
    public final LinkedHashMap x;
    public int y;
    public final ArrayList z;

    public vml(dol dolVar, rml rmlVar) {
        this.a = dolVar;
        this.b = rmlVar;
        y9a y9aVar = y9a.b;
        e6x e6xVarO = al6.O(y9aVar);
        this.g = e6xVarO;
        this.h = oo3.s(e6xVarO);
        e6x e6xVarO2 = al6.O(y9aVar);
        this.i = e6xVarO2;
        this.j = oo3.s(e6xVarO2);
        this.k = new LinkedHashMap();
        this.l = new LinkedHashMap();
        this.m = new LinkedHashMap();
        this.n = new LinkedHashMap();
        this.q = new ArrayList();
        this.r = k7i.INITIALIZED;
        this.s = new cxd(this, (byte) 3);
        this.t = new pjm();
        this.u = new LinkedHashMap();
        this.x = new LinkedHashMap();
        this.z = new ArrayList();
        this.A = cn1.c(1, 0, im3.DROP_OLDEST, 2);
    }

    public static /* synthetic */ void I(vml vmlVar, nml nmlVar) {
        vmlVar.H(nmlVar, false, new x42());
    }

    public static enl f(int i, enl enlVar, enl enlVar2, boolean z) {
        if (enlVar.c.g == i && (enlVar2 == null || (enlVar.equals(enlVar2) && Intrinsics.f(enlVar.d, enlVar2.d)))) {
            return enlVar;
        }
        unl unlVar = enlVar instanceof unl ? (unl) enlVar : null;
        if (unlVar == null) {
            unlVar = enlVar.d;
            unlVar.getClass();
        }
        return unlVar.h.m(i, unlVar, enlVar2, z);
    }

    public final void A(String str, Function1 function1) {
        str.getClass();
        z(str, uhj.C(function1));
    }

    public final void B(sml smlVar, nml nmlVar, boolean z, xfi xfiVar) {
        nmlVar.getClass();
        vwl vwlVarB = this.t.b(nmlVar.c.b);
        this.x.put(nmlVar, Boolean.valueOf(z));
        if (!vwlVarB.equals(smlVar.g)) {
            Object obj = this.u.get(vwlVarB);
            obj.getClass();
            ((sml) obj).d(nmlVar, z);
            return;
        }
        m0c m0cVar = this.w;
        if (m0cVar != null) {
            m0cVar.invoke(nmlVar);
            xfiVar.invoke();
            return;
        }
        x42 x42Var = this.f;
        int iIndexOf = x42Var.indexOf(nmlVar);
        if (iIndexOf < 0) {
            Log.i("NavController", "Ignoring pop of " + nmlVar + " as it was not found on the current back stack");
            return;
        }
        int i = iIndexOf + 1;
        if (i != x42Var.d) {
            F(((nml) x42Var.get(i)).c.c.g, true, false);
        }
        I(this, nmlVar);
        xfiVar.invoke();
        Unit unit = Unit.a;
        this.b.invoke();
        c();
    }

    public final boolean C() {
        if (this.f.isEmpty()) {
            return false;
        }
        enl enlVarK = k();
        enlVarK.getClass();
        return D(enlVarK.c.g, true);
    }

    public final boolean D(int i, boolean z) {
        return F(i, z, false) && c();
    }

    public final boolean E(String str, boolean z, boolean z2) {
        return G(str, z, z2) && c();
    }

    public final boolean F(int i, boolean z, boolean z2) {
        enl enlVar;
        m050 m050Var;
        x42 x42Var = this.f;
        if (x42Var.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = CollectionsKt.v0(x42Var).iterator();
        do {
            if (!it.hasNext()) {
                enlVar = null;
                break;
            }
            enlVar = ((nml) it.next()).c;
            String str = enlVar.b;
            m050Var = enlVar.c;
            vwl vwlVarB = this.t.b(str);
            if (z || m050Var.g != i) {
                arrayList.add(vwlVarB);
            }
        } while (m050Var.g != i);
        if (enlVar != null) {
            return d(arrayList, enlVar, z, z2);
        }
        int i2 = enl.g;
        Log.i("NavController", "Ignoring popBackStack to destination " + j740.B(this.a.c, i) + " as it was not found on the current back stack");
        return false;
    }

    public final boolean G(String str, boolean z, boolean z2) {
        Object objPrevious;
        boolean z3;
        str.getClass();
        x42 x42Var = this.f;
        if (x42Var.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        ListIterator listIterator = x42Var.listIterator(x42Var.d());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
            nml nmlVar = (nml) objPrevious;
            enl enlVar = nmlVar.c;
            Bundle bundleB = nmlVar.i.b();
            enlVar.getClass();
            m050 m050Var = enlVar.c;
            m050Var.getClass();
            if (Intrinsics.f((String) m050Var.e, str)) {
                z3 = true;
            } else {
                cnl cnlVarJ = m050Var.j(str);
                if (((enl) m050Var.a).equals(cnlVarJ != null ? cnlVarJ.b : null)) {
                    Bundle bundle = cnlVarJ.c;
                    if (bundleB != null && bundle != null) {
                        Set<String> setKeySet = bundle.keySet();
                        setKeySet.getClass();
                        Iterator<T> it = setKeySet.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                String str2 = (String) it.next();
                                str2.getClass();
                                if (bundleB.containsKey(str2)) {
                                    mml mmlVar = (mml) cnlVarJ.b.f().get(str2);
                                    yol yolVar = mmlVar != null ? mmlVar.a : null;
                                    Object objA = yolVar != null ? yolVar.a(bundle, str2) : null;
                                    Object objA2 = yolVar != null ? yolVar.a(bundleB, str2) : null;
                                    if (yolVar == null || yolVar.i(objA, objA2)) {
                                    }
                                }
                            } else {
                                z3 = true;
                            }
                        }
                    }
                }
                z3 = false;
            }
            if (z || !z3) {
                arrayList.add(this.t.b(nmlVar.c.b));
            }
        } while (!z3);
        nml nmlVar2 = (nml) objPrevious;
        enl enlVar2 = nmlVar2 != null ? nmlVar2.c : null;
        if (enlVar2 != null) {
            return d(arrayList, enlVar2, z, z2);
        }
        Log.i("NavController", "Ignoring popBackStack to route " + str + " as it was not found on the current back stack");
        return false;
    }

    public final void H(nml nmlVar, boolean z, x42 x42Var) {
        wml wmlVar;
        Set set;
        nmlVar.getClass();
        x42 x42Var2 = this.f;
        nml nmlVar2 = (nml) x42Var2.last();
        if (!Intrinsics.f(nmlVar2, nmlVar)) {
            StringBuilder sb = new StringBuilder("Attempted to pop ");
            sb.append(nmlVar.c);
            enl enlVar = nmlVar2.c;
            sb.append(", which is not the top of the back stack (");
            sb.append(enlVar);
            sb.append(CoreConstants.RIGHT_PARENTHESIS_CHAR);
            throw new IllegalStateException(sb.toString().toString());
        }
        oz4.C(x42Var2);
        sml smlVar = (sml) this.u.get(this.t.b(nmlVar2.c.b));
        boolean z2 = true;
        if ((smlVar == null || (set = (Set) smlVar.f.b.getValue()) == null || !set.contains(nmlVar2)) && !this.l.containsKey(nmlVar2)) {
            z2 = false;
        }
        k7i k7iVar = ((p8i) nmlVar2.i.k).d;
        k7i k7iVar2 = k7i.CREATED;
        if (k7iVar.isAtLeast(k7iVar2)) {
            if (z) {
                nmlVar2.b(k7iVar2);
                x42Var.addFirst(new qml(nmlVar2));
            }
            if (z2) {
                nmlVar2.b(k7iVar2);
            } else {
                nmlVar2.b(k7i.DESTROYED);
                T(nmlVar2);
            }
        }
        if (z || z2 || (wmlVar = this.p) == null) {
            return;
        }
        ll20 ll20Var = (ll20) wmlVar.c.remove(nmlVar2.g);
        if (ll20Var != null) {
            ll20Var.a();
        }
    }

    public final ArrayList J() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.u.values().iterator();
        while (it.hasNext()) {
            Iterable iterable = (Iterable) ((sml) it.next()).f.b.getValue();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : iterable) {
                nml nmlVar = (nml) obj;
                if (!arrayList.contains(nmlVar) && !((k7i) nmlVar.i.l).isAtLeast(k7i.STARTED)) {
                    arrayList2.add(obj);
                }
            }
            oz4.w(arrayList, arrayList2);
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : this.f) {
            nml nmlVar2 = (nml) obj2;
            if (!arrayList.contains(nmlVar2) && ((k7i) nmlVar2.i.l).isAtLeast(k7i.STARTED)) {
                arrayList3.add(obj2);
            }
        }
        oz4.w(arrayList, arrayList3);
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : arrayList) {
            if (!(((nml) obj3).c instanceof unl)) {
                arrayList4.add(obj3);
            }
        }
        return arrayList4;
    }

    public final void K(nml nmlVar) {
        nmlVar.getClass();
        if (this.f.contains(nmlVar)) {
            nmlVar.b(k7i.STARTED);
        } else {
            k530.f("Cannot transition entry that is not in the back stack");
        }
    }

    public final void L(sml smlVar, nml nmlVar) {
        nmlVar.getClass();
        vwl vwlVarB = this.t.b(nmlVar.c.b);
        if (!vwlVarB.equals(smlVar.g)) {
            Object obj = this.u.get(vwlVarB);
            if (obj != null) {
                ((sml) obj).g(nmlVar);
                return;
            } else {
                k530.d(u.p(new StringBuilder("NavigatorBackStack for "), nmlVar.c.b, " should already be created"));
                return;
            }
        }
        Function1 function1 = this.v;
        if (function1 != null) {
            function1.invoke(nmlVar);
            smlVar.a(nmlVar);
        } else {
            Log.i("NavController", "Ignoring add of destination " + nmlVar.c + " outside of the call to navigate(). ");
        }
    }

    public final void M(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        this.d = bundle.containsKey("android-support-nav:controller:navigatorState") ? x9j.L(bundle, "android-support-nav:controller:navigatorState") : null;
        int i = 0;
        this.e = bundle.containsKey("android-support-nav:controller:backStack") ? (Bundle[]) x9j.K(bundle, "android-support-nav:controller:backStack", tos.a.b(Bundle.class)).toArray(new Bundle[0]) : null;
        LinkedHashMap linkedHashMap = this.n;
        linkedHashMap.clear();
        if (bundle.containsKey("android-support-nav:controller:backStackDestIds") && bundle.containsKey("android-support-nav:controller:backStackIds")) {
            int[] iArrH = x9j.H(bundle, "android-support-nav:controller:backStackDestIds");
            ArrayList arrayListP = x9j.P(bundle, "android-support-nav:controller:backStackIds");
            int length = iArrH.length;
            int i2 = 0;
            while (i < length) {
                int i3 = i2 + 1;
                this.m.put(Integer.valueOf(iArrH[i]), !Intrinsics.f(arrayListP.get(i2), "") ? (String) arrayListP.get(i2) : null);
                i++;
                i2 = i3;
            }
        }
        if (bundle.containsKey("android-support-nav:controller:backStackStates")) {
            for (String str : x9j.P(bundle, "android-support-nav:controller:backStackStates")) {
                if (bundle.containsKey("android-support-nav:controller:backStackStates:" + str)) {
                    ArrayList arrayListK = x9j.K(bundle, rr4.l("android-support-nav:controller:backStackStates:", str), tos.a.b(Bundle.class));
                    x42 x42Var = new x42(arrayListK.size());
                    Iterator it = arrayListK.iterator();
                    while (it.hasNext()) {
                        x42Var.addLast(new qml((Bundle) it.next()));
                    }
                    linkedHashMap.put(str, x42Var);
                }
            }
        }
    }

    public final boolean N(int i, Bundle bundle, nol nolVar) {
        enl enlVarL;
        nml nmlVar;
        enl enlVar;
        Bundle bundle2;
        Integer numValueOf = Integer.valueOf(i);
        LinkedHashMap linkedHashMap = this.m;
        if (!linkedHashMap.containsKey(numValueOf)) {
            return false;
        }
        String str = (String) linkedHashMap.get(Integer.valueOf(i));
        oz4.z(linkedHashMap.values(), new zac(str, (byte) 28));
        x42<qml> x42Var = (x42) p310.c(this.n).remove(str);
        gn3 gn3Var = this.a.c;
        ArrayList arrayList = new ArrayList();
        nml nmlVar2 = (nml) this.f.q();
        if (nmlVar2 == null || (enlVarL = nmlVar2.c) == null) {
            enlVarL = l();
        }
        if (x42Var != null) {
            for (qml qmlVar : x42Var) {
                uc50 uc50Var = qmlVar.a;
                uc50 uc50Var2 = qmlVar.a;
                enl enlVarF = f(uc50Var.c, enlVarL, null, true);
                if (enlVarF == null) {
                    int i2 = enl.g;
                    i1f.v("Restore State failed: destination ", j740.B(gn3Var, uc50Var2.c), " cannot be found from the current destination ", enlVarL);
                    return false;
                }
                k7i k7iVarM = m();
                wml wmlVar = this.p;
                gn3Var.getClass();
                k7iVarM.getClass();
                Bundle bundle3 = (Bundle) uc50Var2.e;
                if (bundle3 != null) {
                    Context context = gn3Var.b;
                    bundle3.setClassLoader(context != null ? context.getClassLoader() : null);
                    bundle2 = bundle3;
                } else {
                    bundle2 = null;
                }
                arrayList.add(new nml(gn3Var, enlVarF, bundle2, k7iVarM, wmlVar, (String) uc50Var2.d, (Bundle) uc50Var2.f));
                enlVarL = enlVarF;
            }
        }
        ArrayList<List> arrayList2 = new ArrayList();
        ArrayList<nml> arrayList3 = new ArrayList();
        for (Object obj : arrayList) {
            if (!(((nml) obj).c instanceof unl)) {
                arrayList3.add(obj);
            }
        }
        for (nml nmlVar3 : arrayList3) {
            List list = (List) CollectionsKt.f0(arrayList2);
            if (Intrinsics.f((list == null || (nmlVar = (nml) CollectionsKt.d0(list)) == null || (enlVar = nmlVar.c) == null) ? null : enlVar.b, nmlVar3.c.b)) {
                list.add(nmlVar3);
            } else {
                arrayList2.add(iz4.l(nmlVar3));
            }
        }
        zks zksVar = new zks();
        for (List list2 : arrayList2) {
            vwl vwlVarB = this.t.b(((nml) CollectionsKt.U(list2)).c.b);
            ArrayList arrayList4 = arrayList;
            this.v = new gk(zksVar, arrayList4, new cls(), this, bundle, (byte) 9);
            vwlVarB.d(list2, nolVar);
            this.v = null;
            arrayList = arrayList4;
        }
        return zksVar.b;
    }

    public final Bundle O() {
        Bundle bundleX;
        ArrayList arrayList = new ArrayList();
        aaa.b.getClass();
        Bundle bundleX2 = ut3.X((Pair[]) Arrays.copyOf(new Pair[0], 0));
        for (Map.Entry entry : sjk.m(this.t.a).entrySet()) {
            String str = (String) entry.getKey();
            Bundle bundleH = ((vwl) entry.getValue()).h();
            if (bundleH != null) {
                arrayList.add(str);
                waj.e0(bundleX2, str, bundleH);
            }
        }
        if (arrayList.isEmpty()) {
            bundleX = null;
        } else {
            aaa.b.getClass();
            bundleX = ut3.X((Pair[]) Arrays.copyOf(new Pair[0], 0));
            waj.g0(bundleX2, "android-support-nav:controller:navigatorState:names", arrayList);
            bundleX.putBundle("android-support-nav:controller:navigatorState", bundleX2);
        }
        x42<nml> x42Var = this.f;
        if (!x42Var.isEmpty()) {
            if (bundleX == null) {
                aaa.b.getClass();
                bundleX = ut3.X((Pair[]) Arrays.copyOf(new Pair[0], 0));
            }
            ArrayList arrayList2 = new ArrayList();
            for (nml nmlVar : x42Var) {
                nmlVar.getClass();
                uc50 uc50Var = new uc50(nmlVar, nmlVar.c.c.f());
                aaa.b.getClass();
                Bundle bundleX3 = ut3.X((Pair[]) Arrays.copyOf(new Pair[0], 0));
                bundleX3.putString("nav-entry-state:id", (String) uc50Var.d);
                bundleX3.putInt("nav-entry-state:destination-id", uc50Var.c);
                Bundle bundleX4 = (Bundle) uc50Var.e;
                if (bundleX4 == null) {
                    bundleX4 = ut3.X((Pair[]) Arrays.copyOf(new Pair[0], 0));
                }
                bundleX3.putBundle("nav-entry-state:args", bundleX4);
                bundleX3.putBundle("nav-entry-state:saved-state", (Bundle) uc50Var.f);
                arrayList2.add(bundleX3);
            }
            waj.d0(bundleX, "android-support-nav:controller:backStack", arrayList2);
        }
        LinkedHashMap linkedHashMap = this.m;
        if (!linkedHashMap.isEmpty()) {
            if (bundleX == null) {
                aaa.b.getClass();
                bundleX = ut3.X((Pair[]) Arrays.copyOf(new Pair[0], 0));
            }
            int[] iArr = new int[linkedHashMap.size()];
            ArrayList arrayList3 = new ArrayList();
            int i = 0;
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                int iIntValue = ((Number) entry2.getKey()).intValue();
                String str2 = (String) entry2.getValue();
                int i2 = i + 1;
                iArr[i] = iIntValue;
                if (str2 == null) {
                    str2 = "";
                }
                arrayList3.add(str2);
                i = i2;
            }
            bundleX.putIntArray("android-support-nav:controller:backStackDestIds", iArr);
            waj.g0(bundleX, "android-support-nav:controller:backStackIds", arrayList3);
        }
        LinkedHashMap linkedHashMap2 = this.n;
        if (!linkedHashMap2.isEmpty()) {
            if (bundleX == null) {
                aaa.b.getClass();
                bundleX = ut3.X((Pair[]) Arrays.copyOf(new Pair[0], 0));
            }
            ArrayList arrayList4 = new ArrayList();
            for (Map.Entry entry3 : linkedHashMap2.entrySet()) {
                String str3 = (String) entry3.getKey();
                x42 x42Var2 = (x42) entry3.getValue();
                arrayList4.add(str3);
                ArrayList arrayList5 = new ArrayList();
                Iterator it = x42Var2.iterator();
                while (it.hasNext()) {
                    uc50 uc50Var2 = ((qml) it.next()).a;
                    aaa.b.getClass();
                    Bundle bundleX5 = ut3.X((Pair[]) Arrays.copyOf(new Pair[0], 0));
                    bundleX5.putString("nav-entry-state:id", (String) uc50Var2.d);
                    bundleX5.putInt("nav-entry-state:destination-id", uc50Var2.c);
                    Bundle bundleX6 = (Bundle) uc50Var2.e;
                    if (bundleX6 == null) {
                        bundleX6 = ut3.X((Pair[]) Arrays.copyOf(new Pair[0], 0));
                    }
                    bundleX5.putBundle("nav-entry-state:args", bundleX6);
                    bundleX5.putBundle("nav-entry-state:saved-state", (Bundle) uc50Var2.f);
                    arrayList5.add(bundleX5);
                }
                waj.d0(bundleX, "android-support-nav:controller:backStackStates:" + str3, arrayList5);
            }
            waj.g0(bundleX, "android-support-nav:controller:backStackStates", arrayList4);
        }
        return bundleX;
    }

    public final void P(unl unlVar) {
        unlVar.getClass();
        Q(unlVar, null);
    }

    public final void Q(unl unlVar, Bundle bundle) {
        boolean z;
        gn3 gn3Var;
        Intent intent;
        int[] intArray;
        unl unlVarP;
        cnl cnlVarP;
        int[] iArr;
        String strB;
        enl enlVarJ;
        unl unlVar2;
        Bundle bundle2;
        enl enlVarJ2;
        unl unlVar3;
        unlVar.getClass();
        zez zezVar = unlVar.h;
        x42<nml> x42Var = this.f;
        if (!x42Var.isEmpty() && m() == k7i.DESTROYED) {
            k530.f("You cannot set a new graph on a NavController with entries on the back stack after the NavController has been destroyed. Please ensure that your NavHost has the same lifetime as your NavController.");
            return;
        }
        if (Intrinsics.f(this.c, unlVar)) {
            int iD = ((yvw) zezVar.f).d();
            for (int i = 0; i < iD; i++) {
                enl enlVar = (enl) ((yvw) zezVar.f).e(i);
                unl unlVar4 = this.c;
                unlVar4.getClass();
                int iB = ((yvw) unlVar4.h.f).b(i);
                unl unlVar5 = this.c;
                unlVar5.getClass();
                yvw yvwVar = (yvw) unlVar5.h.f;
                if (yvwVar.b) {
                    ut3.q0(yvwVar);
                }
                int iM = ln1.m(yvwVar.e, iB, yvwVar.c);
                if (iM >= 0) {
                    Object[] objArr = yvwVar.d;
                    Object obj = objArr[iM];
                    objArr[iM] = enlVar;
                }
            }
            for (nml nmlVar : x42Var) {
                int i2 = enl.g;
                List listR = zlv.r(j740.D(nmlVar.c));
                listR.getClass();
                ykk ykkVar = new ykk(listR);
                enl enlVarJ3 = this.c;
                enlVarJ3.getClass();
                Iterator it = ykkVar.iterator();
                while (true) {
                    ListIterator listIterator = ((eet) it).b;
                    if (listIterator.hasPrevious()) {
                        enl enlVar2 = (enl) listIterator.previous();
                        if (!Intrinsics.f(enlVar2, this.c) || !enlVarJ3.equals(unlVar)) {
                            if (enlVarJ3 instanceof unl) {
                                enlVarJ3 = ((unl) enlVarJ3).h.j(enlVar2.c.g);
                                enlVarJ3.getClass();
                            }
                        }
                    }
                }
                nmlVar.c = enlVarJ3;
            }
            return;
        }
        unl unlVar6 = this.c;
        LinkedHashMap linkedHashMap = this.u;
        boolean z2 = true;
        if (unlVar6 != null) {
            for (Integer num : new ArrayList(this.m.keySet())) {
                num.getClass();
                int iIntValue = num.intValue();
                Iterator it2 = linkedHashMap.values().iterator();
                while (it2.hasNext()) {
                    ((sml) it2.next()).d = true;
                }
                boolean zN = N(iIntValue, null, uhj.C(new t9l((byte) 8)));
                Iterator it3 = linkedHashMap.values().iterator();
                while (it3.hasNext()) {
                    ((sml) it3.next()).d = false;
                }
                if (zN) {
                    F(iIntValue, true, false);
                }
            }
            F(unlVar6.c.g, true, false);
        }
        this.c = unlVar;
        dol dolVar = this.a;
        vml vmlVar = dolVar.b;
        gn3 gn3Var2 = dolVar.c;
        Bundle bundle3 = this.d;
        pjm pjmVar = this.t;
        if (bundle3 != null && bundle3.containsKey("android-support-nav:controller:navigatorState:names")) {
            for (String str : x9j.P(bundle3, "android-support-nav:controller:navigatorState:names")) {
                vwl vwlVarB = pjmVar.b(str);
                if (bundle3.containsKey(str)) {
                    vwlVarB.g(x9j.L(bundle3, str));
                }
            }
        }
        Bundle[] bundleArr = this.e;
        if (bundleArr != null) {
            int length = bundleArr.length;
            int i3 = 0;
            while (i3 < length) {
                Bundle bundle4 = bundleArr[i3];
                bundle4.getClass();
                bundle4.setClassLoader(qml.class.getClassLoader());
                String strN = x9j.N(bundle4, "nav-entry-state:id");
                int iG = x9j.G(bundle4, "nav-entry-state:destination-id");
                boolean z3 = z2;
                Bundle bundleL = x9j.L(bundle4, "nav-entry-state:args");
                Bundle bundleL2 = x9j.L(bundle4, "nav-entry-state:saved-state");
                enl enlVarE = e(iG, null);
                if (enlVarE == null) {
                    int i4 = enl.g;
                    ea20.l(u.u("Restoring the Navigation back stack failed: destination ", j740.B(gn3Var2, iG), " cannot be found from the current destination "), k());
                    return;
                }
                k7i k7iVarM = m();
                wml wmlVar = this.p;
                gn3Var2.getClass();
                k7iVarM.getClass();
                Context context = gn3Var2.b;
                bundleL.setClassLoader(context != null ? context.getClassLoader() : null);
                gn3 gn3Var3 = gn3Var2;
                nml nmlVar2 = new nml(gn3Var3, enlVarE, bundleL, k7iVarM, wmlVar, strN, bundleL2);
                vwl vwlVarB2 = pjmVar.b(enlVarE.b);
                Object smlVar = linkedHashMap.get(vwlVarB2);
                if (smlVar == null) {
                    smlVar = new sml(dolVar, vwlVarB2);
                    linkedHashMap.put(vwlVarB2, smlVar);
                }
                x42Var.addLast(nmlVar2);
                ((sml) smlVar).a(nmlVar2);
                unl unlVar7 = nmlVar2.c.d;
                if (unlVar7 != null) {
                    u(nmlVar2, i(unlVar7.c.g));
                }
                i3++;
                gn3Var2 = gn3Var3;
                z2 = z3;
            }
            z = z2;
            gn3Var = gn3Var2;
            this.b.invoke();
            this.e = null;
        } else {
            z = true;
            gn3Var = gn3Var2;
        }
        Collection collectionValues = sjk.m(pjmVar.a).values();
        ArrayList<vwl> arrayList = new ArrayList();
        for (Object obj2 : collectionValues) {
            if (!((vwl) obj2).b) {
                arrayList.add(obj2);
            }
        }
        for (vwl vwlVar : arrayList) {
            Object smlVar2 = linkedHashMap.get(vwlVar);
            if (smlVar2 == null) {
                vwlVar.getClass();
                smlVar2 = new sml(dolVar, vwlVar);
                linkedHashMap.put(vwlVar, smlVar2);
            }
            vwlVar.e((sml) smlVar2);
        }
        if (this.c == null || !x42Var.isEmpty()) {
            c();
            return;
        }
        Activity activity = dolVar.d;
        if (!dolVar.e && activity != null && (intent = activity.getIntent()) != null) {
            Bundle extras = intent.getExtras();
            if (extras != null) {
                try {
                    intArray = extras.getIntArray("android-support-nav:controller:deepLinkIds");
                } catch (Exception e) {
                    Log.e("NavController", "handleDeepLink() could not extract deepLink from " + intent, e);
                    intArray = null;
                }
            } else {
                intArray = null;
            }
            ArrayList parcelableArrayList = extras != null ? extras.getParcelableArrayList("android-support-nav:controller:deepLinkArgs") : null;
            aaa.b.getClass();
            Bundle bundleX = ut3.X((Pair[]) Arrays.copyOf(new Pair[0], 0));
            Bundle bundle5 = extras != null ? extras.getBundle("android-support-nav:controller:deepLinkExtras") : null;
            if (bundle5 != null) {
                bundleX.putAll(bundle5);
            }
            if ((intArray == null || intArray.length == 0) && (cnlVarP = (unlVarP = vmlVar.p()).p(new c9j((Object) intent.getData(), (Object) intent.getAction(), (Object) intent.getType(), (byte) 4), unlVarP)) != null) {
                enl enlVar3 = cnlVarP.b;
                x42 x42Var2 = new x42();
                enl enlVar4 = enlVar3;
                while (true) {
                    m050 m050Var = enlVar4.c;
                    unl unlVar8 = enlVar4.d;
                    if (unlVar8 == null || unlVar8.h.c != m050Var.g) {
                        x42Var2.addFirst(enlVar4);
                    }
                    if (Intrinsics.f(unlVar8, null) || unlVar8 == null) {
                        break;
                    } else {
                        enlVar4 = unlVar8;
                    }
                }
                List listM0 = CollectionsKt.M0(x42Var2);
                ArrayList arrayList2 = new ArrayList(jz4.q(10, listM0));
                Iterator it4 = listM0.iterator();
                while (it4.hasNext()) {
                    arrayList2.add(Integer.valueOf(((enl) it4.next()).c.g));
                }
                int[] iArrL0 = CollectionsKt.L0(arrayList2);
                Bundle bundleC = enlVar3.c.c(cnlVarP.c);
                if (bundleC != null) {
                    bundleX.putAll(bundleC);
                }
                iArr = iArrL0;
                parcelableArrayList = null;
            } else {
                iArr = intArray;
            }
            if (iArr != null && iArr.length != 0) {
                unl unlVar9 = vmlVar.c;
                int length2 = iArr.length;
                unl unlVar10 = unlVar9;
                int i5 = 0;
                while (true) {
                    if (i5 >= length2) {
                        strB = null;
                        break;
                    }
                    int i6 = iArr[i5];
                    if (i5 == 0) {
                        unl unlVar11 = vmlVar.c;
                        unlVar11.getClass();
                        enlVarJ2 = unlVar11.c.g == i6 ? vmlVar.c : null;
                    } else {
                        unlVar10.getClass();
                        enlVarJ2 = unlVar10.h.j(i6);
                    }
                    if (enlVarJ2 == null) {
                        int i7 = enl.g;
                        strB = j740.B(vmlVar.a.c, i6);
                        break;
                    }
                    if (i5 != iArr.length - 1 && (enlVarJ2 instanceof unl)) {
                        while (true) {
                            unlVar3 = (unl) enlVarJ2;
                            unlVar3.getClass();
                            zez zezVar2 = unlVar3.h;
                            if (!(zezVar2.j(zezVar2.c) instanceof unl)) {
                                break;
                            } else {
                                enlVarJ2 = zezVar2.j(zezVar2.c);
                            }
                        }
                        unlVar10 = unlVar3;
                    }
                    i5++;
                }
                if (strB == null) {
                    bundleX.putParcelable("android-support-nav:controller:deepLinkIntent", intent);
                    int length3 = iArr.length;
                    Bundle[] bundleArr2 = new Bundle[length3];
                    for (int i8 = 0; i8 < length3; i8++) {
                        aaa.b.getClass();
                        Bundle bundleX2 = ut3.X((Pair[]) Arrays.copyOf(new Pair[0], 0));
                        bundleX2.putAll(bundleX);
                        if (parcelableArrayList != null && (bundle2 = (Bundle) parcelableArrayList.get(i8)) != null) {
                            bundleX2.putAll(bundle2);
                        }
                        bundleArr2[i8] = bundleX2;
                    }
                    int flags = intent.getFlags();
                    int i9 = 268435456 & flags;
                    if (i9 != 0 && (flags & 32768) == 0) {
                        intent.addFlags(32768);
                        ney neyVar = new ney(dolVar.a);
                        ComponentName component = intent.getComponent();
                        if (component == null) {
                            component = intent.resolveActivity(neyVar.c.getPackageManager());
                        }
                        if (component != null) {
                            neyVar.f(component);
                        }
                        neyVar.b.add(intent);
                        neyVar.l();
                        activity.finish();
                        activity.overridePendingTransition(0, 0);
                        return;
                    }
                    if (i9 != 0 ? z : false) {
                        if (!vmlVar.f.isEmpty()) {
                            unl unlVar12 = vmlVar.c;
                            unlVar12.getClass();
                            vmlVar.F(unlVar12.c.g, z, false);
                        }
                        int i10 = 0;
                        while (i10 < iArr.length) {
                            int i11 = iArr[i10];
                            int i12 = i10 + 1;
                            Bundle bundle6 = bundleArr2[i10];
                            enl enlVarE2 = vmlVar.e(i11, null);
                            if (enlVarE2 == null) {
                                int i13 = enl.g;
                                ea20.l(u.u("Deep Linking failed: destination ", j740.B(gn3Var, i11), " cannot be found from the current destination "), vmlVar.k());
                                return;
                            } else {
                                vmlVar.w(enlVarE2, bundle6, uhj.C(new v5k((Object) enlVarE2, (Object) dolVar, (byte) 23)));
                                i10 = i12;
                            }
                        }
                        dolVar.e = true;
                        return;
                    }
                    unl unlVar13 = vmlVar.c;
                    int length4 = iArr.length;
                    int i14 = 0;
                    while (i14 < length4) {
                        int i15 = iArr[i14];
                        Bundle bundle7 = bundleArr2[i14];
                        if (i14 == 0) {
                            enlVarJ = vmlVar.c;
                        } else {
                            unlVar13.getClass();
                            enlVarJ = unlVar13.h.j(i15);
                        }
                        if (enlVarJ == null) {
                            int i16 = enl.g;
                            wg3.o("Deep Linking failed: destination ", j740.B(gn3Var, i15), " cannot be found in graph ", unlVar13);
                            return;
                        }
                        if (i14 == iArr.length - 1) {
                            unl unlVar14 = vmlVar.c;
                            unlVar14.getClass();
                            i14 = i14;
                            iArr = iArr;
                            length4 = length4;
                            vmlVar = vmlVar;
                            dolVar = dolVar;
                            bundleArr2 = bundleArr2;
                            vmlVar.w(enlVarJ, bundle7, new nol(false, false, unlVar14.c.g, true, false, 0, 0, -1, -1));
                        } else if (enlVarJ instanceof unl) {
                            while (true) {
                                unlVar2 = (unl) enlVarJ;
                                unlVar2.getClass();
                                zez zezVar3 = unlVar2.h;
                                if (!(zezVar3.j(zezVar3.c) instanceof unl)) {
                                    break;
                                } else {
                                    enlVarJ = zezVar3.j(zezVar3.c);
                                }
                            }
                            unlVar13 = unlVar2;
                        }
                        i14++;
                        iArr = iArr;
                        vmlVar = vmlVar;
                        bundleArr2 = bundleArr2;
                        dolVar = dolVar;
                        length4 = length4;
                    }
                    dolVar.e = true;
                    return;
                }
                Log.i("NavController", "Could not find destination " + strB + " in the navigation graph, ignoring the deep link from " + intent);
            }
        }
        unl unlVar15 = this.c;
        unlVar15.getClass();
        w(unlVar15, bundle, null);
    }

    public final void R(l8i l8iVar) {
        m7i lifecycle;
        l8iVar.getClass();
        if (l8iVar.equals(this.o)) {
            return;
        }
        l8i l8iVar2 = this.o;
        cxd cxdVar = this.s;
        if (l8iVar2 != null && (lifecycle = l8iVar2.getLifecycle()) != null) {
            lifecycle.c(cxdVar);
        }
        this.o = l8iVar;
        l8iVar.getLifecycle().a(cxdVar);
    }

    public final void S(ll20 ll20Var) {
        ll20Var.getClass();
        wml wmlVar = this.p;
        kk kkVar = xml.a;
        fw6 fw6Var = fw6.b;
        s0f s0fVarC = dbu.c(ll20Var, kkVar, fw6Var);
        uos uosVar = tos.a;
        if (Intrinsics.f(wmlVar, (wml) euw.m((euw) s0fVarC.c, uosVar.b(wml.class)))) {
            return;
        }
        if (!this.f.isEmpty()) {
            k530.f("ViewModelStore should be set before setGraph call");
            return;
        }
        s0f s0fVarC2 = dbu.c(ll20Var, kkVar, fw6Var);
        this.p = (wml) euw.m((euw) s0fVarC2.c, uosVar.b(wml.class));
    }

    public final void T(nml nmlVar) {
        nmlVar.getClass();
        nml nmlVar2 = (nml) this.k.remove(nmlVar);
        if (nmlVar2 == null) {
            return;
        }
        LinkedHashMap linkedHashMap = this.l;
        z82 z82Var = (z82) linkedHashMap.get(nmlVar2);
        Integer numValueOf = z82Var != null ? Integer.valueOf(z82Var.a.decrementAndGet()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            sml smlVar = (sml) this.u.get(this.t.b(nmlVar2.c.b));
            if (smlVar != null) {
                smlVar.b(nmlVar2);
            }
            linkedHashMap.remove(nmlVar2);
        }
    }

    public final void U() {
        z82 z82Var;
        Set set;
        ArrayList<nml> arrayListO0 = CollectionsKt.O0(this.f);
        if (arrayListO0.isEmpty()) {
            return;
        }
        ArrayList arrayListL = iz4.l(((nml) CollectionsKt.d0(arrayListO0)).c);
        ArrayList arrayList = new ArrayList();
        if (CollectionsKt.d0(arrayListL) instanceof vcd) {
            Iterator it = CollectionsKt.v0(arrayListO0).iterator();
            while (it.hasNext()) {
                enl enlVar = ((nml) it.next()).c;
                arrayList.add(enlVar);
                if (!(enlVar instanceof vcd) && !(enlVar instanceof unl)) {
                    break;
                }
            }
        }
        HashMap map = new HashMap();
        for (nml nmlVar : CollectionsKt.v0(arrayListO0)) {
            k7i k7iVar = (k7i) nmlVar.i.l;
            enl enlVar2 = nmlVar.c;
            enl enlVar3 = (enl) CollectionsKt.firstOrNull(arrayListL);
            if (enlVar3 != null && enlVar3.c.g == enlVar2.c.g) {
                k7i k7iVar2 = k7i.RESUMED;
                if (k7iVar != k7iVar2) {
                    sml smlVar = (sml) this.u.get(this.t.b(nmlVar.c.b));
                    if (Intrinsics.f((smlVar == null || (set = (Set) smlVar.f.b.getValue()) == null) ? null : Boolean.valueOf(set.contains(nmlVar)), Boolean.TRUE) || ((z82Var = (z82) this.l.get(nmlVar)) != null && z82Var.a.get() == 0)) {
                        map.put(nmlVar, k7i.STARTED);
                    } else {
                        map.put(nmlVar, k7iVar2);
                    }
                }
                enl enlVar4 = (enl) CollectionsKt.firstOrNull(arrayList);
                if (enlVar4 != null && enlVar4.c.g == enlVar2.c.g) {
                    oz4.B(arrayList);
                }
                oz4.B(arrayListL);
                unl unlVar = enlVar2.d;
                if (unlVar != null) {
                    arrayListL.add(unlVar);
                }
            } else if (arrayList.isEmpty() || enlVar2.c.g != ((enl) CollectionsKt.U(arrayList)).c.g) {
                nmlVar.b(k7i.CREATED);
            } else {
                enl enlVar5 = (enl) oz4.B(arrayList);
                if (k7iVar == k7i.RESUMED) {
                    nmlVar.b(k7i.STARTED);
                } else {
                    k7i k7iVar3 = k7i.STARTED;
                    if (k7iVar != k7iVar3) {
                        map.put(nmlVar, k7iVar3);
                    }
                }
                unl unlVar2 = enlVar5.d;
                if (unlVar2 != null && !arrayList.contains(unlVar2)) {
                    arrayList.add(unlVar2);
                }
            }
        }
        for (nml nmlVar2 : arrayListO0) {
            k7i k7iVar4 = (k7i) map.get(nmlVar2);
            if (k7iVar4 != null) {
                nmlVar2.getClass();
                ivf ivfVar = nmlVar2.i;
                ivfVar.getClass();
                ivfVar.l = k7iVar4;
                ivfVar.n();
            } else {
                nmlVar2.i.n();
            }
        }
    }

    public final void a(enl enlVar, Bundle bundle, nml nmlVar, List list) {
        Object objPrevious;
        Object objPrevious2;
        gn3 gn3Var = this.a.c;
        enl enlVar2 = nmlVar.c;
        boolean z = enlVar2 instanceof vcd;
        x42 x42Var = this.f;
        if (!z) {
            while (!x42Var.isEmpty() && (((nml) x42Var.last()).c instanceof vcd) && F(((nml) x42Var.last()).c.c.g, true, false)) {
            }
        }
        x42<nml> x42Var2 = new x42();
        Object obj = null;
        if (enlVar instanceof unl) {
            enl enlVar3 = enlVar2;
            do {
                enlVar3.getClass();
                enlVar3 = enlVar3.d;
                if (enlVar3 != null) {
                    ListIterator listIterator = list.listIterator(list.size());
                    do {
                        if (!listIterator.hasPrevious()) {
                            objPrevious2 = null;
                            break;
                        }
                        objPrevious2 = listIterator.previous();
                    } while (!Intrinsics.f(((nml) objPrevious2).c, enlVar3));
                    nml nmlVarB = (nml) objPrevious2;
                    if (nmlVarB == null) {
                        nmlVarB = c66.b(gn3Var, enlVar3, bundle, m(), this.p);
                    }
                    x42Var2.addFirst(nmlVarB);
                    if (!x42Var.isEmpty() && ((nml) x42Var.last()).c == enlVar3) {
                        I(this, (nml) x42Var.last());
                    }
                }
                if (enlVar3 == null) {
                    break;
                }
            } while (enlVar3 != enlVar);
        }
        enl enlVar4 = x42Var2.isEmpty() ? enlVar2 : ((nml) x42Var2.first()).c;
        while (enlVar4 != null && e(enlVar4.c.g, enlVar4) != enlVar4) {
            enlVar4 = enlVar4.d;
            if (enlVar4 != null) {
                Bundle bundle2 = (bundle == null || !bundle.isEmpty()) ? bundle : null;
                ListIterator listIterator2 = list.listIterator(list.size());
                do {
                    if (!listIterator2.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator2.previous();
                } while (!Intrinsics.f(((nml) objPrevious).c, enlVar4));
                nml nmlVarB2 = (nml) objPrevious;
                if (nmlVarB2 == null) {
                    nmlVarB2 = c66.b(gn3Var, enlVar4, enlVar4.c.c(bundle2), m(), this.p);
                }
                x42Var2.addFirst(nmlVarB2);
            }
        }
        if (!x42Var2.isEmpty()) {
            enlVar2 = ((nml) x42Var2.first()).c;
        }
        while (!x42Var.isEmpty() && (((nml) x42Var.last()).c instanceof unl)) {
            enl enlVar5 = ((nml) x42Var.last()).c;
            enlVar5.getClass();
            if (ut3.h0((yvw) ((unl) enlVar5).h.f, enlVar2.c.g) != null) {
                break;
            } else {
                I(this, (nml) x42Var.last());
            }
        }
        nml nmlVar2 = (nml) x42Var.n();
        if (nmlVar2 == null) {
            nmlVar2 = (nml) x42Var2.n();
        }
        if (!Intrinsics.f(nmlVar2 != null ? nmlVar2.c : null, this.c)) {
            ListIterator listIterator3 = list.listIterator(list.size());
            while (listIterator3.hasPrevious()) {
                Object objPrevious3 = listIterator3.previous();
                enl enlVar6 = ((nml) objPrevious3).c;
                unl unlVar = this.c;
                unlVar.getClass();
                if (Intrinsics.f(enlVar6, unlVar)) {
                    obj = objPrevious3;
                    break;
                }
            }
            nml nmlVarB3 = (nml) obj;
            if (nmlVarB3 == null) {
                unl unlVar2 = this.c;
                unlVar2.getClass();
                unl unlVar3 = this.c;
                unlVar3.getClass();
                nmlVarB3 = c66.b(gn3Var, unlVar2, unlVar3.c.c(bundle), m(), this.p);
            }
            x42Var2.addFirst(nmlVarB3);
        }
        for (nml nmlVar3 : x42Var2) {
            Object obj2 = this.u.get(this.t.b(nmlVar3.c.b));
            if (obj2 == null) {
                k530.d(u.p(new StringBuilder("NavigatorBackStack for "), enlVar.b, " should already be created"));
                return;
            }
            ((sml) obj2).a(nmlVar3);
        }
        x42Var.addAll(x42Var2);
        x42Var.addLast(nmlVar);
        for (nml nmlVar4 : CollectionsKt.t0(x42Var2, nmlVar)) {
            unl unlVar4 = nmlVar4.c.d;
            if (unlVar4 != null) {
                u(nmlVar4, i(unlVar4.c.g));
            }
        }
    }

    public final nml b(enl enlVar, Bundle bundle) {
        return c66.b(this.a.c, enlVar, bundle, m(), this.p);
    }

    public final boolean c() {
        x42 x42Var;
        while (true) {
            x42Var = this.f;
            if (x42Var.isEmpty() || !(((nml) x42Var.last()).c instanceof unl)) {
                break;
            }
            I(this, (nml) x42Var.last());
        }
        nml nmlVar = (nml) x42Var.q();
        ArrayList arrayList = this.z;
        if (nmlVar != null) {
            arrayList.add(nmlVar);
        }
        this.y++;
        U();
        int i = this.y - 1;
        this.y = i;
        if (i == 0) {
            ArrayList<nml> arrayListO0 = CollectionsKt.O0(arrayList);
            arrayList.clear();
            for (nml nmlVar2 : arrayListO0) {
                Iterator it = CollectionsKt.M0(this.q).iterator();
                if (it.hasNext()) {
                    if (it.next() != null) {
                        rbc.f();
                        return false;
                    }
                    enl enlVar = nmlVar2.c;
                    nmlVar2.i.b();
                    throw null;
                }
                this.A.a(nmlVar2);
            }
            ArrayList arrayList2 = new ArrayList(x42Var);
            e6x e6xVar = this.g;
            e6xVar.getClass();
            e6xVar.m(null, arrayList2);
            ArrayList arrayListJ = J();
            e6x e6xVar2 = this.i;
            e6xVar2.getClass();
            e6xVar2.m(null, arrayListJ);
        }
        return nmlVar != null;
    }

    public final boolean d(ArrayList arrayList, enl enlVar, boolean z, boolean z2) {
        final vml vmlVar;
        boolean z3;
        zks zksVar = new zks();
        x42 x42Var = new x42();
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                vmlVar = this;
                z3 = z2;
                break;
            }
            vwl vwlVar = (vwl) it.next();
            zks zksVar2 = new zks();
            nml nmlVar = (nml) this.f.last();
            vmlVar = this;
            z3 = z2;
            m0c m0cVar = new m0c(zksVar2, zksVar, vmlVar, z3, x42Var, (byte) 2);
            vwlVar.getClass();
            nmlVar.getClass();
            vmlVar.w = m0cVar;
            vwlVar.i(nmlVar, z3);
            vmlVar.w = null;
            if (!zksVar2.b) {
                break;
            }
            this = vmlVar;
            z2 = z3;
        }
        if (z3) {
            LinkedHashMap linkedHashMap = vmlVar.m;
            if (!z) {
                final byte b = 0;
                pay payVar = new pay(zlv.q(vlv.e(enlVar, new t9l((byte) 9)), new Function1(vmlVar) { // from class: uml
                    public final /* synthetic */ vml c;

                    {
                        this.c = vmlVar;
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        boolean zContainsKey;
                        byte b2 = b;
                        vml vmlVar2 = this.c;
                        enl enlVar2 = (enl) obj;
                        switch (b2) {
                            case 0:
                                enlVar2.getClass();
                                zContainsKey = vmlVar2.m.containsKey(Integer.valueOf(enlVar2.c.g));
                                break;
                            default:
                                enlVar2.getClass();
                                zContainsKey = vmlVar2.m.containsKey(Integer.valueOf(enlVar2.c.g));
                                break;
                        }
                        return Boolean.valueOf(!zContainsKey);
                    }
                }));
                while (payVar.hasNext()) {
                    Integer numValueOf = Integer.valueOf(((enl) payVar.next()).c.g);
                    qml qmlVar = (qml) x42Var.n();
                    linkedHashMap.put(numValueOf, qmlVar != null ? (String) qmlVar.a.d : null);
                }
            }
            if (!x42Var.isEmpty()) {
                uc50 uc50Var = ((qml) x42Var.first()).a;
                String str = (String) uc50Var.d;
                final byte b2 = 1;
                pay payVar2 = new pay(zlv.q(vlv.e(vmlVar.e(uc50Var.c, null), new t9l((byte) 10)), new Function1(vmlVar) { // from class: uml
                    public final /* synthetic */ vml c;

                    {
                        this.c = vmlVar;
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        boolean zContainsKey;
                        byte b3 = b2;
                        vml vmlVar2 = this.c;
                        enl enlVar2 = (enl) obj;
                        switch (b3) {
                            case 0:
                                enlVar2.getClass();
                                zContainsKey = vmlVar2.m.containsKey(Integer.valueOf(enlVar2.c.g));
                                break;
                            default:
                                enlVar2.getClass();
                                zContainsKey = vmlVar2.m.containsKey(Integer.valueOf(enlVar2.c.g));
                                break;
                        }
                        return Boolean.valueOf(!zContainsKey);
                    }
                }));
                while (payVar2.hasNext()) {
                    linkedHashMap.put(Integer.valueOf(((enl) payVar2.next()).c.g), str);
                }
                if (linkedHashMap.values().contains(str)) {
                    vmlVar.n.put(str, x42Var);
                }
            }
        }
        vmlVar.b.invoke();
        return zksVar.b;
    }

    public final enl e(int i, enl enlVar) {
        enl enlVar2;
        unl unlVar = this.c;
        if (unlVar == null) {
            return null;
        }
        if (unlVar.c.g == i) {
            if (enlVar == null) {
                return unlVar;
            }
            if (Intrinsics.f(unlVar, enlVar) && enlVar.d == null) {
                return this.c;
            }
        }
        nml nmlVar = (nml) this.f.q();
        if (nmlVar == null || (enlVar2 = nmlVar.c) == null) {
            enlVar2 = this.c;
            enlVar2.getClass();
        }
        return f(i, enlVar2, enlVar, false);
    }

    public final String g(Object obj) {
        obj.getClass();
        Class<?> cls = obj.getClass();
        uos uosVar = tos.a;
        enl enlVarF = f(zfj.J(jq6.g0(uosVar.b(cls))), l(), null, true);
        if (enlVarF == null) {
            bwm.p("Destination with route ", uosVar.b(obj.getClass()).A(), " cannot be found in navigation graph ", this.c);
            return null;
        }
        Map mapF = enlVarF.f();
        LinkedHashMap linkedHashMap = new LinkedHashMap(rjk.a(mapF.size()));
        for (Map.Entry entry : mapF.entrySet()) {
            linkedHashMap.put(entry.getKey(), ((mml) entry.getValue()).a);
        }
        return zfj.M(obj, linkedHashMap);
    }

    public final x42 h() {
        return this.f;
    }

    public final nml i(int i) {
        Object objPrevious;
        x42 x42Var = this.f;
        ListIterator<E> listIterator = x42Var.listIterator(x42Var.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (((nml) objPrevious).c.c.f() != i);
        nml nmlVar = (nml) objPrevious;
        if (nmlVar != null) {
            return nmlVar;
        }
        StringBuilder sbO = fbu.o(i, "No destination with ID ", " is on the NavController's back stack. The current destination is ");
        sbO.append(k());
        throw new IllegalArgumentException(sbO.toString().toString());
    }

    public final nml j() {
        return (nml) this.f.q();
    }

    public final enl k() {
        nml nmlVarJ = j();
        if (nmlVarJ != null) {
            return nmlVarJ.c;
        }
        return null;
    }

    public final unl l() {
        unl unlVar = this.c;
        if (unlVar != null) {
            unlVar.getClass();
            return unlVar;
        }
        k530.f("You must call setGraph() before calling getGraph()");
        return null;
    }

    public final k7i m() {
        return this.o == null ? k7i.CREATED : this.r;
    }

    public final pjm n() {
        return this.t;
    }

    public final nml o() {
        Object next;
        Iterator it = CollectionsKt.v0(this.f).iterator();
        if (it.hasNext()) {
            it.next();
        }
        Iterator it2 = vlv.b(it).iterator();
        while (it2.hasNext()) {
            next = it2.next();
            if (!(((nml) next).c instanceof unl)) {
                return (nml) next;
            }
        }
        next = null;
        return (nml) next;
    }

    public final unl p() {
        enl enlVar;
        nml nmlVar = (nml) this.f.q();
        if (nmlVar == null || (enlVar = nmlVar.c) == null) {
            enlVar = this.c;
            enlVar.getClass();
        }
        unl unlVar = enlVar instanceof unl ? (unl) enlVar : null;
        if (unlVar != null) {
            return unlVar;
        }
        unl unlVar2 = enlVar.d;
        unlVar2.getClass();
        return unlVar2;
    }

    public final g1s q() {
        return this.j;
    }

    public final m4w r() {
        return this.A;
    }

    public final unl s() {
        return this.c;
    }

    public final pjm t() {
        return this.t;
    }

    public final void u(nml nmlVar, nml nmlVar2) {
        this.k.put(nmlVar, nmlVar2);
        LinkedHashMap linkedHashMap = this.l;
        if (linkedHashMap.get(nmlVar2) == null) {
            linkedHashMap.put(nmlVar2, new z82());
        }
        Object obj = linkedHashMap.get(nmlVar2);
        obj.getClass();
        ((z82) obj).a.incrementAndGet();
    }

    public final void v(sml smlVar, nml nmlVar, sb1 sb1Var) {
        wml wmlVar;
        ll20 ll20Var;
        nmlVar.getClass();
        LinkedHashMap linkedHashMap = this.x;
        boolean zF = Intrinsics.f(linkedHashMap.get(nmlVar), Boolean.TRUE);
        sb1Var.invoke();
        linkedHashMap.remove(nmlVar);
        x42 x42Var = this.f;
        boolean zContains = x42Var.contains(nmlVar);
        e6x e6xVar = this.i;
        if (zContains) {
            if (smlVar.d) {
                return;
            }
            U();
            ArrayList arrayList = new ArrayList(x42Var);
            e6x e6xVar2 = this.g;
            e6xVar2.getClass();
            e6xVar2.m(null, arrayList);
            ArrayList arrayListJ = J();
            e6xVar.getClass();
            e6xVar.m(null, arrayListJ);
            return;
        }
        T(nmlVar);
        ivf ivfVar = nmlVar.i;
        String str = nmlVar.g;
        if (((p8i) ivfVar.k).d.isAtLeast(k7i.CREATED)) {
            nmlVar.b(k7i.DESTROYED);
        }
        if (!x42Var.isEmpty()) {
            Iterator it = x42Var.iterator();
            while (it.hasNext()) {
                if (((nml) it.next()).g.equals(str)) {
                }
            }
            if (!zF) {
                ll20Var.a();
            }
        } else if (!zF && (wmlVar = this.p) != null && (ll20Var = (ll20) wmlVar.c.remove(str)) != null) {
            ll20Var.a();
        }
        U();
        ArrayList arrayListJ2 = J();
        e6xVar.getClass();
        e6xVar.m(null, arrayListJ2);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0063  */
    /* JADX WARN: Code duplicated, block: B:28:0x008a  */
    /* JADX WARN: Code duplicated, block: B:59:0x0138  */
    /* JADX WARN: Code duplicated, block: B:62:0x0145 A[LOOP:4: B:60:0x013d->B:62:0x0145, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:66:0x019a  */
    /* JADX WARN: Code duplicated, block: B:68:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:73:0x01bf A[LOOP:6: B:71:0x01b9->B:73:0x01bf, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:74:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:76:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:98:0x01b1 A[SYNTHETIC] */
    public final void w(enl enlVar, Bundle bundle, nol nolVar) {
        boolean z;
        boolean zF;
        pjm pjmVar;
        boolean z2;
        int iNextIndex;
        enl enlVar2;
        x42<nml> x42Var;
        unl unlVar;
        Bundle bundle2 = bundle;
        enlVar.getClass();
        LinkedHashMap linkedHashMap = this.u;
        Iterator it = linkedHashMap.values().iterator();
        while (true) {
            z = true;
            if (!it.hasNext()) {
                break;
            } else {
                ((sml) it.next()).d = true;
            }
        }
        zks zksVar = new zks();
        if (nolVar != null) {
            boolean z3 = nolVar.e;
            boolean z4 = nolVar.d;
            String str = nolVar.j;
            if (str != null) {
                zF = G(str, z4, z3);
            } else {
                ceh cehVar = nolVar.k;
                if (cehVar != null) {
                    zF = F(zfj.J(jq6.g0(cehVar)), z4, z3);
                } else {
                    Object obj = nolVar.l;
                    if (obj != null) {
                        zF = G(g(obj), z4, z3);
                    } else {
                        int i = nolVar.c;
                        if (i != -1) {
                            zF = F(i, z4, z3);
                        } else {
                            zF = false;
                        }
                    }
                }
            }
        } else {
            zF = false;
        }
        m050 m050Var = enlVar.c;
        Bundle bundleC = m050Var.c(bundle2);
        if (nolVar == null || !nolVar.b) {
            pjmVar = this.t;
            if (nolVar == null && nolVar.a) {
                nml nmlVarJ = j();
                x42 x42Var2 = this.f;
                ListIterator listIterator = x42Var2.listIterator(x42Var2.d());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        z2 = z;
                        iNextIndex = -1;
                        break;
                    } else {
                        z2 = z;
                        if (((nml) listIterator.previous()).c == enlVar) {
                            iNextIndex = listIterator.nextIndex();
                            break;
                        }
                        z = z2;
                    }
                }
                if (iNextIndex == -1) {
                    z2 = false;
                } else if (enlVar instanceof unl) {
                    int i2 = unl.i;
                    List listR = zlv.r(zlv.o(vlv.e((unl) enlVar, new t9l((byte) 17)), new t9l((byte) 11)));
                    if (x42Var2.d - iNextIndex == listR.size()) {
                        List listSubList = x42Var2.subList(iNextIndex, x42Var2.d);
                        ArrayList arrayList = new ArrayList(jz4.q(10, listSubList));
                        Iterator it2 = listSubList.iterator();
                        while (it2.hasNext()) {
                            arrayList.add(Integer.valueOf(((nml) it2.next()).c.c.g));
                        }
                        if (arrayList.equals(listR)) {
                            x42Var = new x42();
                            while (x42Var2.size() - 1 >= iNextIndex) {
                                nml nmlVar = (nml) oz4.C(x42Var2);
                                T(nmlVar);
                                nml nmlVar2 = new nml(nmlVar.b, nmlVar.c, nmlVar.c.c.c(bundle2), nmlVar.e, nmlVar.f, nmlVar.g, nmlVar.h);
                                k7i k7iVar = nmlVar.e;
                                ivf ivfVar = nmlVar2.i;
                                ivfVar.getClass();
                                k7iVar.getClass();
                                ivfVar.g = k7iVar;
                                ivfVar.l((k7i) nmlVar.i.l);
                                x42Var.addFirst(nmlVar2);
                                bundle2 = bundle;
                            }
                            for (nml nmlVar3 : x42Var) {
                                unlVar = nmlVar3.c.d;
                                if (unlVar != null) {
                                    u(nmlVar3, i(unlVar.c.g));
                                }
                                x42Var2.addLast(nmlVar3);
                            }
                            for (nml nmlVar4 : x42Var) {
                                pjmVar.b(nmlVar4.c.b).f(nmlVar4);
                            }
                        }
                    }
                    z2 = false;
                } else if (nmlVarJ == null || (enlVar2 = nmlVarJ.c) == null || m050Var.g != enlVar2.c.g) {
                    z2 = false;
                } else {
                    x42Var = new x42();
                    while (x42Var2.size() - 1 >= iNextIndex) {
                        nml nmlVar5 = (nml) oz4.C(x42Var2);
                        T(nmlVar5);
                        nml nmlVar6 = new nml(nmlVar5.b, nmlVar5.c, nmlVar5.c.c.c(bundle2), nmlVar5.e, nmlVar5.f, nmlVar5.g, nmlVar5.h);
                        k7i k7iVar2 = nmlVar5.e;
                        ivf ivfVar2 = nmlVar6.i;
                        ivfVar2.getClass();
                        k7iVar2.getClass();
                        ivfVar2.g = k7iVar2;
                        ivfVar2.l((k7i) nmlVar5.i.l);
                        x42Var.addFirst(nmlVar6);
                        bundle2 = bundle;
                    }
                    while (r0.hasNext()) {
                        unlVar = nmlVar3.c.d;
                        if (unlVar != null) {
                            u(nmlVar3, i(unlVar.c.g));
                        }
                        x42Var2.addLast(nmlVar3);
                    }
                    while (r0.hasNext()) {
                        pjmVar.b(nmlVar4.c.b).f(nmlVar4);
                    }
                }
            } else {
                z2 = false;
            }
            if (!z2) {
                nml nmlVarB = c66.b(this.a.c, enlVar, bundleC, m(), this.p);
                vwl vwlVarB = pjmVar.b(enlVar.b);
                List listC = a.c(nmlVarB);
                wbl wblVar = new wbl(zksVar, this, enlVar, bundleC, (byte) 2);
                listC.getClass();
                this.v = wblVar;
                vwlVarB.d(listC, nolVar);
                this.v = null;
            }
        } else if (this.m.containsKey(Integer.valueOf(m050Var.g))) {
            zksVar.b = N(m050Var.g, bundleC, nolVar);
            z2 = false;
        } else {
            pjmVar = this.t;
            if (nolVar == null) {
                z2 = false;
            } else {
                z2 = false;
            }
            if (!z2) {
                nml nmlVarB2 = c66.b(this.a.c, enlVar, bundleC, m(), this.p);
                vwl vwlVarB2 = pjmVar.b(enlVar.b);
                List listC2 = a.c(nmlVarB2);
                wbl wblVar2 = new wbl(zksVar, this, enlVar, bundleC, (byte) 2);
                listC2.getClass();
                this.v = wblVar2;
                vwlVarB2.d(listC2, nolVar);
                this.v = null;
            }
        }
        this.b.invoke();
        Iterator it3 = linkedHashMap.values().iterator();
        while (it3.hasNext()) {
            ((sml) it3.next()).d = false;
        }
        if (zF || zksVar.b || z2) {
            c();
        } else {
            U();
        }
    }

    public final void x(Object obj, nol nolVar) {
        obj.getClass();
        z(g(obj), nolVar);
    }

    public final void y(Object obj, Function1 function1) {
        obj.getClass();
        x(obj, uhj.C(function1));
    }

    public final void z(String str, nol nolVar) {
        str.getClass();
        if (this.c == null) {
            i1f.l("Cannot navigate to ", str, ". Navigation graph has not been set for NavController ", this, 46);
            return;
        }
        unl unlVarP = p();
        cnl cnlVarB = unlVarP.h.B(str, true, unlVarP);
        if (cnlVarB == null) {
            wg3.q(u.u("Navigation destination that matches route ", str, " cannot be found in the navigation graph "), this.c);
            return;
        }
        enl enlVar = cnlVarB.b;
        m050 m050Var = enlVar.c;
        Bundle bundleC = m050Var.c(cnlVarB.c);
        if (bundleC == null) {
            aaa.b.getClass();
            bundleC = ut3.X((Pair[]) Arrays.copyOf(new Pair[0], 0));
        }
        int i = enl.g;
        String str2 = (String) m050Var.e;
        Uri uri = Uri.parse(str2 != null ? "android-app://androidx.navigation/".concat(str2) : "");
        uri.getClass();
        Intent intent = new Intent();
        intent.setDataAndType(uri, null);
        intent.setAction(null);
        bundleC.putParcelable("android-support-nav:controller:deepLinkIntent", intent);
        w(enlVar, bundleC, nolVar);
    }
}
