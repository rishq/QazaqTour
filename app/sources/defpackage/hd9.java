package defpackage;

import android.content.Context;
import android.util.Log;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.r;
import androidx.fragment.app.y;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lhd9;", "Lvwl;", "Lfd9;", "navigation-fragment_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@twl("dialog")
public final class hd9 extends vwl {
    public final Context c;
    public final y d;
    public final LinkedHashSet e;
    public final el5 f;
    public final LinkedHashMap g;

    public hd9(Context context, y yVar) {
        context.getClass();
        yVar.getClass();
        this.c = context;
        this.d = yVar;
        this.e = new LinkedHashSet();
        this.f = new el5(this, (byte) 1);
        this.g = new LinkedHashMap();
    }

    @Override // defpackage.vwl
    public final void d(List list, nol nolVar) {
        list.getClass();
        y yVar = this.d;
        if (yVar.T()) {
            Log.i("DialogFragmentNavigator", "Ignoring navigate() call: FragmentManager has already saved its state");
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            nml nmlVar = (nml) it.next();
            k(nmlVar).b0(yVar, nmlVar.g);
            nml nmlVar2 = (nml) CollectionsKt.f0((List) b().e.b.getValue());
            boolean zO = CollectionsKt.O(nmlVar2, (Iterable) b().f.b.getValue());
            b().h(nmlVar);
            if (nmlVar2 != null && !zO) {
                b().b(nmlVar2);
            }
        }
    }

    @Override // defpackage.vwl
    public final void e(sml smlVar) {
        m7i lifecycle;
        this.a = smlVar;
        this.b = true;
        Iterator it = ((List) smlVar.e.b.getValue()).iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            y yVar = this.d;
            if (!zHasNext) {
                yVar.q.add(new txd() { // from class: ed9
                    @Override // defpackage.txd
                    public final void a(y yVar2, Fragment fragment) {
                        yVar2.getClass();
                        hd9 hd9Var = this.b;
                        LinkedHashSet linkedHashSet = hd9Var.e;
                        if (p310.a(linkedHashSet).remove(fragment.getTag())) {
                            fragment.getLifecycle().a(hd9Var.f);
                        }
                        LinkedHashMap linkedHashMap = hd9Var.g;
                        p310.c(linkedHashMap).remove(fragment.getTag());
                    }
                });
                return;
            }
            nml nmlVar = (nml) it.next();
            DialogFragment dialogFragment = (DialogFragment) yVar.F(nmlVar.g);
            if (dialogFragment == null || (lifecycle = dialogFragment.getLifecycle()) == null) {
                this.e.add(nmlVar.g);
            } else {
                lifecycle.a(this.f);
            }
        }
    }

    @Override // defpackage.vwl
    public final void f(nml nmlVar) {
        y yVar = this.d;
        if (yVar.T()) {
            Log.i("DialogFragmentNavigator", "Ignoring onLaunchSingleTop() call: FragmentManager has already saved its state");
            return;
        }
        String str = nmlVar.g;
        DialogFragment dialogFragment = (DialogFragment) this.g.get(str);
        if (dialogFragment == null) {
            Fragment fragmentF = yVar.F(str);
            dialogFragment = fragmentF instanceof DialogFragment ? (DialogFragment) fragmentF : null;
        }
        if (dialogFragment != null) {
            dialogFragment.getLifecycle().c(this.f);
            dialogFragment.T();
        }
        k(nmlVar).b0(yVar, str);
        sml smlVarB = b();
        List list = (List) smlVarB.e.b.getValue();
        ListIterator listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            nml nmlVar2 = (nml) listIterator.previous();
            if (nmlVar2.g.equals(str)) {
                e6x e6xVar = smlVarB.c;
                e6xVar.m(null, nuv.g(nmlVar, nuv.g(nmlVar2, (Set) e6xVar.getValue())));
                smlVarB.c(nmlVar);
                return;
            }
        }
        wg3.r("List contains no element matching the predicate.");
    }

    @Override // defpackage.vwl
    public final void i(nml nmlVar, boolean z) {
        y yVar = this.d;
        if (yVar.T()) {
            Log.i("DialogFragmentNavigator", "Ignoring popBackStack() call: FragmentManager has already saved its state");
            return;
        }
        List list = (List) b().e.b.getValue();
        int iIndexOf = list.indexOf(nmlVar);
        Iterator it = CollectionsKt.v0(list.subList(iIndexOf, list.size())).iterator();
        while (it.hasNext()) {
            Fragment fragmentF = yVar.F(((nml) it.next()).g);
            if (fragmentF != null) {
                ((DialogFragment) fragmentF).T();
            }
        }
        l(iIndexOf, nmlVar, z);
    }

    public final DialogFragment k(nml nmlVar) {
        enl enlVar = nmlVar.c;
        enlVar.getClass();
        fd9 fd9Var = (fd9) enlVar;
        String str = fd9Var.h;
        if (str == null) {
            k530.f("DialogFragment class was not set");
            return null;
        }
        char cCharAt = str.charAt(0);
        Context context = this.c;
        if (cCharAt == '.') {
            str = context.getPackageName() + str;
        }
        r rVarM = this.d.M();
        context.getClassLoader();
        Fragment fragmentA = rVarM.a(str);
        fragmentA.getClass();
        if (DialogFragment.class.isAssignableFrom(fragmentA.getClass())) {
            DialogFragment dialogFragment = (DialogFragment) fragmentA;
            dialogFragment.setArguments(nmlVar.i.b());
            dialogFragment.getLifecycle().a(this.f);
            this.g.put(nmlVar.g, dialogFragment);
            return dialogFragment;
        }
        StringBuilder sb = new StringBuilder("Dialog destination ");
        String str2 = fd9Var.h;
        if (str2 != null) {
            wg3.l(u.p(sb, str2, " is not an instance of DialogFragment"));
            return null;
        }
        k530.f("DialogFragment class was not set");
        return null;
    }

    public final void l(int i, nml nmlVar, boolean z) {
        nml nmlVar2 = (nml) CollectionsKt.W(i - 1, (List) b().e.b.getValue());
        boolean zO = CollectionsKt.O(nmlVar2, (Iterable) b().f.b.getValue());
        b().e(nmlVar, z);
        if (nmlVar2 == null || zO) {
            return;
        }
        b().b(nmlVar2);
    }
}
