package defpackage;

import com.qazaqtour.qazaqtour.R;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qv20 {
    public static final qv20 k = new qv20(isg.H(new h50[0]), isg.H(new h50[0]), null, false);
    public final tfg a;
    public final tfg b;
    public final d50 c;
    public final boolean d;
    public final tfg e;
    public final tfg f;
    public final tfg g;
    public final it20 h;
    public final tfg i;
    public final gso j;

    /* JADX WARN: Code duplicated, block: B:25:0x0092  */
    public qv20(tfg tfgVar, tfg tfgVar2, d50 d50Var, boolean z) {
        int i;
        Object next;
        boolean z2;
        this.a = tfgVar;
        this.b = tfgVar2;
        this.c = d50Var;
        this.d = z;
        if (z) {
            ArrayList arrayListS0 = CollectionsKt.s0(tfgVar, tfgVar2);
            HashSet hashSet = new HashSet();
            ArrayList arrayList = new ArrayList();
            for (Object obj : arrayListS0) {
                if (hashSet.add(new d50(((h50) obj).b))) {
                    arrayList.add(obj);
                }
            }
            tfgVar = isg.c0(arrayList);
        }
        this.e = tfgVar;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : tfgVar.b) {
            if (!((h50) obj2).q) {
                arrayList2.add(obj2);
            }
        }
        tfg tfgVarC0 = isg.c0(arrayList2);
        this.f = tfgVarC0;
        ArrayList arrayList3 = new ArrayList();
        Iterator it = tfgVarC0.b.iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            h50 h50Var = (h50) it.next();
            d50 d50Var2 = this.c;
            if (d50Var2 == null) {
                z2 = false;
            } else if (d50.b(d50Var2.a, h50Var.b)) {
                z2 = true;
            } else {
                z2 = false;
            }
            arrayList3.add(new it20(h50Var.b, h50Var.k.b, h50Var.d, h50Var.j, z2, h50Var.l));
        }
        tfg tfgVarC1 = isg.c0(CollectionsKt.B0(arrayList3, new pv20(new lsw((byte) 26), (byte) 0)));
        this.g = tfgVarC1;
        Iterator it2 = tfgVarC1.b.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!d50.a(((it20) next).a, this.c));
        this.h = (it20) next;
        tfg tfgVar3 = this.a;
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : tfgVar3.b) {
            if (!((h50) obj3).q) {
                arrayList4.add(obj3);
            }
        }
        tfg tfgVarC2 = isg.c0(arrayList4);
        this.i = tfgVarC2;
        Iterator it3 = tfgVarC2.b.iterator();
        while (true) {
            if (!it3.hasNext()) {
                i = -1;
                break;
            } else if (d50.a(((h50) it3.next()).b, this.c)) {
                break;
            } else {
                i++;
            }
        }
        Integer numValueOf = i == -1 ? null : Integer.valueOf(i);
        this.j = numValueOf != null ? new gso(numValueOf.intValue() + 1, this.i.b.size(), R.plurals.x_out_of_y, true) : null;
    }

    public static qv20 a(qv20 qv20Var, tfg tfgVar, tfg tfgVar2, d50 d50Var, boolean z, int i) {
        if ((i & 1) != 0) {
            tfgVar = qv20Var.a;
        }
        if ((i & 2) != 0) {
            tfgVar2 = qv20Var.b;
        }
        if ((i & 4) != 0) {
            d50Var = qv20Var.c;
        }
        if ((i & 8) != 0) {
            z = qv20Var.d;
        }
        qv20Var.getClass();
        tfgVar2.getClass();
        return new qv20(tfgVar, tfgVar2, d50Var, z);
    }

    public final qu20 b(long j) {
        List list = this.a.b;
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (d50.b(((h50) it.next()).b, j)) {
                    return qu20.Map;
                }
            }
        }
        List list2 = this.b.b;
        if (!list2.isEmpty()) {
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                if (d50.b(((h50) it2.next()).b, j)) {
                    return qu20.UserGlobal;
                }
            }
        }
        return qu20.Unknown;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qv20)) {
            return false;
        }
        qv20 qv20Var = (qv20) obj;
        return this.a.equals(qv20Var.a) && this.b.equals(qv20Var.b) && Intrinsics.f(this.c, qv20Var.c) && this.d == qv20Var.d;
    }

    public final int hashCode() {
        int iB = fbu.b(this.a.b.hashCode() * 31, 31, this.b.b);
        d50 d50Var = this.c;
        return Boolean.hashCode(this.d) + ((iB + (d50Var == null ? 0 : Long.hashCode(d50Var.a))) * 31);
    }

    public final String toString() {
        return "WaypointsViewState(mapWaypoints=" + this.a + ", userGlobalWaypoints=" + this.b + ", selectedWaypointId=" + this.c + ", isGlobalWaypointsOverlayEnabled=" + this.d + ")";
    }
}
