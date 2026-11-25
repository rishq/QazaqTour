package androidx.fragment.app;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.y;
import com.alltrails.alltrails.R;
import defpackage.c6o;
import defpackage.cg5;
import defpackage.d6e;
import defpackage.ea20;
import defpackage.ek;
import defpackage.euw;
import defpackage.fbu;
import defpackage.fk;
import defpackage.fqu;
import defpackage.fw6;
import defpackage.fzq;
import defpackage.h4o;
import defpackage.hqu;
import defpackage.hzd;
import defpackage.i4o;
import defpackage.iqu;
import defpackage.jk;
import defpackage.jwd;
import defpackage.k530;
import defpackage.k7i;
import defpackage.kwd;
import defpackage.kzk;
import defpackage.l8i;
import defpackage.ll20;
import defpackage.lr6;
import defpackage.m7i;
import defpackage.mzd;
import defpackage.nwd;
import defpackage.ol20;
import defpackage.owd;
import defpackage.pwd;
import defpackage.qwd;
import defpackage.r4o;
import defpackage.rbc;
import defpackage.rr4;
import defpackage.rwd;
import defpackage.ryd;
import defpackage.s96;
import defpackage.swd;
import defpackage.tos;
import defpackage.twd;
import defpackage.txd;
import defpackage.ufj;
import defpackage.ug5;
import defpackage.uwd;
import defpackage.v31;
import defpackage.v5o;
import defpackage.vwd;
import defpackage.w7o;
import defpackage.wwd;
import defpackage.xj;
import defpackage.zvd;
import io.ktor.sse.ServerSentEventKt;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class y {
    public Fragment A;
    public ek D;
    public ek E;
    public ek F;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public ArrayList M;
    public ArrayList N;
    public ArrayList O;
    public z P;
    public boolean b;
    public ArrayList e;
    public h4o g;
    public final nwd r;
    public final nwd s;
    public final nwd t;
    public final nwd u;
    public jwd x;
    public zvd y;
    public Fragment z;
    public final ArrayList a = new ArrayList();
    public final b0 c = new b0();
    public ArrayList d = new ArrayList();
    public final t f = new t(this);
    public a h = null;
    public boolean i = false;
    public final v j = new v(this);
    public final AtomicInteger k = new AtomicInteger();
    public final Map l = Collections.synchronizedMap(new HashMap());
    public final Map m = Collections.synchronizedMap(new HashMap());
    public final Map n = Collections.synchronizedMap(new HashMap());
    public final ArrayList o = new ArrayList();
    public final fzq p = new fzq(this);
    public final CopyOnWriteArrayList q = new CopyOnWriteArrayList();
    public final owd v = new owd(this);
    public int w = -1;
    public final pwd B = new pwd(this);
    public final ug5 C = new ug5();
    public ArrayDeque G = new ArrayDeque();
    public final v31 Q = new v31(this, 6);

    /* JADX WARN: Type inference failed for: r0v17, types: [nwd] */
    /* JADX WARN: Type inference failed for: r0v18, types: [nwd] */
    /* JADX WARN: Type inference failed for: r0v19, types: [nwd] */
    /* JADX WARN: Type inference failed for: r0v20, types: [nwd] */
    public y() {
        final byte b = 0;
        this.r = new s96(this) { // from class: nwd
            public final /* synthetic */ y b;

            {
                this.b = this;
            }

            @Override // defpackage.s96
            public final void accept(Object obj) {
                byte b2 = b;
                y yVar = this.b;
                switch (b2) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (yVar.R()) {
                            yVar.i(false, configuration);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (yVar.R() && num.intValue() == 80) {
                            yVar.m(false);
                            break;
                        }
                        break;
                    case 2:
                        tfl tflVar = (tfl) obj;
                        if (yVar.R()) {
                            yVar.n(tflVar.a(), false);
                        }
                        break;
                    default:
                        rcq rcqVar = (rcq) obj;
                        if (yVar.R()) {
                            yVar.s(rcqVar.a(), false);
                        }
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.s = new s96(this) { // from class: nwd
            public final /* synthetic */ y b;

            {
                this.b = this;
            }

            @Override // defpackage.s96
            public final void accept(Object obj) {
                byte b3 = b2;
                y yVar = this.b;
                switch (b3) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (yVar.R()) {
                            yVar.i(false, configuration);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (yVar.R() && num.intValue() == 80) {
                            yVar.m(false);
                            break;
                        }
                        break;
                    case 2:
                        tfl tflVar = (tfl) obj;
                        if (yVar.R()) {
                            yVar.n(tflVar.a(), false);
                        }
                        break;
                    default:
                        rcq rcqVar = (rcq) obj;
                        if (yVar.R()) {
                            yVar.s(rcqVar.a(), false);
                        }
                        break;
                }
            }
        };
        final byte b3 = 2;
        this.t = new s96(this) { // from class: nwd
            public final /* synthetic */ y b;

            {
                this.b = this;
            }

            @Override // defpackage.s96
            public final void accept(Object obj) {
                byte b4 = b3;
                y yVar = this.b;
                switch (b4) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (yVar.R()) {
                            yVar.i(false, configuration);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (yVar.R() && num.intValue() == 80) {
                            yVar.m(false);
                            break;
                        }
                        break;
                    case 2:
                        tfl tflVar = (tfl) obj;
                        if (yVar.R()) {
                            yVar.n(tflVar.a(), false);
                        }
                        break;
                    default:
                        rcq rcqVar = (rcq) obj;
                        if (yVar.R()) {
                            yVar.s(rcqVar.a(), false);
                        }
                        break;
                }
            }
        };
        final byte b4 = 3;
        this.u = new s96(this) { // from class: nwd
            public final /* synthetic */ y b;

            {
                this.b = this;
            }

            @Override // defpackage.s96
            public final void accept(Object obj) {
                byte b5 = b4;
                y yVar = this.b;
                switch (b5) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (yVar.R()) {
                            yVar.i(false, configuration);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (yVar.R() && num.intValue() == 80) {
                            yVar.m(false);
                            break;
                        }
                        break;
                    case 2:
                        tfl tflVar = (tfl) obj;
                        if (yVar.R()) {
                            yVar.n(tflVar.a(), false);
                        }
                        break;
                    default:
                        rcq rcqVar = (rcq) obj;
                        if (yVar.R()) {
                            yVar.s(rcqVar.a(), false);
                        }
                        break;
                }
            }
        };
    }

    public static Fragment D(View view) {
        Fragment fragmentH = H(view);
        if (fragmentH != null) {
            return fragmentH;
        }
        lr6.l("View ", view, " does not have a Fragment set");
        return null;
    }

    public static y G(View view) {
        q qVar;
        Fragment fragmentH = H(view);
        if (fragmentH != null) {
            if (fragmentH.isAdded()) {
                return fragmentH.getChildFragmentManager();
            }
            throw new IllegalStateException("The Fragment " + fragmentH + " that owns View " + view + " has already been destroyed. Nested fragments should always use the child FragmentManager.");
        }
        Context context = view.getContext();
        while (true) {
            if (!(context instanceof ContextWrapper)) {
                qVar = null;
                break;
            }
            if (context instanceof q) {
                qVar = (q) context;
                break;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (qVar != null) {
            return qVar.getSupportFragmentManager();
        }
        lr6.l("View ", view, " is not within a subclass of FragmentActivity.");
        return null;
    }

    public static Fragment H(View view) {
        while (view != null) {
            Object tag = view.getTag(R.id.fragment_container_view_tag);
            Fragment fragment = tag instanceof Fragment ? (Fragment) tag : null;
            if (fragment != null) {
                return fragment;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        return null;
    }

    public static HashSet J(a aVar) {
        HashSet hashSet = new HashSet();
        for (int i = 0; i < aVar.a.size(); i++) {
            Fragment fragment = ((mzd) aVar.a.get(i)).b;
            if (fragment != null && aVar.g) {
                hashSet.add(fragment);
            }
        }
        return hashSet;
    }

    public static boolean P(int i) {
        return Log.isLoggable("FragmentManager", i);
    }

    public static boolean Q(Fragment fragment) {
        if (fragment.mHasMenu && fragment.mMenuVisible) {
            return true;
        }
        boolean zQ = false;
        for (Fragment fragment2 : fragment.mChildFragmentManager.c.e()) {
            if (fragment2 != null) {
                zQ = Q(fragment2);
            }
            if (zQ) {
                return true;
            }
        }
        return false;
    }

    public static boolean S(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        y yVar = fragment.mFragmentManager;
        return fragment.equals(yVar.A) && S(yVar.z);
    }

    public static void o0(Fragment fragment) {
        if (P(2)) {
            Log.v("FragmentManager", "show: " + fragment);
        }
        if (fragment.mHidden) {
            fragment.mHidden = false;
            fragment.mHiddenChanged = !fragment.mHiddenChanged;
        }
    }

    public final void A(a aVar, boolean z) {
        if (z && (this.x == null || this.K)) {
            return;
        }
        y(z);
        a aVar2 = this.h;
        if (aVar2 != null) {
            aVar2.s = false;
            aVar2.f();
            if (P(3)) {
                Log.d("FragmentManager", "Reversing mTransitioningOp " + this.h + " as part of execSingleAction for action " + aVar);
            }
            this.h.h(false, false);
            this.h.a(this.M, this.N);
            Iterator it = this.h.a.iterator();
            while (it.hasNext()) {
                Fragment fragment = ((mzd) it.next()).b;
                if (fragment != null) {
                    fragment.mTransitioning = false;
                }
            }
            this.h = null;
        }
        aVar.a(this.M, this.N);
        this.b = true;
        try {
            e0(this.M, this.N);
            d();
            r0();
            boolean z2 = this.L;
            b0 b0Var = this.c;
            if (z2) {
                this.L = false;
                for (a0 a0Var : b0Var.d()) {
                    Fragment fragment2 = a0Var.c;
                    if (fragment2.mDeferStart) {
                        if (this.b) {
                            this.L = true;
                        } else {
                            fragment2.mDeferStart = false;
                            a0Var.k();
                        }
                    }
                }
            }
            b0Var.b.values().removeAll(Collections.singleton(null));
        } catch (Throwable th) {
            d();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:109:0x021c A[PHI: r15
  0x021c: PHI (r15v14 int) = (r15v13 int), (r15v16 int) binds: [B:101:0x0209, B:105:0x0213] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:65:0x016c  */
    /* JADX WARN: Code duplicated, block: B:66:0x0172  */
    public final void B(ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        boolean z;
        int i3;
        boolean z2;
        int i4;
        int i5;
        int i6;
        int i7 = i;
        boolean z3 = ((a) arrayList.get(i7)).p;
        ArrayList arrayList3 = this.O;
        if (arrayList3 == null) {
            this.O = new ArrayList();
        } else {
            arrayList3.clear();
        }
        ArrayList arrayList4 = this.O;
        b0 b0Var = this.c;
        arrayList4.addAll(b0Var.f());
        Fragment fragment = this.A;
        int i8 = i7;
        boolean z4 = false;
        while (true) {
            int i9 = 1;
            if (i8 >= i2) {
                boolean z5 = z3;
                boolean z6 = z4;
                this.O.clear();
                if (!z5 && this.w >= 1) {
                    for (int i10 = i7; i10 < i2; i10++) {
                        Iterator it = ((a) arrayList.get(i10)).a.iterator();
                        while (it.hasNext()) {
                            Fragment fragment2 = ((mzd) it.next()).b;
                            if (fragment2 != null && fragment2.mFragmentManager != null) {
                                b0Var.g(g(fragment2));
                            }
                        }
                    }
                }
                int i11 = i7;
                while (i11 < i2) {
                    a aVar = (a) arrayList.get(i11);
                    if (!((Boolean) arrayList2.get(i11)).booleanValue()) {
                        aVar.e(1);
                        y yVar = aVar.r;
                        ArrayList arrayList5 = aVar.a;
                        int size = arrayList5.size();
                        int i12 = 0;
                        while (i12 < size) {
                            mzd mzdVar = (mzd) arrayList5.get(i12);
                            Fragment fragment3 = mzdVar.b;
                            if (fragment3 != null) {
                                fragment3.mBeingSaved = aVar.u;
                                fragment3.setPopDirection(false);
                                fragment3.setNextTransition(aVar.f);
                                fragment3.setSharedElementNames(aVar.n, aVar.o);
                            }
                            switch (mzdVar.a) {
                                case 1:
                                    i11 = i11;
                                    fragment3.setAnimations(mzdVar.d, mzdVar.e, mzdVar.f, mzdVar.g);
                                    yVar.j0(fragment3, false);
                                    yVar.a(fragment3);
                                    i12++;
                                    i11 = i11;
                                    break;
                                case 2:
                                default:
                                    rbc.g(mzdVar.a, "Unknown cmd: ");
                                    break;
                                case 3:
                                    fragment3.setAnimations(mzdVar.d, mzdVar.e, mzdVar.f, mzdVar.g);
                                    yVar.d0(fragment3);
                                    i12++;
                                    i11 = i11;
                                    break;
                                case 4:
                                    fragment3.setAnimations(mzdVar.d, mzdVar.e, mzdVar.f, mzdVar.g);
                                    yVar.O(fragment3);
                                    i12++;
                                    i11 = i11;
                                    break;
                                case 5:
                                    fragment3.setAnimations(mzdVar.d, mzdVar.e, mzdVar.f, mzdVar.g);
                                    yVar.j0(fragment3, false);
                                    o0(fragment3);
                                    i12++;
                                    i11 = i11;
                                    break;
                                case 6:
                                    fragment3.setAnimations(mzdVar.d, mzdVar.e, mzdVar.f, mzdVar.g);
                                    yVar.h(fragment3);
                                    i12++;
                                    i11 = i11;
                                    break;
                                case 7:
                                    fragment3.setAnimations(mzdVar.d, mzdVar.e, mzdVar.f, mzdVar.g);
                                    yVar.j0(fragment3, false);
                                    yVar.c(fragment3);
                                    i12++;
                                    i11 = i11;
                                    break;
                                case 8:
                                    yVar.m0(fragment3);
                                    i12++;
                                    i11 = i11;
                                    break;
                                case 9:
                                    yVar.m0(null);
                                    i12++;
                                    i11 = i11;
                                    break;
                                case 10:
                                    mzdVar.h = fragment3.mMaxState;
                                    yVar.l0(fragment3, mzdVar.i);
                                    i12++;
                                    i11 = i11;
                                    break;
                            }
                            return;
                        }
                    }
                    aVar.e(-1);
                    y yVar2 = aVar.r;
                    ArrayList arrayList6 = aVar.a;
                    boolean z7 = true;
                    for (int size2 = arrayList6.size() - 1; size2 >= 0; size2--) {
                        mzd mzdVar2 = (mzd) arrayList6.get(size2);
                        Fragment fragment4 = mzdVar2.b;
                        if (fragment4 != null) {
                            fragment4.mBeingSaved = aVar.u;
                            fragment4.setPopDirection(z7);
                            int i13 = aVar.f;
                            int i14 = 8194;
                            int i15 = 4097;
                            if (i13 != 4097) {
                                if (i13 != 8194) {
                                    i14 = 4100;
                                    if (i13 != 8197) {
                                        i15 = 4099;
                                        if (i13 != 4099) {
                                            i14 = i13 != 4100 ? 0 : 8197;
                                        } else {
                                            i14 = i15;
                                        }
                                    }
                                } else {
                                    i14 = i15;
                                }
                            }
                            fragment4.setNextTransition(i14);
                            fragment4.setSharedElementNames(aVar.o, aVar.n);
                        }
                        switch (mzdVar2.a) {
                            case 1:
                                fragment4.setAnimations(mzdVar2.d, mzdVar2.e, mzdVar2.f, mzdVar2.g);
                                z7 = true;
                                yVar2.j0(fragment4, true);
                                yVar2.d0(fragment4);
                                break;
                            case 2:
                            default:
                                rbc.g(mzdVar2.a, "Unknown cmd: ");
                                break;
                            case 3:
                                fragment4.setAnimations(mzdVar2.d, mzdVar2.e, mzdVar2.f, mzdVar2.g);
                                yVar2.a(fragment4);
                                z7 = true;
                                break;
                            case 4:
                                fragment4.setAnimations(mzdVar2.d, mzdVar2.e, mzdVar2.f, mzdVar2.g);
                                yVar2.getClass();
                                o0(fragment4);
                                z7 = true;
                                break;
                            case 5:
                                fragment4.setAnimations(mzdVar2.d, mzdVar2.e, mzdVar2.f, mzdVar2.g);
                                yVar2.j0(fragment4, true);
                                yVar2.O(fragment4);
                                z7 = true;
                                break;
                            case 6:
                                fragment4.setAnimations(mzdVar2.d, mzdVar2.e, mzdVar2.f, mzdVar2.g);
                                yVar2.c(fragment4);
                                z7 = true;
                                break;
                            case 7:
                                fragment4.setAnimations(mzdVar2.d, mzdVar2.e, mzdVar2.f, mzdVar2.g);
                                yVar2.j0(fragment4, true);
                                yVar2.h(fragment4);
                                z7 = true;
                                break;
                            case 8:
                                yVar2.m0(null);
                                z7 = true;
                                break;
                            case 9:
                                yVar2.m0(fragment4);
                                z7 = true;
                                break;
                            case 10:
                                mzdVar2.i = fragment4.mMaxState;
                                yVar2.l0(fragment4, mzdVar2.h);
                                z7 = true;
                                break;
                        }
                        return;
                    }
                    i11++;
                }
                boolean zBooleanValue = ((Boolean) arrayList2.get(i2 - 1)).booleanValue();
                ArrayList<uwd> arrayList7 = this.o;
                if (z6 && !arrayList7.isEmpty()) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        linkedHashSet.addAll(J((a) it2.next()));
                    }
                    if (this.h == null) {
                        for (uwd uwdVar : arrayList7) {
                            Iterator it3 = linkedHashSet.iterator();
                            while (it3.hasNext()) {
                                uwdVar.b((Fragment) it3.next(), zBooleanValue);
                            }
                        }
                        for (uwd uwdVar2 : arrayList7) {
                            Iterator it4 = linkedHashSet.iterator();
                            while (it4.hasNext()) {
                                uwdVar2.a((Fragment) it4.next(), zBooleanValue);
                            }
                        }
                    }
                }
                for (int i16 = i7; i16 < i2; i16++) {
                    a aVar2 = (a) arrayList.get(i16);
                    if (zBooleanValue) {
                        for (int size3 = aVar2.a.size() - 1; size3 >= 0; size3--) {
                            Fragment fragment5 = ((mzd) aVar2.a.get(size3)).b;
                            if (fragment5 != null) {
                                g(fragment5).k();
                            }
                        }
                    } else {
                        Iterator it5 = aVar2.a.iterator();
                        while (it5.hasNext()) {
                            Fragment fragment6 = ((mzd) it5.next()).b;
                            if (fragment6 != null) {
                                g(fragment6).k();
                            }
                        }
                    }
                }
                U(this.w, true);
                for (g gVar : f(arrayList, i7, i2)) {
                    gVar.e = zBooleanValue;
                    gVar.l();
                    gVar.e();
                }
                while (i7 < i2) {
                    a aVar3 = (a) arrayList.get(i7);
                    if (((Boolean) arrayList2.get(i7)).booleanValue() && aVar3.t >= 0) {
                        aVar3.t = -1;
                    }
                    if (aVar3.q != null) {
                        for (int i17 = 0; i17 < aVar3.q.size(); i17++) {
                            ((Runnable) aVar3.q.get(i17)).run();
                        }
                        aVar3.q = null;
                    }
                    i7++;
                }
                if (z6) {
                    for (int i18 = 0; i18 < arrayList7.size(); i18++) {
                        ((uwd) arrayList7.get(i18)).onBackStackChanged();
                    }
                    return;
                }
                return;
            }
            a aVar4 = (a) arrayList.get(i8);
            boolean zBooleanValue2 = ((Boolean) arrayList2.get(i8)).booleanValue();
            ArrayList arrayList8 = this.O;
            if (zBooleanValue2) {
                z = z3;
                i3 = i8;
                z2 = z4;
                int i19 = 1;
                ArrayList arrayList9 = aVar4.a;
                int size4 = arrayList9.size() - 1;
                while (size4 >= 0) {
                    mzd mzdVar3 = (mzd) arrayList9.get(size4);
                    int i20 = mzdVar3.a;
                    if (i20 == i19) {
                        arrayList8.remove(mzdVar3.b);
                    } else if (i20 != 3) {
                        switch (i20) {
                            case 6:
                                arrayList8.add(mzdVar3.b);
                                break;
                            case 7:
                                arrayList8.remove(mzdVar3.b);
                                break;
                            case 8:
                                fragment = null;
                                break;
                            case 9:
                                fragment = mzdVar3.b;
                                break;
                            case 10:
                                mzdVar3.i = mzdVar3.h;
                                break;
                        }
                    } else {
                        arrayList8.add(mzdVar3.b);
                    }
                    size4--;
                    i19 = 1;
                }
            } else {
                ArrayList arrayList10 = aVar4.a;
                int i21 = 0;
                while (i21 < arrayList10.size()) {
                    mzd mzdVar4 = (mzd) arrayList10.get(i21);
                    boolean z8 = z3;
                    int i22 = mzdVar4.a;
                    if (i22 != i9) {
                        i4 = i8;
                        if (i22 != 2) {
                            if (i22 == 3 || i22 == 6) {
                                arrayList8.remove(mzdVar4.b);
                                Fragment fragment7 = mzdVar4.b;
                                if (fragment7 == fragment) {
                                    arrayList10.add(i21, new mzd(fragment7, 9));
                                    i21++;
                                    fragment = null;
                                }
                                i5 = 1;
                            } else if (i22 == 7) {
                                i5 = 1;
                            } else if (i22 == 8) {
                                arrayList10.add(i21, new mzd(fragment, 9, 0));
                                mzdVar4.c = true;
                                i21++;
                                fragment = mzdVar4.b;
                            }
                            i5 = 1;
                        } else {
                            Fragment fragment8 = mzdVar4.b;
                            int i23 = fragment8.mContainerId;
                            int size5 = arrayList8.size() - 1;
                            boolean z9 = false;
                            while (size5 >= 0) {
                                int i24 = size5;
                                Fragment fragment9 = (Fragment) arrayList8.get(size5);
                                boolean z10 = z4;
                                if (fragment9.mContainerId != i23) {
                                    i23 = i23;
                                } else if (fragment9 == fragment8) {
                                    i23 = i23;
                                    z9 = true;
                                } else {
                                    if (fragment9 == fragment) {
                                        i6 = 0;
                                        arrayList10.add(i21, new mzd(fragment9, 9, 0));
                                        i21++;
                                        fragment = null;
                                    } else {
                                        i6 = 0;
                                    }
                                    mzd mzdVar5 = new mzd(fragment9, 3, i6);
                                    mzdVar5.d = mzdVar4.d;
                                    mzdVar5.f = mzdVar4.f;
                                    mzdVar5.e = mzdVar4.e;
                                    mzdVar5.g = mzdVar4.g;
                                    arrayList10.add(i21, mzdVar5);
                                    arrayList8.remove(fragment9);
                                    i21++;
                                    fragment = fragment;
                                }
                                size5 = i24 - 1;
                                i23 = i23;
                                z4 = z10;
                            }
                            z4 = z4;
                            i5 = 1;
                            if (z9) {
                                arrayList10.remove(i21);
                                i21--;
                            } else {
                                mzdVar4.a = 1;
                                mzdVar4.c = true;
                                arrayList8.add(fragment8);
                            }
                        }
                        i21 += i5;
                        i9 = i5;
                        z3 = z8;
                        i8 = i4;
                        z4 = z4;
                    } else {
                        i4 = i8;
                        i5 = i9;
                    }
                    z4 = z4;
                    arrayList8.add(mzdVar4.b);
                    i21 += i5;
                    i9 = i5;
                    z3 = z8;
                    i8 = i4;
                    z4 = z4;
                }
                z = z3;
                i3 = i8;
                z2 = z4;
            }
            z4 = z2 || aVar4.g;
            i8 = i3 + 1;
            z3 = z;
        }
    }

    public final int C(int i, String str, boolean z) {
        if (this.d.isEmpty()) {
            return -1;
        }
        if (str == null && i < 0) {
            if (z) {
                return 0;
            }
            return this.d.size() - 1;
        }
        int size = this.d.size() - 1;
        while (size >= 0) {
            a aVar = (a) this.d.get(size);
            if ((str != null && str.equals(aVar.i)) || (i >= 0 && i == aVar.t)) {
                break;
            }
            size--;
        }
        if (size < 0) {
            return size;
        }
        if (!z) {
            if (size == this.d.size() - 1) {
                return -1;
            }
            return size + 1;
        }
        while (size > 0) {
            a aVar2 = (a) this.d.get(size - 1);
            if ((str == null || !str.equals(aVar2.i)) && (i < 0 || i != aVar2.t)) {
                break;
            }
            size--;
        }
        return size;
    }

    public final Fragment E(int i) {
        b0 b0Var = this.c;
        ArrayList arrayList = b0Var.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            Fragment fragment = (Fragment) arrayList.get(size);
            if (fragment != null && fragment.mFragmentId == i) {
                return fragment;
            }
        }
        for (a0 a0Var : b0Var.b.values()) {
            if (a0Var != null) {
                Fragment fragment2 = a0Var.c;
                if (fragment2.mFragmentId == i) {
                    return fragment2;
                }
            }
        }
        return null;
    }

    public final Fragment F(String str) {
        b0 b0Var = this.c;
        ArrayList arrayList = b0Var.a;
        if (str != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                Fragment fragment = (Fragment) arrayList.get(size);
                if (fragment != null && str.equals(fragment.mTag)) {
                    return fragment;
                }
            }
        }
        if (str == null) {
            return null;
        }
        for (a0 a0Var : b0Var.b.values()) {
            if (a0Var != null) {
                Fragment fragment2 = a0Var.c;
                if (str.equals(fragment2.mTag)) {
                    return fragment2;
                }
            }
        }
        return null;
    }

    public final void I() {
        for (g gVar : e()) {
            if (gVar.f) {
                if (P(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Forcing postponed operations");
                }
                gVar.f = false;
                gVar.e();
            }
        }
    }

    public final int K() {
        return this.d.size() + (this.h != null ? 1 : 0);
    }

    public final ViewGroup L(Fragment fragment) {
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (fragment.mContainerId <= 0 || !this.y.c()) {
            return null;
        }
        View viewB = this.y.b(fragment.mContainerId);
        if (viewB instanceof ViewGroup) {
            return (ViewGroup) viewB;
        }
        return null;
    }

    public final r M() {
        Fragment fragment = this.z;
        return fragment != null ? fragment.mFragmentManager.M() : this.B;
    }

    public final ug5 N() {
        Fragment fragment = this.z;
        return fragment != null ? fragment.mFragmentManager.N() : this.C;
    }

    public final void O(Fragment fragment) {
        if (P(2)) {
            Log.v("FragmentManager", "hide: " + fragment);
        }
        if (fragment.mHidden) {
            return;
        }
        fragment.mHidden = true;
        fragment.mHiddenChanged = true ^ fragment.mHiddenChanged;
        n0(fragment);
    }

    public final boolean R() {
        Fragment fragment = this.z;
        if (fragment == null) {
            return true;
        }
        return fragment.isAdded() && this.z.getParentFragmentManager().R();
    }

    public final boolean T() {
        return this.I || this.J;
    }

    public final void U(int i, boolean z) {
        jwd jwdVar;
        if (this.x == null && i != -1) {
            k530.f("No activity");
            return;
        }
        if (z || i != this.w) {
            this.w = i;
            b0 b0Var = this.c;
            HashMap map = b0Var.b;
            Iterator it = b0Var.a.iterator();
            while (it.hasNext()) {
                a0 a0Var = (a0) map.get(((Fragment) it.next()).mWho);
                if (a0Var != null) {
                    a0Var.k();
                }
            }
            for (a0 a0Var2 : map.values()) {
                if (a0Var2 != null) {
                    a0Var2.k();
                    Fragment fragment = a0Var2.c;
                    if (fragment.mRemoving && !fragment.isInBackStack()) {
                        if (fragment.mBeingSaved && !b0Var.c.containsKey(fragment.mWho)) {
                            b0Var.i(a0Var2.n(), fragment.mWho);
                        }
                        b0Var.h(a0Var2);
                    }
                }
            }
            for (a0 a0Var3 : b0Var.d()) {
                Fragment fragment2 = a0Var3.c;
                if (fragment2.mDeferStart) {
                    if (this.b) {
                        this.L = true;
                    } else {
                        fragment2.mDeferStart = false;
                        a0Var3.k();
                    }
                }
            }
            if (this.H && (jwdVar = this.x) != null && this.w == 7) {
                ((p) jwdVar).f.invalidateMenu();
                this.H = false;
            }
        }
    }

    public final void V() {
        if (this.x == null) {
            return;
        }
        this.I = false;
        this.J = false;
        this.P.h = false;
        for (Fragment fragment : this.c.f()) {
            if (fragment != null) {
                fragment.noteStateNotSaved();
            }
        }
    }

    public final void W(FragmentContainerView fragmentContainerView) {
        View view;
        for (a0 a0Var : this.c.d()) {
            Fragment fragment = a0Var.c;
            if (fragment.mContainerId == fragmentContainerView.getId() && (view = fragment.mView) != null && view.getParent() == null) {
                fragment.mContainer = fragmentContainerView;
                a0Var.b();
                a0Var.k();
            }
        }
    }

    public final void X() {
        x(new wwd(this, null, -1, 0), false);
    }

    public final boolean Y() {
        return Z(-1, 0);
    }

    public final boolean Z(int i, int i2) {
        z(false);
        y(true);
        Fragment fragment = this.A;
        if (fragment != null && i < 0 && fragment.getChildFragmentManager().Y()) {
            return true;
        }
        boolean zA0 = a0(this.M, this.N, null, i, i2);
        if (zA0) {
            this.b = true;
            try {
                e0(this.M, this.N);
                d();
            } catch (Throwable th) {
                d();
                throw th;
            }
        }
        r0();
        boolean z = this.L;
        b0 b0Var = this.c;
        if (z) {
            this.L = false;
            for (a0 a0Var : b0Var.d()) {
                Fragment fragment2 = a0Var.c;
                if (fragment2.mDeferStart) {
                    if (this.b) {
                        this.L = true;
                    } else {
                        fragment2.mDeferStart = false;
                        a0Var.k();
                    }
                }
            }
        }
        b0Var.b.values().removeAll(Collections.singleton(null));
        return zA0;
    }

    public final a0 a(Fragment fragment) {
        String str = fragment.mPreviousWho;
        if (str != null) {
            hzd.d(fragment, str);
        }
        if (P(2)) {
            Log.v("FragmentManager", "add: " + fragment);
        }
        a0 a0VarG = g(fragment);
        fragment.mFragmentManager = this;
        b0 b0Var = this.c;
        b0Var.g(a0VarG);
        if (!fragment.mDetached) {
            b0Var.a(fragment);
            fragment.mRemoving = false;
            if (fragment.mView == null) {
                fragment.mHiddenChanged = false;
            }
            if (Q(fragment)) {
                this.H = true;
            }
        }
        return a0VarG;
    }

    public final boolean a0(ArrayList arrayList, ArrayList arrayList2, String str, int i, int i2) {
        int iC = C(i, str, (i2 & 1) != 0);
        if (iC < 0) {
            return false;
        }
        for (int size = this.d.size() - 1; size >= iC; size--) {
            arrayList.add((a) this.d.remove(size));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(jwd jwdVar, zvd zvdVar, Fragment fragment) {
        z zVar;
        if (this.x != null) {
            k530.f("Already attached");
            return;
        }
        this.x = jwdVar;
        this.y = zvdVar;
        this.z = fragment;
        CopyOnWriteArrayList copyOnWriteArrayList = this.q;
        if (fragment != null) {
            copyOnWriteArrayList.add(new rwd(fragment));
        } else if (jwdVar instanceof txd) {
            copyOnWriteArrayList.add((txd) jwdVar);
        }
        if (this.z != null) {
            r0();
        }
        if (jwdVar instanceof i4o) {
            i4o i4oVar = (i4o) jwdVar;
            h4o onBackPressedDispatcher = i4oVar.getOnBackPressedDispatcher();
            this.g = onBackPressedDispatcher;
            l8i l8iVar = i4oVar;
            if (fragment != null) {
                l8iVar = fragment;
            }
            onBackPressedDispatcher.a(l8iVar, this.j);
        }
        byte b = 0;
        if (fragment != null) {
            z zVar2 = fragment.mFragmentManager.P;
            HashMap map = zVar2.d;
            zVar = (z) map.get(fragment.mWho);
            if (zVar == null) {
                zVar = new z(zVar2.f);
                map.put(fragment.mWho, zVar);
            }
            this.P = zVar;
        } else if (jwdVar instanceof ol20) {
            ll20 viewModelStore = ((ol20) jwdVar).getViewModelStore();
            viewModelStore.getClass();
            fw6 fw6Var = fw6.b;
            fw6Var.getClass();
            zVar = (z) euw.m(new euw(viewModelStore, z.i, fw6Var), tos.a.b(z.class));
            this.P = zVar;
        } else {
            zVar = new z(false);
            this.P = zVar;
        }
        zVar.h = T();
        this.c.d = this.P;
        Object obj = this.x;
        byte b2 = 2;
        if ((obj instanceof iqu) && fragment == null) {
            fqu savedStateRegistry = ((iqu) obj).getSavedStateRegistry();
            cg5 cg5Var = new cg5(this, b2);
            savedStateRegistry.getClass();
            hqu hquVar = savedStateRegistry.a;
            hquVar.g("android:support:fragments", cg5Var);
            Bundle bundleA = hquVar.a("android:support:fragments");
            if (bundleA != null) {
                f0(bundleA);
            }
        }
        Object obj2 = this.x;
        if (obj2 instanceof jk) {
            fk activityResultRegistry = ((jk) obj2).getActivityResultRegistry();
            String strConcat = "FragmentManager:".concat(fragment != null ? defpackage.u.p(new StringBuilder(), fragment.mWho, ServerSentEventKt.COLON) : "");
            byte b3 = 1;
            this.D = activityResultRegistry.c(strConcat.concat("StartActivityForResult"), new xj(b3), new u(this, b3));
            this.E = activityResultRegistry.c(strConcat.concat("StartIntentSenderForResult"), new xj(b2), new u(this, b2));
            this.F = activityResultRegistry.c(strConcat.concat("RequestPermissions"), new xj(b), new u(this, b));
        }
        Object obj3 = this.x;
        if (obj3 instanceof r4o) {
            ((r4o) obj3).addOnConfigurationChangedListener(this.r);
        }
        Object obj4 = this.x;
        if (obj4 instanceof w7o) {
            ((w7o) obj4).addOnTrimMemoryListener(this.s);
        }
        Object obj5 = this.x;
        if (obj5 instanceof v5o) {
            ((v5o) obj5).addOnMultiWindowModeChangedListener(this.t);
        }
        Object obj6 = this.x;
        if (obj6 instanceof c6o) {
            ((c6o) obj6).addOnPictureInPictureModeChangedListener(this.u);
        }
        Object obj7 = this.x;
        if ((obj7 instanceof kzk) && fragment == null) {
            ((kzk) obj7).addMenuProvider(this.v);
        }
    }

    public final void b0(Bundle bundle, Fragment fragment, String str) {
        if (fragment.mFragmentManager == this) {
            bundle.putString(str, fragment.mWho);
        } else {
            p0(new IllegalStateException(rr4.k("Fragment ", fragment, " is not currently in the FragmentManager")));
            throw null;
        }
    }

    public final void c(Fragment fragment) {
        if (P(2)) {
            Log.v("FragmentManager", "attach: " + fragment);
        }
        if (fragment.mDetached) {
            fragment.mDetached = false;
            if (fragment.mAdded) {
                return;
            }
            this.c.a(fragment);
            if (P(2)) {
                Log.v("FragmentManager", "add from attach: " + fragment);
            }
            if (Q(fragment)) {
                this.H = true;
            }
        }
    }

    public final void c0(swd swdVar, boolean z) {
        fzq fzqVar = this.p;
        fzqVar.getClass();
        ((CopyOnWriteArrayList) fzqVar.d).add(new kwd(swdVar, z));
    }

    public final void d() {
        this.b = false;
        this.N.clear();
        this.M.clear();
    }

    public final void d0(Fragment fragment) {
        if (P(2)) {
            Log.v("FragmentManager", "remove: " + fragment + " nesting=" + fragment.mBackStackNesting);
        }
        boolean zIsInBackStack = fragment.isInBackStack();
        if (fragment.mDetached && zIsInBackStack) {
            return;
        }
        b0 b0Var = this.c;
        synchronized (b0Var.a) {
            b0Var.a.remove(fragment);
        }
        fragment.mAdded = false;
        if (Q(fragment)) {
            this.H = true;
        }
        fragment.mRemoving = true;
        n0(fragment);
    }

    public final HashSet e() {
        g gVar;
        HashSet hashSet = new HashSet();
        Iterator it = this.c.d().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = ((a0) it.next()).c.mContainer;
            if (viewGroup != null) {
                N().getClass();
                Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
                if (tag instanceof g) {
                    gVar = (g) tag;
                } else {
                    gVar = new g(viewGroup);
                    viewGroup.setTag(R.id.special_effects_controller_view_tag, gVar);
                }
                hashSet.add(gVar);
            }
        }
        return hashSet;
    }

    public final void e0(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            k530.f("Internal error with the back stack records");
            return;
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i < size) {
            if (!((a) arrayList.get(i)).p) {
                if (i2 != i) {
                    B(arrayList, arrayList2, i2, i);
                }
                i2 = i + 1;
                if (((Boolean) arrayList2.get(i)).booleanValue()) {
                    while (i2 < size && ((Boolean) arrayList2.get(i2)).booleanValue() && !((a) arrayList.get(i2)).p) {
                        i2++;
                    }
                }
                B(arrayList, arrayList2, i, i2);
                i = i2 - 1;
            }
            i++;
        }
        if (i2 != size) {
            B(arrayList, arrayList2, i2, size);
        }
    }

    public final HashSet f(ArrayList arrayList, int i, int i2) {
        ViewGroup viewGroup;
        HashSet hashSet = new HashSet();
        while (i < i2) {
            Iterator it = ((a) arrayList.get(i)).a.iterator();
            while (it.hasNext()) {
                Fragment fragment = ((mzd) it.next()).b;
                if (fragment != null && (viewGroup = fragment.mContainer) != null) {
                    hashSet.add(g.j(viewGroup, this));
                }
            }
            i++;
        }
        return hashSet;
    }

    public final void f0(Bundle bundle) {
        fzq fzqVar;
        a0 a0Var;
        Bundle bundle2;
        Bundle bundle3;
        for (String str : bundle.keySet()) {
            if (str.startsWith("result_") && (bundle3 = bundle.getBundle(str)) != null) {
                bundle3.setClassLoader(this.x.c.getClassLoader());
                this.m.put(str.substring(7), bundle3);
            }
        }
        HashMap map = new HashMap();
        for (String str2 : bundle.keySet()) {
            if (str2.startsWith("fragment_") && (bundle2 = bundle.getBundle(str2)) != null) {
                bundle2.setClassLoader(this.x.c.getClassLoader());
                map.put(str2.substring(9), bundle2);
            }
        }
        b0 b0Var = this.c;
        HashMap map2 = b0Var.c;
        HashMap map3 = b0Var.b;
        map2.clear();
        map2.putAll(map);
        FragmentManagerState fragmentManagerState = (FragmentManagerState) bundle.getParcelable("state");
        if (fragmentManagerState == null) {
            return;
        }
        map3.clear();
        Iterator it = fragmentManagerState.b.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            fzqVar = this.p;
            if (!zHasNext) {
                break;
            }
            Bundle bundleI = b0Var.i(null, (String) it.next());
            if (bundleI != null) {
                Fragment fragment = (Fragment) this.P.c.get(((FragmentState) bundleI.getParcelable("state")).c);
                if (fragment != null) {
                    if (P(2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + fragment);
                    }
                    a0Var = new a0(fzqVar, b0Var, fragment, bundleI);
                } else {
                    a0Var = new a0(this.p, this.c, this.x.c.getClassLoader(), M(), bundleI);
                }
                Fragment fragment2 = a0Var.c;
                fragment2.mSavedFragmentState = bundleI;
                fragment2.mFragmentManager = this;
                if (P(2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + fragment2.mWho + "): " + fragment2);
                }
                a0Var.l(this.x.c.getClassLoader());
                b0Var.g(a0Var);
                a0Var.e = this.w;
            }
        }
        z zVar = this.P;
        zVar.getClass();
        for (Fragment fragment3 : new ArrayList(zVar.c.values())) {
            if (map3.get(fragment3.mWho) == null) {
                if (P(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + fragment3 + " that was not found in the set of active Fragments " + fragmentManagerState.b);
                }
                this.P.F6(fragment3);
                fragment3.mFragmentManager = this;
                a0 a0Var2 = new a0(fzqVar, b0Var, fragment3);
                a0Var2.e = 1;
                a0Var2.k();
                fragment3.mRemoving = true;
                a0Var2.k();
            }
        }
        ArrayList<String> arrayList = fragmentManagerState.c;
        b0Var.a.clear();
        if (arrayList != null) {
            for (String str3 : arrayList) {
                Fragment fragmentB = b0Var.b(str3);
                if (fragmentB == null) {
                    k530.f(d6e.B("No instantiated fragment for (", str3, ")"));
                    return;
                }
                if (P(2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str3 + "): " + fragmentB);
                }
                b0Var.a(fragmentB);
            }
        }
        if (fragmentManagerState.d != null) {
            this.d = new ArrayList(fragmentManagerState.d.length);
            int i = 0;
            while (true) {
                BackStackRecordState[] backStackRecordStateArr = fragmentManagerState.d;
                if (i >= backStackRecordStateArr.length) {
                    break;
                }
                a aVarB = backStackRecordStateArr[i].b(this);
                if (P(2)) {
                    StringBuilder sbO = fbu.o(i, "restoreAllState: back stack #", " (index ");
                    sbO.append(aVarB.t);
                    sbO.append("): ");
                    sbO.append(aVarB);
                    Log.v("FragmentManager", sbO.toString());
                    PrintWriter printWriter = new PrintWriter(new ufj());
                    aVarB.k("  ", printWriter, false);
                    printWriter.close();
                }
                this.d.add(aVarB);
                i++;
            }
        } else {
            this.d = new ArrayList();
        }
        this.k.set(fragmentManagerState.e);
        String str4 = fragmentManagerState.f;
        if (str4 != null) {
            Fragment fragmentB2 = b0Var.b(str4);
            this.A = fragmentB2;
            r(fragmentB2);
        }
        ArrayList arrayList2 = fragmentManagerState.g;
        if (arrayList2 != null) {
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                this.l.put((String) arrayList2.get(i2), (BackStackState) fragmentManagerState.h.get(i2));
            }
        }
        this.G = new ArrayDeque(fragmentManagerState.i);
    }

    public final a0 g(Fragment fragment) {
        String str = fragment.mWho;
        b0 b0Var = this.c;
        a0 a0Var = (a0) b0Var.b.get(str);
        if (a0Var != null) {
            return a0Var;
        }
        a0 a0Var2 = new a0(this.p, b0Var, fragment);
        a0Var2.l(this.x.c.getClassLoader());
        a0Var2.e = this.w;
        return a0Var2;
    }

    public final Bundle g0() {
        BackStackRecordState[] backStackRecordStateArr;
        ArrayList arrayList;
        Bundle bundle = new Bundle();
        I();
        w();
        z(true);
        this.I = true;
        this.P.h = true;
        b0 b0Var = this.c;
        b0Var.getClass();
        HashMap map = b0Var.b;
        ArrayList arrayList2 = new ArrayList(map.size());
        for (a0 a0Var : map.values()) {
            if (a0Var != null) {
                Fragment fragment = a0Var.c;
                b0Var.i(a0Var.n(), fragment.mWho);
                arrayList2.add(fragment.mWho);
                if (P(2)) {
                    Log.v("FragmentManager", "Saved state of " + fragment + ": " + fragment.mSavedFragmentState);
                }
            }
        }
        HashMap map2 = this.c.c;
        if (!map2.isEmpty()) {
            b0 b0Var2 = this.c;
            synchronized (b0Var2.a) {
                try {
                    backStackRecordStateArr = null;
                    if (b0Var2.a.isEmpty()) {
                        arrayList = null;
                    } else {
                        arrayList = new ArrayList(b0Var2.a.size());
                        for (Fragment fragment2 : b0Var2.a) {
                            arrayList.add(fragment2.mWho);
                            if (P(2)) {
                                Log.v("FragmentManager", "saveAllState: adding fragment (" + fragment2.mWho + "): " + fragment2);
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            int size = this.d.size();
            if (size > 0) {
                backStackRecordStateArr = new BackStackRecordState[size];
                for (int i = 0; i < size; i++) {
                    backStackRecordStateArr[i] = new BackStackRecordState((a) this.d.get(i));
                    if (P(2)) {
                        StringBuilder sbO = fbu.o(i, "saveAllState: adding back stack #", ": ");
                        sbO.append(this.d.get(i));
                        Log.v("FragmentManager", sbO.toString());
                    }
                }
            }
            FragmentManagerState fragmentManagerState = new FragmentManagerState();
            fragmentManagerState.b = arrayList2;
            fragmentManagerState.c = arrayList;
            fragmentManagerState.d = backStackRecordStateArr;
            fragmentManagerState.e = this.k.get();
            Fragment fragment3 = this.A;
            if (fragment3 != null) {
                fragmentManagerState.f = fragment3.mWho;
            }
            fragmentManagerState.g.addAll(this.l.keySet());
            fragmentManagerState.h.addAll(this.l.values());
            fragmentManagerState.i = new ArrayList(this.G);
            bundle.putParcelable("state", fragmentManagerState);
            for (String str : this.m.keySet()) {
                bundle.putBundle(rr4.l("result_", str), (Bundle) this.m.get(str));
            }
            for (String str2 : map2.keySet()) {
                bundle.putBundle(rr4.l("fragment_", str2), (Bundle) map2.get(str2));
            }
        } else if (P(2)) {
            Log.v("FragmentManager", "saveAllState: no fragments!");
            return bundle;
        }
        return bundle;
    }

    public final void h(Fragment fragment) {
        if (P(2)) {
            Log.v("FragmentManager", "detach: " + fragment);
        }
        if (fragment.mDetached) {
            return;
        }
        fragment.mDetached = true;
        if (fragment.mAdded) {
            if (P(2)) {
                Log.v("FragmentManager", "remove from detach: " + fragment);
            }
            b0 b0Var = this.c;
            synchronized (b0Var.a) {
                b0Var.a.remove(fragment);
            }
            fragment.mAdded = false;
            if (Q(fragment)) {
                this.H = true;
            }
            n0(fragment);
        }
    }

    public final Fragment.SavedState h0(Fragment fragment) {
        a0 a0Var = (a0) this.c.b.get(fragment.mWho);
        if (a0Var != null) {
            Fragment fragment2 = a0Var.c;
            if (fragment2.equals(fragment)) {
                if (fragment2.mState > -1) {
                    return new Fragment.SavedState(a0Var.n());
                }
                return null;
            }
        }
        p0(new IllegalStateException(rr4.k("Fragment ", fragment, " is not currently in the FragmentManager")));
        throw null;
    }

    public final void i(boolean z, Configuration configuration) {
        if (z && (this.x instanceof r4o)) {
            p0(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
            throw null;
        }
        for (Fragment fragment : this.c.f()) {
            if (fragment != null) {
                fragment.performConfigurationChanged(configuration);
                if (z) {
                    fragment.mChildFragmentManager.i(true, configuration);
                }
            }
        }
    }

    public final void i0() {
        synchronized (this.a) {
            try {
                if (this.a.size() == 1) {
                    this.x.d.removeCallbacks(this.Q);
                    this.x.d.post(this.Q);
                    r0();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean j(MenuItem menuItem) {
        if (this.w < 1) {
            return false;
        }
        for (Fragment fragment : this.c.f()) {
            if (fragment != null && fragment.performContextItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public final void j0(Fragment fragment, boolean z) {
        ViewGroup viewGroupL = L(fragment);
        if (viewGroupL == null || !(viewGroupL instanceof FragmentContainerView)) {
            return;
        }
        ((FragmentContainerView) viewGroupL).setDrawDisappearingViewsLast(!z);
    }

    public final boolean k(Menu menu, MenuInflater menuInflater) {
        if (this.w < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z = false;
        for (Fragment fragment : this.c.f()) {
            if (fragment != null && fragment.isMenuVisible() && fragment.performCreateOptionsMenu(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(fragment);
                z = true;
            }
        }
        if (this.e != null) {
            for (int i = 0; i < this.e.size(); i++) {
                Fragment fragment2 = (Fragment) this.e.get(i);
                if (arrayList == null || !arrayList.contains(fragment2)) {
                    fragment2.onDestroyOptionsMenu();
                }
            }
        }
        this.e = arrayList;
        return z;
    }

    public final void k0(l8i l8iVar, ryd rydVar) {
        m7i lifecycle = l8iVar.getLifecycle();
        if (lifecycle.b() == k7i.DESTROYED) {
            return;
        }
        qwd qwdVar = new qwd(this, rydVar, lifecycle);
        twd twdVar = (twd) this.n.put("privacy_preference_request", new twd(lifecycle, rydVar, qwdVar));
        if (twdVar != null) {
            twdVar.a();
        }
        if (P(2)) {
            Log.v("FragmentManager", "Setting FragmentResultListener with key privacy_preference_request lifecycleOwner " + lifecycle + " and listener " + rydVar);
        }
        lifecycle.a(qwdVar);
    }

    public final void l() {
        boolean zIsChangingConfigurations = true;
        this.K = true;
        z(true);
        w();
        jwd jwdVar = this.x;
        boolean z = jwdVar instanceof ol20;
        b0 b0Var = this.c;
        if (z) {
            zIsChangingConfigurations = b0Var.d.g;
        } else {
            Context context = jwdVar.c;
            if (context instanceof Activity) {
                zIsChangingConfigurations = true ^ ((Activity) context).isChangingConfigurations();
            }
        }
        if (zIsChangingConfigurations) {
            Iterator it = this.l.values().iterator();
            while (it.hasNext()) {
                Iterator it2 = ((BackStackState) it.next()).b.iterator();
                while (it2.hasNext()) {
                    b0Var.d.D6((String) it2.next(), false);
                }
            }
        }
        u(-1);
        Object obj = this.x;
        if (obj instanceof w7o) {
            ((w7o) obj).removeOnTrimMemoryListener(this.s);
        }
        Object obj2 = this.x;
        if (obj2 instanceof r4o) {
            ((r4o) obj2).removeOnConfigurationChangedListener(this.r);
        }
        Object obj3 = this.x;
        if (obj3 instanceof v5o) {
            ((v5o) obj3).removeOnMultiWindowModeChangedListener(this.t);
        }
        Object obj4 = this.x;
        if (obj4 instanceof c6o) {
            ((c6o) obj4).removeOnPictureInPictureModeChangedListener(this.u);
        }
        Object obj5 = this.x;
        if ((obj5 instanceof kzk) && this.z == null) {
            ((kzk) obj5).removeMenuProvider(this.v);
        }
        this.x = null;
        this.y = null;
        this.z = null;
        if (this.g != null) {
            this.j.e();
            this.g = null;
        }
        ek ekVar = this.D;
        if (ekVar != null) {
            ekVar.b();
            this.E.b();
            this.F.b();
        }
    }

    public final void l0(Fragment fragment, k7i k7iVar) {
        if (fragment.equals(this.c.b(fragment.mWho)) && (fragment.mHost == null || fragment.mFragmentManager == this)) {
            fragment.mMaxState = k7iVar;
        } else {
            ea20.i("Fragment ", fragment, " is not an active fragment of FragmentManager ", this);
        }
    }

    public final void m(boolean z) {
        if (z && (this.x instanceof w7o)) {
            p0(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
            throw null;
        }
        for (Fragment fragment : this.c.f()) {
            if (fragment != null) {
                fragment.performLowMemory();
                if (z) {
                    fragment.mChildFragmentManager.m(true);
                }
            }
        }
    }

    public final void m0(Fragment fragment) {
        if (fragment != null) {
            if (!fragment.equals(this.c.b(fragment.mWho)) || (fragment.mHost != null && fragment.mFragmentManager != this)) {
                ea20.i("Fragment ", fragment, " is not an active fragment of FragmentManager ", this);
                return;
            }
        }
        Fragment fragment2 = this.A;
        this.A = fragment;
        r(fragment2);
        r(this.A);
    }

    public final void n(boolean z, boolean z2) {
        if (z2 && (this.x instanceof v5o)) {
            p0(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
            throw null;
        }
        for (Fragment fragment : this.c.f()) {
            if (fragment != null) {
                fragment.performMultiWindowModeChanged(z);
                if (z2) {
                    fragment.mChildFragmentManager.n(z, true);
                }
            }
        }
    }

    public final void n0(Fragment fragment) {
        ViewGroup viewGroupL = L(fragment);
        if (viewGroupL != null) {
            if (fragment.getPopExitAnim() + fragment.getPopEnterAnim() + fragment.getExitAnim() + fragment.getEnterAnim() > 0) {
                if (viewGroupL.getTag(R.id.visible_removing_fragment_view_tag) == null) {
                    viewGroupL.setTag(R.id.visible_removing_fragment_view_tag, fragment);
                }
                ((Fragment) viewGroupL.getTag(R.id.visible_removing_fragment_view_tag)).setPopDirection(fragment.getPopDirection());
            }
        }
    }

    public final void o() {
        for (Fragment fragment : this.c.e()) {
            if (fragment != null) {
                fragment.onHiddenChanged(fragment.isHidden());
                fragment.mChildFragmentManager.o();
            }
        }
    }

    public final boolean p(MenuItem menuItem) {
        if (this.w < 1) {
            return false;
        }
        for (Fragment fragment : this.c.f()) {
            if (fragment != null && fragment.performOptionsItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public final void p0(RuntimeException runtimeException) {
        Log.e("FragmentManager", runtimeException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new ufj());
        jwd jwdVar = this.x;
        if (jwdVar == null) {
            try {
                v("  ", null, printWriter, new String[0]);
                throw runtimeException;
            } catch (Exception e) {
                Log.e("FragmentManager", "Failed dumping state", e);
                throw runtimeException;
            }
        }
        try {
            ((p) jwdVar).f.dump("  ", null, printWriter, new String[0]);
            throw runtimeException;
        } catch (Exception e2) {
            Log.e("FragmentManager", "Failed dumping state", e2);
            throw runtimeException;
        }
    }

    public final void q(Menu menu) {
        if (this.w < 1) {
            return;
        }
        for (Fragment fragment : this.c.f()) {
            if (fragment != null) {
                fragment.performOptionsMenuClosed(menu);
            }
        }
    }

    public final void q0(swd swdVar) {
        fzq fzqVar = this.p;
        fzqVar.getClass();
        swdVar.getClass();
        synchronized (((CopyOnWriteArrayList) fzqVar.d)) {
            try {
                int size = ((CopyOnWriteArrayList) fzqVar.d).size();
                for (int i = 0; i < size; i++) {
                    if (((kwd) ((CopyOnWriteArrayList) fzqVar.d).get(i)).a == swdVar) {
                        ((CopyOnWriteArrayList) fzqVar.d).remove(i);
                        break;
                    }
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void r(Fragment fragment) {
        if (fragment != null) {
            if (fragment.equals(this.c.b(fragment.mWho))) {
                fragment.performPrimaryNavigationFragmentChanged();
            }
        }
    }

    public final void r0() {
        synchronized (this.a) {
            try {
                if (!this.a.isEmpty()) {
                    this.j.f(true);
                    if (P(3)) {
                        Log.d("FragmentManager", "FragmentManager " + this + " enabling OnBackPressedCallback, caused by non-empty pending actions");
                    }
                    return;
                }
                boolean z = K() > 0 && S(this.z);
                if (P(3)) {
                    Log.d("FragmentManager", "OnBackPressedCallback for FragmentManager " + this + " enabled state is " + z);
                }
                this.j.f(z);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void s(boolean z, boolean z2) {
        if (z2 && (this.x instanceof c6o)) {
            p0(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
            throw null;
        }
        for (Fragment fragment : this.c.f()) {
            if (fragment != null) {
                fragment.performPictureInPictureModeChanged(z);
                if (z2) {
                    fragment.mChildFragmentManager.s(z, true);
                }
            }
        }
    }

    public final boolean t(Menu menu) {
        boolean z = false;
        if (this.w < 1) {
            return false;
        }
        for (Fragment fragment : this.c.f()) {
            if (fragment != null && fragment.isMenuVisible() && fragment.performPrepareOptionsMenu(menu)) {
                z = true;
            }
        }
        return z;
    }

    public final String toString() {
        StringBuilder sbR = defpackage.u.r(128, "FragmentManager{");
        sbR.append(Integer.toHexString(System.identityHashCode(this)));
        sbR.append(" in ");
        Fragment fragment = this.z;
        if (fragment != null) {
            sbR.append(fragment.getClass().getSimpleName());
            sbR.append("{");
            sbR.append(Integer.toHexString(System.identityHashCode(this.z)));
            sbR.append("}");
        } else {
            jwd jwdVar = this.x;
            if (jwdVar != null) {
                sbR.append(jwdVar.getClass().getSimpleName());
                sbR.append("{");
                sbR.append(Integer.toHexString(System.identityHashCode(this.x)));
                sbR.append("}");
            } else {
                sbR.append("null");
            }
        }
        sbR.append("}}");
        return sbR.toString();
    }

    public final void u(int i) {
        try {
            this.b = true;
            for (a0 a0Var : this.c.b.values()) {
                if (a0Var != null) {
                    a0Var.e = i;
                }
            }
            U(i, false);
            Iterator it = e().iterator();
            while (it.hasNext()) {
                ((g) it.next()).i();
            }
            this.b = false;
            z(true);
        } catch (Throwable th) {
            this.b = false;
            throw th;
        }
    }

    public final void v(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        String strM = d6e.m(str, "    ");
        b0 b0Var = this.c;
        ArrayList arrayList = b0Var.a;
        String strM2 = d6e.m(str, "    ");
        HashMap map = b0Var.b;
        if (!map.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (a0 a0Var : map.values()) {
                printWriter.print(str);
                if (a0Var != null) {
                    Fragment fragment = a0Var.c;
                    printWriter.println(fragment);
                    fragment.dump(strM2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size2 = arrayList.size();
        if (size2 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i = 0; i < size2; i++) {
                Fragment fragment2 = (Fragment) arrayList.get(i);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.println(fragment2.toString());
            }
        }
        ArrayList arrayList2 = this.e;
        if (arrayList2 != null && (size = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i2 = 0; i2 < size; i2++) {
                Fragment fragment3 = (Fragment) this.e.get(i2);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(fragment3.toString());
            }
        }
        int size3 = this.d.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i3 = 0; i3 < size3; i3++) {
                a aVar = (a) this.d.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(aVar.toString());
                aVar.k(strM, printWriter, true);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.k.get());
        synchronized (this.a) {
            try {
                int size4 = this.a.size();
                if (size4 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i4 = 0; i4 < size4; i4++) {
                        Object obj = (vwd) this.a.get(i4);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i4);
                        printWriter.print(": ");
                        printWriter.println(obj);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.x);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.y);
        if (this.z != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.z);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.w);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.I);
        printWriter.print(" mStopped=");
        printWriter.print(this.J);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.K);
        if (this.H) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.H);
        }
    }

    public final void w() {
        Iterator it = e().iterator();
        while (it.hasNext()) {
            ((g) it.next()).i();
        }
    }

    public final void x(vwd vwdVar, boolean z) {
        if (!z) {
            if (this.x == null) {
                if (this.K) {
                    k530.f("FragmentManager has been destroyed");
                    return;
                } else {
                    k530.f("FragmentManager has not been attached to a host.");
                    return;
                }
            }
            if (T()) {
                k530.f("Can not perform this action after onSaveInstanceState");
                return;
            }
        }
        synchronized (this.a) {
            try {
                if (this.x == null) {
                    if (!z) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.a.add(vwdVar);
                    i0();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void y(boolean z) {
        if (this.b) {
            k530.f("FragmentManager is already executing transactions");
            return;
        }
        if (this.x == null) {
            if (this.K) {
                k530.f("FragmentManager has been destroyed");
                return;
            } else {
                k530.f("FragmentManager has not been attached to a host.");
                return;
            }
        }
        if (Looper.myLooper() != this.x.d.getLooper()) {
            k530.f("Must be called from main thread of fragment host");
            return;
        }
        if (!z && T()) {
            k530.f("Can not perform this action after onSaveInstanceState");
        } else if (this.M == null) {
            this.M = new ArrayList();
            this.N = new ArrayList();
        }
    }

    public final boolean z(boolean z) {
        boolean zA;
        ArrayList arrayList;
        a aVar;
        y(z);
        if (!this.i && (aVar = this.h) != null) {
            aVar.s = false;
            aVar.f();
            if (P(3)) {
                Log.d("FragmentManager", "Reversing mTransitioningOp " + this.h + " as part of execPendingActions for actions " + this.a);
            }
            this.h.h(false, false);
            this.a.add(0, this.h);
            Iterator it = this.h.a.iterator();
            while (it.hasNext()) {
                Fragment fragment = ((mzd) it.next()).b;
                if (fragment != null) {
                    fragment.mTransitioning = false;
                }
            }
            this.h = null;
        }
        boolean z2 = false;
        while (true) {
            ArrayList arrayList2 = this.M;
            ArrayList arrayList3 = this.N;
            synchronized (this.a) {
                if (this.a.isEmpty()) {
                    zA = false;
                } else {
                    try {
                        int size = this.a.size();
                        int i = 0;
                        zA = false;
                        while (true) {
                            arrayList = this.a;
                            if (i >= size) {
                                break;
                            }
                            zA |= ((vwd) arrayList.get(i)).a(arrayList2, arrayList3);
                            i++;
                            throw th;
                        }
                        arrayList.clear();
                        this.x.d.removeCallbacks(this.Q);
                    } catch (Throwable th) {
                        this.a.clear();
                        this.x.d.removeCallbacks(this.Q);
                        throw th;
                    }
                }
            }
            if (!zA) {
                break;
            }
            this.b = true;
            try {
                e0(this.M, this.N);
                d();
                z2 = true;
            } catch (Throwable th2) {
                d();
                throw th2;
            }
        }
        r0();
        if (this.L) {
            this.L = false;
            for (a0 a0Var : this.c.d()) {
                Fragment fragment2 = a0Var.c;
                if (fragment2.mDeferStart) {
                    if (this.b) {
                        this.L = true;
                    } else {
                        fragment2.mDeferStart = false;
                        a0Var.k();
                    }
                }
            }
        }
        this.c.b.values().removeAll(Collections.singleton(null));
        return z2;
    }
}
