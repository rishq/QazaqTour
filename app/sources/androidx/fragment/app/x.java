package androidx.fragment.app;

import android.os.Bundle;
import defpackage.k530;
import defpackage.mzd;
import defpackage.rr4;
import defpackage.vwd;
import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class x implements vwd {
    public final /* synthetic */ byte a;
    public final String b;
    public final /* synthetic */ y c;

    public /* synthetic */ x(y yVar, String str, byte b) {
        this.a = b;
        this.c = yVar;
        this.b = str;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00b3  */
    @Override // defpackage.vwd
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) throws Throwable {
        int i;
        int i2;
        byte b = this.a;
        Throwable th = null;
        String str = this.b;
        y yVar = this.c;
        boolean z = false;
        switch (b) {
            case 0:
                BackStackState backStackState = (BackStackState) yVar.l.remove(str);
                if (backStackState != null) {
                    HashMap map = new HashMap();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        a aVar = (a) it.next();
                        if (aVar.u) {
                            Iterator it2 = aVar.a.iterator();
                            while (it2.hasNext()) {
                                Fragment fragment = ((mzd) it2.next()).b;
                                if (fragment != null) {
                                    map.put(fragment.mWho, fragment);
                                }
                            }
                        }
                    }
                    ArrayList<String> arrayList3 = backStackState.b;
                    HashMap map2 = new HashMap(arrayList3.size());
                    for (String str2 : arrayList3) {
                        Fragment fragment2 = (Fragment) map.get(str2);
                        if (fragment2 != null) {
                            map2.put(fragment2.mWho, fragment2);
                        } else {
                            Bundle bundleI = yVar.c.i(null, str2);
                            if (bundleI != null) {
                                ClassLoader classLoader = yVar.x.c.getClassLoader();
                                Fragment fragmentA = ((FragmentState) bundleI.getParcelable("state")).a(yVar.M(), classLoader);
                                fragmentA.mSavedFragmentState = bundleI;
                                if (bundleI.getBundle("savedInstanceState") == null) {
                                    fragmentA.mSavedFragmentState.putBundle("savedInstanceState", new Bundle());
                                }
                                Bundle bundle = bundleI.getBundle("arguments");
                                if (bundle != null) {
                                    bundle.setClassLoader(classLoader);
                                }
                                fragmentA.setArguments(bundle);
                                map2.put(fragmentA.mWho, fragmentA);
                            }
                        }
                    }
                    ArrayList arrayList4 = new ArrayList();
                    for (BackStackRecordState backStackRecordState : backStackState.c) {
                        ArrayList arrayList5 = backStackRecordState.c;
                        a aVar2 = new a(yVar);
                        backStackRecordState.a(aVar2);
                        for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                            String str3 = (String) arrayList5.get(i3);
                            if (str3 != null) {
                                Fragment fragment3 = (Fragment) map2.get(str3);
                                if (fragment3 != null) {
                                    ((mzd) aVar2.a.get(i3)).b = fragment3;
                                } else {
                                    k530.f(rr4.r(new StringBuilder("Restoring FragmentTransaction "), backStackRecordState.g, " failed due to missing saved state for Fragment (", str3, ")"));
                                }
                            }
                        }
                        arrayList4.add(aVar2);
                    }
                    Iterator it3 = arrayList4.iterator();
                    while (it3.hasNext()) {
                        ((a) it3.next()).a(arrayList, arrayList2);
                        z = true;
                    }
                }
                return z;
            default:
                int iC = yVar.C(-1, str, true);
                if (iC < 0) {
                    return false;
                }
                for (int i4 = iC; i4 < yVar.d.size(); i4++) {
                    a aVar3 = (a) yVar.d.get(i4);
                    if (!aVar3.p) {
                        yVar.p0(new IllegalArgumentException("saveBackStack(\"" + str + "\") included FragmentTransactions must use setReorderingAllowed(true) to ensure that the back stack can be restored as an atomic operation. Found " + aVar3 + " that did not use setReorderingAllowed(true)."));
                        throw null;
                    }
                }
                HashSet hashSet = new HashSet();
                int i5 = iC;
                while (i5 < yVar.d.size()) {
                    a aVar4 = (a) yVar.d.get(i5);
                    HashSet hashSet2 = new HashSet();
                    HashSet hashSet3 = new HashSet();
                    for (mzd mzdVar : aVar4.a) {
                        Fragment fragment4 = mzdVar.b;
                        if (fragment4 != null) {
                            Throwable th2 = th;
                            if (mzdVar.c) {
                                int i6 = mzdVar.a;
                                i = i5;
                                if (i6 == 1 || i6 == 2 || i6 == 8) {
                                }
                                i2 = mzdVar.a;
                                if (i2 != 1 || i2 == 2) {
                                    hashSet3.add(fragment4);
                                }
                                i5 = i;
                                th = th2;
                            } else {
                                i = i5;
                            }
                            hashSet.add(fragment4);
                            hashSet2.add(fragment4);
                            i2 = mzdVar.a;
                            if (i2 != 1) {
                                hashSet3.add(fragment4);
                            } else {
                                hashSet3.add(fragment4);
                            }
                            i5 = i;
                            th = th2;
                        }
                    }
                    Throwable th3 = th;
                    int i7 = i5;
                    hashSet2.removeAll(hashSet3);
                    if (!hashSet2.isEmpty()) {
                        StringBuilder sbU = defpackage.u.u("saveBackStack(\"", str, "\") must be self contained and not reference fragments from non-saved FragmentTransactions. Found reference to fragment");
                        sbU.append(hashSet2.size() == 1 ? ServerSentEventKt.SPACE + hashSet2.iterator().next() : "s " + hashSet2);
                        sbU.append(" in ");
                        sbU.append(aVar4);
                        sbU.append(" that were previously added to the FragmentManager through a separate FragmentTransaction.");
                        yVar.p0(new IllegalArgumentException(sbU.toString()));
                        throw th3;
                    }
                    i5 = i7 + 1;
                    th = th3;
                }
                Throwable th4 = th;
                ArrayDeque arrayDeque = new ArrayDeque(hashSet);
                while (!arrayDeque.isEmpty()) {
                    Fragment fragment5 = (Fragment) arrayDeque.removeFirst();
                    if (fragment5.mRetainInstance) {
                        StringBuilder sbU2 = defpackage.u.u("saveBackStack(\"", str, "\") must not contain retained fragments. Found ");
                        sbU2.append(hashSet.contains(fragment5) ? "direct reference to retained " : "retained child ");
                        sbU2.append("fragment ");
                        sbU2.append(fragment5);
                        yVar.p0(new IllegalArgumentException(sbU2.toString()));
                        throw th4;
                    }
                    for (Fragment fragment6 : fragment5.mChildFragmentManager.c.e()) {
                        if (fragment6 != null) {
                            arrayDeque.addLast(fragment6);
                        }
                    }
                }
                ArrayList arrayList6 = new ArrayList();
                Iterator it4 = hashSet.iterator();
                while (it4.hasNext()) {
                    arrayList6.add(((Fragment) it4.next()).mWho);
                }
                ArrayList arrayList7 = new ArrayList(yVar.d.size() - iC);
                int i8 = iC;
                while (i8 < yVar.d.size()) {
                    arrayList7.add(th4);
                    i8++;
                    th4 = null;
                }
                BackStackState backStackState2 = new BackStackState(arrayList6, arrayList7);
                for (int size = yVar.d.size() - 1; size >= iC; size--) {
                    a aVar5 = (a) yVar.d.remove(size);
                    a aVar6 = new a(aVar5);
                    aVar6.f();
                    arrayList7.set(size - iC, new BackStackRecordState(aVar6));
                    aVar5.u = true;
                    arrayList.add(aVar5);
                    arrayList2.add(Boolean.TRUE);
                }
                yVar.l.put(str, backStackState2);
                return true;
        }
    }
}
