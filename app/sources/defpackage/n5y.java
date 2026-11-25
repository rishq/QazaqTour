package defpackage;

import com.qazaqtour.qazaqtour.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 n5y[], still in use, count: 1, list:
  (r0v1 n5y[]) from 0x003e: CONSTRUCTOR (r0v1 n5y[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:63) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class n5y {
    BaseMap(new bpy(R.string.map_layer_menu_tab_title_base)),
    Conditions(new bpy(R.string.map_layer_menu_tab_title_conditions)),
    Extras(new bpy(R.string.map_layer_menu_tab_title_extras));

    public static final l5y Companion = new l5y();
    public static final /* synthetic */ yra d;
    public bpy b;

    static {
        d = new yra(new n5y[]{r0, r1, r2});
    }

    public n5y(bpy bpyVar) {
        super(str, i);
        this.b = bpyVar;
    }

    public static wra getEntries() {
        return d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static yfg toOptionsMap$default(n5y n5yVar, boolean z, List list, boolean z2, boolean z3, List list2, Set set, int i, Object obj) {
        if (obj != null) {
            k530.o("Super calls with default arguments not supported in this target, function: toOptionsMap");
            return null;
        }
        if ((i & 16) != 0) {
            list2 = y9a.b;
        }
        List list3 = list2;
        if ((i & 32) != 0) {
            set = null;
        }
        return n5yVar.toOptionsMap(z, list, z2, z3, list3, set);
    }

    public static n5y valueOf(String str) {
        return (n5y) Enum.valueOf(n5y.class, str);
    }

    public static n5y[] values() {
        return (n5y[]) c.clone();
    }

    public final cpy getTitle() {
        return this.b;
    }

    public final yfg toOptionsMap(boolean z, List<? extends qlo> list, boolean z2, boolean z3, List<mio> list2, Set<? extends h7c> set) {
        boolean z4;
        hoh gohVar;
        w23 up5Var;
        boolean z5;
        list.getClass();
        list2.getClass();
        int i = m5y.a[ordinal()];
        if (i == 1) {
            return new yfg(sjk.e((Pair[]) Arrays.copyOf(new Pair[0], 0)));
        }
        if (i != 2) {
            if (i != 3) {
                k530.a();
                return null;
            }
            ArrayList<h7c> arrayListO0 = CollectionsKt.O0(h7c.getEntries());
            arrayListO0.remove(h7c.WayPoints);
            arrayListO0.remove(h7c.PhotosAlongTheTrail);
            if (!z2) {
                arrayListO0.remove(h7c.SurfaceType);
            }
            if (!z3) {
                arrayListO0.remove(h7c.LastSavedRoute);
            }
            if (set != null) {
                arrayListO0.retainAll(set);
            }
            boolean zContains = list.contains(qlo.GroundConditionsOverlay);
            int iA = rjk.a(jz4.q(10, arrayListO0));
            LinkedHashMap linkedHashMap = new LinkedHashMap(iA >= 16 ? iA : 16);
            for (h7c h7cVar : arrayListO0) {
                List<? extends qlo> list3 = list;
                if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                    Iterator<T> it = list3.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z5 = false;
                            break;
                        }
                        if (h7cVar.getOverlayType() == ((qlo) it.next())) {
                            z5 = true;
                            break;
                        }
                    }
                } else {
                    z5 = false;
                    break;
                }
                boolean z6 = !(z || h7cVar.isAvailableOffline()) || (h7cVar.getOverlayType() == qlo.SurfaceTypeOverlay && zContains);
                h7cVar.getClass();
                linkedHashMap.put(h7cVar, h7cVar.toLayerMenuItemViewState(!z6, z5));
            }
            return new yfg(linkedHashMap);
        }
        this.b = new bpy(R.string.map_layer_menu_tab_title_overlays);
        vei veiVarB = a.b();
        List<mio> list4 = list2;
        ArrayList arrayList = new ArrayList();
        for (mio mioVar : list4) {
            qlo qloVar = mioVar.a;
            i1r i1rVar = mioVar.b;
            switch (c3k.a[qloVar.ordinal()]) {
                case 1:
                    up5Var = new up5(i1rVar);
                    break;
                case 2:
                    up5Var = new vp5(i1rVar);
                    break;
                case 3:
                    up5Var = new xp5(i1rVar);
                    break;
                case 4:
                    up5Var = new tp5(i1rVar);
                    break;
                case 5:
                    up5Var = new wp5(i1rVar);
                    break;
                case 6:
                    up5Var = yp5.k;
                    break;
                case 7:
                    up5Var = new sp5(i1rVar);
                    break;
                default:
                    up5Var = null;
                    break;
            }
            if (up5Var != null) {
                arrayList.add(up5Var);
            }
        }
        veiVarB.addAll(CollectionsKt.B0(arrayList, new lff((byte) 21)));
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<T> it2 = list4.iterator();
        while (it2.hasNext()) {
            linkedHashSet.add(((mio) it2.next()).a);
        }
        ArrayList arrayList2 = new ArrayList();
        for (mio mioVar2 : list4) {
            qlo qloVar2 = mioVar2.a;
            i1r i1rVar2 = mioVar2.b;
            switch (c3k.a[qloVar2.ordinal()]) {
                case 8:
                    gohVar = new goh(i1rVar2);
                    break;
                case 9:
                    gohVar = new foh(i1rVar2, !linkedHashSet.contains(qlo.LandBoundariesOverlay));
                    break;
                case 10:
                    gohVar = new tgy(i1rVar2);
                    break;
                case 11:
                    gohVar = new sgy(i1rVar2, !linkedHashSet.contains(qlo.SlopeAngleOverlay));
                    break;
                default:
                    gohVar = null;
                    break;
            }
            if (gohVar != null) {
                arrayList2.add(gohVar);
            }
        }
        veiVarB.addAll(arrayList2);
        vei veiVarA = a.a(veiVarB);
        ArrayList<Pair> arrayList3 = new ArrayList(jz4.q(10, veiVarA));
        ListIterator listIterator = veiVarA.listIterator(0);
        while (true) {
            uei ueiVar = (uei) listIterator;
            if (!ueiVar.hasNext()) {
                int iA2 = rjk.a(jz4.q(10, arrayList3));
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(iA2 >= 16 ? iA2 : 16);
                for (Pair pair : arrayList3) {
                    w23 w23Var = (w23) pair.b;
                    boolean zBooleanValue = ((Boolean) pair.c).booleanValue();
                    w23Var.getClass();
                    linkedHashMap2.put(w23Var, w23Var.toLayerMenuItemViewState(z, zBooleanValue));
                }
                return new yfg(linkedHashMap2);
            }
            w23 w23Var2 = (w23) ueiVar.next();
            List<? extends qlo> list5 = list;
            if (!(list5 instanceof Collection) || !list5.isEmpty()) {
                Iterator<T> it3 = list5.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        z4 = false;
                        break;
                    }
                    if (w23Var2.getOverlayType() == ((qlo) it3.next())) {
                        z4 = true;
                        break;
                    }
                }
            } else {
                z4 = false;
                break;
                break;
            }
            arrayList3.add(new Pair(w23Var2, Boolean.valueOf(z4)));
        }
    }
}
