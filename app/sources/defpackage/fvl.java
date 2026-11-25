package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class fvl {
    public final e6x a = al6.O(hvl.a);
    public final e6x b;
    public final g1s c;
    public final x42 d;
    public final x42 e;
    public zul f;
    public int g;
    public evl h;
    public final LinkedHashSet i;
    public final LinkedHashSet j;
    public final LinkedHashSet k;
    public boolean l;
    public boolean m;
    public boolean n;

    public fvl() {
        e6x e6xVarO = al6.O(new cvl());
        this.b = e6xVarO;
        this.c = oo3.s(e6xVarO);
        this.d = new x42();
        this.e = new x42();
        this.i = new LinkedHashSet();
        this.j = new LinkedHashSet();
        this.k = new LinkedHashSet();
    }

    public final void a(xul xulVar, evl evlVar, int i) {
        LinkedHashSet linkedHashSet;
        boolean z;
        xulVar.getClass();
        if (evlVar.a != null) {
            StringBuilder sb = new StringBuilder("Input '");
            sb.append(evlVar);
            xul xulVar2 = evlVar.a;
            sb.append("' is already added to dispatcher ");
            sb.append(xulVar2);
            sb.append(CoreConstants.DOT);
            throw new IllegalArgumentException(sb.toString().toString());
        }
        if (i != 0) {
            linkedHashSet = i != 1 ? this.i : this.j;
        } else {
            linkedHashSet = this.k;
        }
        linkedHashSet.add(evlVar);
        evlVar.a = xulVar;
        ((cvl) this.c.b.getValue()).getClass();
        if (i != 0) {
            z = i != 1 ? this.n : this.l;
        } else {
            z = this.m;
        }
        evlVar.c(z);
    }

    public final void b() {
        boolean z;
        boolean z2;
        x42 x42Var = this.d;
        if (x42Var.isEmpty()) {
            z = false;
        } else {
            Iterator it = x42Var.iterator();
            while (true) {
                if (it.hasNext()) {
                    zul zulVar = (zul) it.next();
                    if (zulVar.e || zulVar.f) {
                        z = true;
                    }
                } else {
                    z = false;
                }
            }
        }
        x42 x42Var2 = this.e;
        if (x42Var2.isEmpty()) {
            z2 = false;
        } else {
            Iterator it2 = x42Var2.iterator();
            while (true) {
                if (it2.hasNext()) {
                    zul zulVar2 = (zul) it2.next();
                    if (zulVar2.e || zulVar2.f) {
                        z2 = true;
                    }
                } else {
                    z2 = false;
                }
            }
        }
        boolean z3 = z || z2;
        boolean z4 = this.m != z;
        boolean z5 = this.l != z2;
        boolean z6 = this.n != z3;
        if (z4) {
            Iterator it3 = this.k.iterator();
            while (it3.hasNext()) {
                ((evl) it3.next()).c(z);
            }
        }
        if (z5) {
            Iterator it4 = this.j.iterator();
            while (it4.hasNext()) {
                ((evl) it4.next()).c(z2);
            }
        }
        if (z6) {
            Iterator it5 = this.i.iterator();
            while (it5.hasNext()) {
                ((evl) it5.next()).c(z3);
            }
        }
        this.m = z;
        this.l = z2;
        this.n = z3;
        zul zulVarC = this.f;
        if (zulVarC == null) {
            zulVarC = c(0);
        }
        d(zulVarC);
    }

    public final zul c(int i) {
        Object next;
        Object next2;
        zul zulVar;
        Object next3;
        x42 x42Var = this.e;
        x42 x42Var2 = this.d;
        Object obj = null;
        if (i == -1) {
            Iterator it = x42Var2.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((zul) next).e);
            zul zulVar2 = (zul) next;
            if (zulVar2 != null) {
                return zulVar2;
            }
            for (Object obj2 : x42Var) {
                if (((zul) obj2).e) {
                    obj = obj2;
                    break;
                }
            }
            return (zul) obj;
        }
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException(("Unsupported direction: '" + i + "'.").toString());
            }
            Iterator it2 = x42Var2.iterator();
            do {
                if (!it2.hasNext()) {
                    next3 = null;
                    break;
                }
                next3 = it2.next();
            } while (!((zul) next3).f);
            zul zulVar3 = (zul) next3;
            if (zulVar3 != null) {
                return zulVar3;
            }
            for (Object obj3 : x42Var) {
                if (((zul) obj3).f) {
                    obj = obj3;
                    break;
                }
            }
            return (zul) obj;
        }
        Iterator it3 = x42Var2.iterator();
        do {
            if (!it3.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it3.next();
            zulVar = (zul) next2;
            if (zulVar.e) {
                break;
            }
        } while (!zulVar.f);
        zul zulVar4 = (zul) next2;
        if (zulVar4 != null) {
            return zulVar4;
        }
        for (Object obj4 : x42Var) {
            zul zulVar5 = (zul) obj4;
            if (zulVar5.e || zulVar5.f) {
                obj = obj4;
                break;
            }
        }
        return (zul) obj;
    }

    public final void d(zul zulVar) {
        cvl cvlVar;
        zul zulVarC = this.f;
        if (zulVarC == null) {
            zulVarC = c(0);
        }
        if (Intrinsics.f(zulVarC, zulVar)) {
            if (zulVarC == null) {
                cvlVar = new cvl();
            } else {
                ArrayList arrayList = new ArrayList();
                for (zul zulVar2 : this.d) {
                    if (zulVar2.e && !zulVar2.b.isEmpty()) {
                        arrayList.addAll(zulVar2.b);
                    }
                }
                for (zul zulVar3 : this.e) {
                    if (zulVar3.e && !zulVar3.b.isEmpty()) {
                        arrayList.addAll(zulVar3.b);
                    }
                }
                dvl dvlVar = zulVarC.a;
                List list = zulVarC.c;
                dvlVar.getClass();
                list.getClass();
                vei veiVarB = a.b();
                oz4.w(veiVarB, arrayList);
                veiVarB.add(dvlVar);
                oz4.w(veiVarB, list);
                cvlVar = new cvl(arrayList.size(), a.a(veiVarB));
            }
            e6x e6xVar = this.b;
            if (Intrinsics.f((cvl) e6xVar.getValue(), cvlVar)) {
                return;
            }
            e6xVar.m(null, cvlVar);
            Iterator it = this.k.iterator();
            while (it.hasNext()) {
                ((evl) it.next()).getClass();
            }
            Iterator it2 = this.j.iterator();
            while (it2.hasNext()) {
                ((evl) it2.next()).getClass();
            }
            Iterator it3 = this.i.iterator();
            while (it3.hasNext()) {
                ((evl) it3.next()).getClass();
            }
        }
    }
}
