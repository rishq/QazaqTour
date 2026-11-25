package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vi {
    public final hz0 a;

    public vi(hz0 hz0Var, byte b) {
        switch (b) {
            case 1:
                hz0Var.getClass();
                this.a = hz0Var;
                break;
            case 2:
                hz0Var.getClass();
                this.a = hz0Var;
                break;
            case 3:
                this.a = hz0Var;
                break;
            case 4:
                hz0Var.getClass();
                this.a = hz0Var;
                break;
            case 5:
                hz0Var.getClass();
                this.a = hz0Var;
                break;
            case 6:
                hz0Var.getClass();
                this.a = hz0Var;
                break;
            default:
                hz0Var.getClass();
                this.a = hz0Var;
                break;
        }
    }

    public static ao0 d(ehy ehyVar) {
        int i = ehyVar == null ? -1 : kpo.a[ehyVar.ordinal()];
        if (i != -1) {
            if (i == 1) {
                return ao0.PartialErrorNoKeyLoad;
            }
            if (i == 2) {
                return ao0.PartialErrorNoSurfaceType;
            }
            if (i == 3) {
                return ao0.PartialErrorNoReviewsOrWeather;
            }
            if (i != 4) {
                k530.a();
                return null;
            }
        }
        return ao0.GeneralError;
    }

    public static gr0 e(to5 to5Var) {
        switch (n3t.b[to5Var.ordinal()]) {
            case 1:
                return gr0.Obstructions;
            case 2:
                return gr0.Muddy;
            case 3:
                return gr0.OverGrown;
            case 4:
                return gr0.PoisonPlants;
            case 5:
                return gr0.Bugs;
            case 6:
                return gr0.Snow;
            case 7:
                return gr0.Icy;
            case 8:
                return gr0.Wildlife;
            case 9:
                return gr0.Flooded;
            case 10:
                return gr0.Eroded;
            case 11:
                return gr0.FallFoliage;
            case 12:
                return gr0.Wildflowers;
            default:
                k530.a();
                return null;
        }
    }

    public void a(v30 v30Var, Collection collection, int i, int i2, alu aluVar) {
        ArrayList arrayList;
        yf0 yf0Var;
        po5 po5Var;
        po5 po5Var2;
        vie vieVar;
        vie vieVar2;
        po5 po5Var3;
        po5 po5Var4;
        oo5 oo5Var;
        yf0 yf0Var2;
        n3l n3lVar;
        k7f k7fVar;
        collection.getClass();
        if (aluVar != null) {
            ArrayList arrayList2 = aluVar.b;
            ArrayList arrayList3 = new ArrayList(jz4.q(10, arrayList2));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList3.add(e((to5) it.next()));
            }
            arrayList = arrayList3;
        } else {
            arrayList = null;
        }
        Collection collection2 = collection;
        ArrayList arrayList4 = new ArrayList(jz4.q(10, collection2));
        Iterator it2 = collection2.iterator();
        while (it2.hasNext()) {
            arrayList4.add(e((to5) it2.next()));
        }
        String strValueOf = (aluVar == null || (k7fVar = aluVar.e) == null) ? null : String.valueOf(k7fVar.a);
        Long lValueOf = (aluVar == null || (n3lVar = aluVar.d) == null) ? null : Long.valueOf(gmk.c(n3lVar.a));
        if (aluVar == null || (oo5Var = aluVar.a) == null) {
            yf0Var = null;
        } else {
            int i3 = n3t.a[oo5Var.ordinal()];
            if (i3 == 1) {
                yf0Var2 = yf0.MapButton;
            } else {
                if (i3 != 2) {
                    k530.a();
                    return;
                }
                yf0Var2 = yf0.TapAnywhereMenu;
            }
            yf0Var = yf0Var2;
        }
        this.a.b(new l4t(arrayList, arrayList4, strValueOf, lValueOf, yf0Var, (aluVar == null || (po5Var4 = aluVar.f) == null) ? null : Boolean.valueOf(po5Var4.a), (aluVar == null || (po5Var3 = aluVar.f) == null) ? null : Boolean.valueOf(po5Var3.b), (aluVar == null || (vieVar2 = aluVar.c) == null) ? null : Double.valueOf(vieVar2.b), (aluVar == null || (vieVar = aluVar.c) == null) ? null : Double.valueOf(vieVar.c), (aluVar == null || (po5Var2 = aluVar.f) == null) ? null : po5Var2.d, i, i2, (aluVar == null || (po5Var = aluVar.f) == null) ? null : Boolean.valueOf(po5Var.c), v30Var != null ? Long.valueOf(v30Var.a) : null));
    }

    public void b(iy5 iy5Var) {
        qs0 qs0Var;
        iy5Var.getClass();
        int i = ky5.a[iy5Var.ordinal()];
        if (i == 1) {
            qs0Var = qs0.GarminConnect;
        } else {
            if (i != 2) {
                k530.a();
                return;
            }
            qs0Var = qs0.Coros;
        }
        this.a.b(new vuv(qs0Var));
    }

    public void c(ft00 ft00Var) {
        this.a.b(new bx00(ft00Var.a.getAnalyticsEnum(), ft00Var.c, ft00Var.b));
    }

    public void f(at0 at0Var) {
        at0Var.getClass();
        this.a.b(new r9w(so0.PoiPage, at0Var));
    }
}
