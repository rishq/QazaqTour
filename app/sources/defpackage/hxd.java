package defpackage;

import android.util.Log;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class hxd implements uwd {
    public final /* synthetic */ sml a;
    public final /* synthetic */ fxd b;

    public hxd(sml smlVar, fxd fxdVar) {
        this.a = smlVar;
        this.b = fxdVar;
    }

    @Override // defpackage.uwd
    public final void a(Fragment fragment, boolean z) {
        Object obj;
        Object objPrevious;
        fxd fxdVar = this.b;
        ArrayList arrayList = fxdVar.g;
        fragment.getClass();
        sml smlVar = this.a;
        ArrayList arrayListS0 = CollectionsKt.s0((Collection) smlVar.e.b.getValue(), (Iterable) smlVar.f.b.getValue());
        ListIterator listIterator = arrayListS0.listIterator(arrayListS0.size());
        do {
            obj = null;
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (!((nml) objPrevious).g.equals(fragment.getTag()));
        nml nmlVar = (nml) objPrevious;
        boolean z2 = z && arrayList.isEmpty() && fragment.isRemoving();
        for (Object obj2 : arrayList) {
            if (Intrinsics.f(((Pair) obj2).b, fragment.getTag())) {
                obj = obj2;
                break;
            }
        }
        Pair pair = (Pair) obj;
        if (pair != null) {
            arrayList.remove(pair);
        }
        if (!z2 && fxd.n()) {
            Log.v("FragmentNavigator", "OnBackStackChangedCommitted for fragment " + fragment + " associated with entry " + nmlVar);
        }
        boolean z3 = pair != null && ((Boolean) pair.c).booleanValue();
        if (!z && !z3 && nmlVar == null) {
            wg3.l(rr4.k("The fragment ", fragment, " is unknown to the FragmentNavigator. Please use the navigate() function to add fragments to the FragmentNavigator managed FragmentManager."));
            return;
        }
        if (nmlVar != null) {
            fxdVar.l(fragment, nmlVar, smlVar);
            if (z2) {
                if (fxd.n()) {
                    Log.v("FragmentNavigator", "OnBackStackChangedCommitted for fragment " + fragment + " popping associated entry " + nmlVar + " via system back");
                }
                smlVar.e(nmlVar, false);
            }
        }
    }

    @Override // defpackage.uwd
    public final void b(Fragment fragment, boolean z) {
        Object objPrevious;
        fragment.getClass();
        if (z) {
            sml smlVar = this.a;
            List list = (List) smlVar.e.b.getValue();
            ListIterator listIterator = list.listIterator(list.size());
            do {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
            } while (!((nml) objPrevious).g.equals(fragment.getTag()));
            nml nmlVar = (nml) objPrevious;
            if (fxd.n()) {
                Log.v("FragmentNavigator", "OnBackStackChangedStarted for fragment " + fragment + " associated with entry " + nmlVar);
            }
            if (nmlVar != null) {
                smlVar.f(nmlVar);
            }
        }
    }

    @Override // defpackage.uwd
    public final void onBackStackChanged() {
    }
}
