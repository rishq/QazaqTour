package defpackage;

import android.util.Log;
import androidx.fragment.app.DialogFragment;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class el5 implements f8i {
    public final /* synthetic */ byte b;
    public final Object c;

    public el5(hz0 hz0Var) {
        this.b = (byte) 3;
        hz0Var.getClass();
        this.c = hz0Var;
    }

    @Override // defpackage.f8i
    public final void z4(l8i l8iVar, j7i j7iVar) {
        int iNextIndex;
        byte b = this.b;
        Object obj = this.c;
        Object obj2 = null;
        switch (b) {
            case 0:
                new HashMap();
                che[] cheVarArr = (che[]) obj;
                if (cheVarArr.length > 0) {
                    che cheVar = cheVarArr[0];
                    throw null;
                }
                if (cheVarArr.length <= 0) {
                    return;
                }
                che cheVar2 = cheVarArr[0];
                throw null;
            case 1:
                hd9 hd9Var = (hd9) obj;
                int i = gd9.a[j7iVar.ordinal()];
                if (i == 1) {
                    DialogFragment dialogFragment = (DialogFragment) l8iVar;
                    Iterable iterable = (Iterable) hd9Var.b().e.b.getValue();
                    if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                        Iterator it = iterable.iterator();
                        while (it.hasNext()) {
                            if (((nml) it.next()).g.equals(dialogFragment.getTag())) {
                                return;
                            }
                        }
                    }
                    dialogFragment.T();
                    return;
                }
                if (i == 2) {
                    DialogFragment dialogFragment2 = (DialogFragment) l8iVar;
                    for (Object obj3 : (Iterable) hd9Var.b().f.b.getValue()) {
                        if (((nml) obj3).g.equals(dialogFragment2.getTag())) {
                            obj2 = obj3;
                        }
                    }
                    nml nmlVar = (nml) obj2;
                    if (nmlVar != null) {
                        hd9Var.b().b(nmlVar);
                        return;
                    }
                    return;
                }
                if (i != 3) {
                    if (i != 4) {
                        return;
                    }
                    DialogFragment dialogFragment3 = (DialogFragment) l8iVar;
                    for (Object obj4 : (Iterable) hd9Var.b().f.b.getValue()) {
                        if (((nml) obj4).g.equals(dialogFragment3.getTag())) {
                            obj2 = obj4;
                        }
                    }
                    nml nmlVar2 = (nml) obj2;
                    if (nmlVar2 != null) {
                        hd9Var.b().b(nmlVar2);
                    }
                    dialogFragment3.getLifecycle().c(this);
                    return;
                }
                DialogFragment dialogFragment4 = (DialogFragment) l8iVar;
                if (dialogFragment4.Y().isShowing()) {
                    return;
                }
                List list = (List) hd9Var.b().e.b.getValue();
                ListIterator listIterator = list.listIterator(list.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        iNextIndex = -1;
                    } else if (((nml) listIterator.previous()).g.equals(dialogFragment4.getTag())) {
                        iNextIndex = listIterator.nextIndex();
                    }
                }
                nml nmlVar3 = (nml) CollectionsKt.W(iNextIndex, list);
                if (!Intrinsics.f(CollectionsKt.f0(list), nmlVar3)) {
                    Log.i("DialogFragmentNavigator", "Dialog " + dialogFragment4 + " was dismissed while it was not the top of the back stack, popping all dialogs above this dismissed dialog");
                }
                if (nmlVar3 != null) {
                    hd9Var.l(iNextIndex, nmlVar3, false);
                    return;
                }
                return;
            case 2:
                ((yyd) obj).b(false);
                return;
            case 3:
                if (j7iVar == j7i.ON_STOP) {
                    ((hz0) obj).b(new ky2((byte) 0));
                    return;
                }
                return;
            default:
                if (j7iVar == j7i.ON_DESTROY) {
                    uj20 uj20Var = (uj20) obj;
                    uj20Var.a = null;
                    uj20Var.b = null;
                    return;
                }
                return;
        }
    }

    public /* synthetic */ el5(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }
}
