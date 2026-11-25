package androidx.fragment.app;

import android.util.Log;
import ch.qos.logback.core.joran.action.ActionConst;
import defpackage.b31;
import defpackage.hzd;
import defpackage.i1f;
import defpackage.jwd;
import defpackage.k530;
import defpackage.k7i;
import defpackage.mzd;
import defpackage.ufj;
import defpackage.vwd;
import io.ktor.sse.ServerSentEventKt;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class a implements vwd {
    public final ArrayList a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public boolean g;
    public boolean h;
    public String i;
    public int j;
    public CharSequence k;
    public int l;
    public CharSequence m;
    public ArrayList n;
    public ArrayList o;
    public boolean p;
    public ArrayList q;
    public final y r;
    public boolean s;
    public int t;
    public boolean u;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(a aVar) {
        this();
        aVar.r.M();
        jwd jwdVar = aVar.r.x;
        if (jwdVar != null) {
            jwdVar.c.getClassLoader();
        }
        for (mzd mzdVar : aVar.a) {
            ArrayList arrayList = this.a;
            mzd mzdVar2 = new mzd();
            mzdVar2.a = mzdVar.a;
            mzdVar2.b = mzdVar.b;
            mzdVar2.c = mzdVar.c;
            mzdVar2.d = mzdVar.d;
            mzdVar2.e = mzdVar.e;
            mzdVar2.f = mzdVar.f;
            mzdVar2.g = mzdVar.g;
            mzdVar2.h = mzdVar.h;
            mzdVar2.i = mzdVar.i;
            arrayList.add(mzdVar2);
        }
        this.b = aVar.b;
        this.c = aVar.c;
        this.d = aVar.d;
        this.e = aVar.e;
        this.f = aVar.f;
        this.g = aVar.g;
        this.h = aVar.h;
        this.i = aVar.i;
        this.l = aVar.l;
        this.m = aVar.m;
        this.j = aVar.j;
        this.k = aVar.k;
        if (aVar.n != null) {
            ArrayList arrayList2 = new ArrayList();
            this.n = arrayList2;
            arrayList2.addAll(aVar.n);
        }
        if (aVar.o != null) {
            ArrayList arrayList3 = new ArrayList();
            this.o = arrayList3;
            arrayList3.addAll(aVar.o);
        }
        this.p = aVar.p;
        this.t = -1;
        this.u = false;
        this.r = aVar.r;
        this.s = aVar.s;
        this.t = aVar.t;
        this.u = aVar.u;
    }

    @Override // defpackage.vwd
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        if (y.P(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.g) {
            return true;
        }
        this.r.d.add(this);
        return true;
    }

    public final void b(FragmentContainerView fragmentContainerView, Fragment fragment, String str) {
        fragment.mContainer = fragmentContainerView;
        fragment.mInDynamicContainer = true;
        j(fragmentContainerView.getId(), fragment, str, 1);
    }

    public final void c(mzd mzdVar) {
        this.a.add(mzdVar);
        mzdVar.d = this.b;
        mzdVar.e = this.c;
        mzdVar.f = this.d;
        mzdVar.g = this.e;
    }

    public final void d(String str) {
        if (!this.h) {
            k530.f("This FragmentTransaction is not allowed to be added to the back stack.");
        } else {
            this.g = true;
            this.i = str;
        }
    }

    public final void e(int i) {
        if (this.g) {
            if (y.P(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i);
            }
            ArrayList arrayList = this.a;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                mzd mzdVar = (mzd) arrayList.get(i2);
                Fragment fragment = mzdVar.b;
                if (fragment != null) {
                    fragment.mBackStackNesting += i;
                    if (y.P(2)) {
                        Log.v("FragmentManager", "Bump nesting of " + mzdVar.b + " to " + mzdVar.b.mBackStackNesting);
                    }
                }
            }
        }
    }

    public final void f() {
        ArrayList arrayList = this.a;
        int size = arrayList.size() - 1;
        while (size >= 0) {
            mzd mzdVar = (mzd) arrayList.get(size);
            if (mzdVar.c) {
                if (mzdVar.a == 8) {
                    mzdVar.c = false;
                    arrayList.remove(size - 1);
                    size--;
                } else {
                    int i = mzdVar.b.mContainerId;
                    mzdVar.a = 2;
                    mzdVar.c = false;
                    for (int i2 = size - 1; i2 >= 0; i2--) {
                        mzd mzdVar2 = (mzd) arrayList.get(i2);
                        if (mzdVar2.c && mzdVar2.b.mContainerId == i) {
                            arrayList.remove(i2);
                            size--;
                        }
                    }
                }
            }
            size--;
        }
    }

    public final int g() {
        return h(false, true);
    }

    public final int h(boolean z, boolean z2) {
        if (this.s) {
            k530.f("commit already called");
            return 0;
        }
        if (y.P(2)) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new ufj());
            k("  ", printWriter, true);
            printWriter.close();
        }
        this.s = true;
        boolean z3 = this.g;
        y yVar = this.r;
        if (z3) {
            this.t = yVar.k.getAndIncrement();
        } else {
            this.t = -1;
        }
        if (z2) {
            yVar.x(this, z);
        }
        return this.t;
    }

    public final void i() {
        if (this.g) {
            k530.f("This transaction is already being added to the back stack");
        } else {
            this.h = false;
            this.r.A(this, false);
        }
    }

    public final void j(int i, Fragment fragment, String str, int i2) {
        String str2 = fragment.mPreviousWho;
        if (str2 != null) {
            hzd.d(fragment, str2);
        }
        Class<?> cls = fragment.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            b31.h("Fragment ", cls.getCanonicalName(), " must be a public static class to be  properly recreated from instance state.");
            return;
        }
        if (str != null) {
            String str3 = fragment.mTag;
            if (str3 != null && !str.equals(str3)) {
                StringBuilder sb = new StringBuilder("Can't change tag of fragment ");
                sb.append(fragment);
                sb.append(": was ");
                k530.f(defpackage.u.q(sb, fragment.mTag, " now ", str));
                return;
            }
            fragment.mTag = str;
        }
        if (i != 0) {
            if (i == -1) {
                throw new IllegalArgumentException("Can't add fragment " + fragment + " with tag " + str + " to container view with no id");
            }
            int i3 = fragment.mFragmentId;
            if (i3 != 0 && i3 != i) {
                StringBuilder sb2 = new StringBuilder("Can't change container ID of fragment ");
                sb2.append(fragment);
                int i4 = fragment.mFragmentId;
                sb2.append(": was ");
                sb2.append(i4);
                sb2.append(" now ");
                sb2.append(i);
                throw new IllegalStateException(sb2.toString());
            }
            fragment.mFragmentId = i;
            fragment.mContainerId = i;
        }
        c(new mzd(fragment, i2));
        fragment.mFragmentManager = this.r;
    }

    public final void k(String str, PrintWriter printWriter, boolean z) {
        String str2;
        if (z) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.i);
            printWriter.print(" mIndex=");
            printWriter.print(this.t);
            printWriter.print(" mCommitted=");
            printWriter.println(this.s);
            if (this.f != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f));
            }
            if (this.b != 0 || this.c != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.b));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.c));
            }
            if (this.d != 0 || this.e != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.d));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.e));
            }
            if (this.j != 0 || this.k != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.j));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.k);
            }
            if (this.l != 0 || this.m != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.l));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.m);
            }
        }
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            mzd mzdVar = (mzd) arrayList.get(i);
            switch (mzdVar.a) {
                case 0:
                    str2 = ActionConst.NULL;
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case 6:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + mzdVar.a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(ServerSentEventKt.SPACE);
            printWriter.println(mzdVar.b);
            if (z) {
                if (mzdVar.d != 0 || mzdVar.e != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(mzdVar.d));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(mzdVar.e));
                }
                if (mzdVar.f != 0 || mzdVar.g != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(mzdVar.f));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(mzdVar.g));
                }
            }
        }
    }

    public final a l(Fragment fragment) {
        y yVar = fragment.mFragmentManager;
        if (yVar == null || yVar == this.r) {
            c(new mzd(fragment, 4));
            return this;
        }
        b31.f(fragment, "Cannot hide Fragment attached to a different FragmentManager. Fragment ");
        return null;
    }

    public final a m(Fragment fragment) {
        y yVar = fragment.mFragmentManager;
        if (yVar == null || yVar == this.r) {
            c(new mzd(fragment, 3));
            return this;
        }
        b31.f(fragment, "Cannot remove Fragment attached to a different FragmentManager. Fragment ");
        return null;
    }

    public final void n(int i, Fragment fragment, String str) {
        if (i != 0) {
            j(i, fragment, str, 2);
        } else {
            k530.l("Must use non-zero containerViewId");
        }
    }

    public final void o(int i, int i2, int i3, int i4) {
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
    }

    public final a p(Fragment fragment, k7i k7iVar) {
        y yVar = fragment.mFragmentManager;
        y yVar2 = this.r;
        if (yVar != yVar2) {
            i1f.i(yVar2, "Cannot setMaxLifecycle for Fragment not attached to FragmentManager ");
            return null;
        }
        if (k7iVar == k7i.INITIALIZED && fragment.mState > -1) {
            i1f.w("Cannot set maximum Lifecycle to ", k7iVar, " after the Fragment has been created");
            return null;
        }
        if (k7iVar == k7i.DESTROYED) {
            i1f.w("Cannot set maximum Lifecycle to ", k7iVar, ". Use remove() to remove the fragment from the FragmentManager and trigger its destruction.");
            return null;
        }
        mzd mzdVar = new mzd();
        mzdVar.a = 10;
        mzdVar.b = fragment;
        mzdVar.c = false;
        mzdVar.h = fragment.mMaxState;
        mzdVar.i = k7iVar;
        c(mzdVar);
        return this;
    }

    public final a q(Fragment fragment) {
        y yVar = fragment.mFragmentManager;
        if (yVar == null || yVar == this.r) {
            c(new mzd(fragment, 8));
            return this;
        }
        b31.f(fragment, "Cannot setPrimaryNavigation for Fragment attached to a different FragmentManager. Fragment ");
        return null;
    }

    public final a r(Fragment fragment) {
        y yVar = fragment.mFragmentManager;
        if (yVar == null || yVar == this.r) {
            c(new mzd(fragment, 5));
            return this;
        }
        b31.f(fragment, "Cannot show Fragment attached to a different FragmentManager. Fragment ");
        return null;
    }

    public final String toString() {
        StringBuilder sbR = defpackage.u.r(128, "BackStackEntry{");
        sbR.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.t >= 0) {
            sbR.append(" #");
            sbR.append(this.t);
        }
        if (this.i != null) {
            sbR.append(ServerSentEventKt.SPACE);
            sbR.append(this.i);
        }
        sbR.append("}");
        return sbR.toString();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(y yVar) {
        this();
        yVar.M();
        jwd jwdVar = yVar.x;
        if (jwdVar != null) {
            jwdVar.c.getClassLoader();
        }
        this.t = -1;
        this.u = false;
        this.r = yVar;
    }

    public a() {
        this.a = new ArrayList();
        this.h = true;
        this.p = false;
    }
}
