package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.community.service.privacy.a;
import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jv20 implements lv20 {
    public final dr20 b;
    public final qle c;
    public final e6x d;
    public final g1s e;
    public final e6x f;
    public final g1s g;
    public d50 h;

    public jv20(xr20 xr20Var, dr20 dr20Var, qle qleVar) {
        qleVar.getClass();
        this.b = dr20Var;
        this.c = qleVar;
        e6x e6xVarO = al6.O(qv20.k);
        this.d = e6xVarO;
        this.e = oo3.s(e6xVarO);
        e6x e6xVarO2 = al6.O(vr20.a);
        this.f = e6xVarO2;
        this.g = oo3.s(e6xVarO2);
    }

    public static ky0 b(qv20 qv20Var, long j) {
        int i = hv20.b[qv20Var.b(j).ordinal()];
        if (i == 1) {
            return ky0.Route;
        }
        if (i == 2) {
            return ky0.UserGlobal;
        }
        if (i == 3) {
            return ky0.Unknown;
        }
        k530.a();
        return null;
    }

    public static h50 i(h50 h50Var, tfg tfgVar) {
        Integer num;
        Iterator<E> it = tfgVar.iterator();
        if (it.hasNext()) {
            Integer numValueOf = Integer.valueOf(((h50) it.next()).j);
            while (it.hasNext()) {
                Integer numValueOf2 = Integer.valueOf(((h50) it.next()).j);
                if (numValueOf.compareTo(numValueOf2) > 0) {
                    numValueOf = numValueOf2;
                }
            }
            num = numValueOf;
        } else {
            num = null;
        }
        int iIntValue = num != null ? num.intValue() : -1;
        return h50.a(h50Var, 0L, 0L, null, null, null, null, null, null, iIntValue > -1 ? -1 : iIntValue, null, null, null, false, false, 32255);
    }

    @Override // defpackage.lv20
    public final void A5(h50 h50Var, gy0 gy0Var, my0 my0Var) {
        gy0Var.getClass();
        my0Var.getClass();
        ky0 ky0VarB = b((qv20) this.e.b.getValue(), h50Var.b);
        ky0VarB.getClass();
        this.b.a.b(new gv20(dr20.b(h50Var.l), dr20.c(h50Var.m), gy0Var, Boolean.valueOf(h50Var.n), ky0VarB, my0Var, dr20.a(h50Var)));
    }

    @Override // defpackage.lv20
    public final void B0(String str) {
        String str2;
        while (true) {
            e6x e6xVar = this.f;
            Object value = e6xVar.getValue();
            Object objA = (wr20) value;
            objA.getClass();
            if (objA instanceof ur20) {
                ur20 ur20Var = (ur20) objA;
                str2 = str;
                objA = ur20.a(ur20Var, tr20.a(ur20Var.b, str2, null, null, null, null, null, false, 509));
            } else {
                str2 = str;
            }
            if (e6xVar.k(value, objA)) {
                return;
            } else {
                str = str2;
            }
        }
    }

    @Override // defpackage.lv20
    public final c6x C3() {
        return this.g;
    }

    @Override // defpackage.lv20
    public final void C4(h50 h50Var, or20 or20Var) {
        e6x e6xVar;
        Object value;
        long j;
        String str;
        String str2;
        vie vieVar;
        int i;
        String strG;
        g50 g50Var;
        a aVar;
        h50Var.getClass();
        or20Var.getClass();
        do {
            e6xVar = this.f;
            value = e6xVar.getValue();
            j = h50Var.b;
            str = h50Var.d;
            String str3 = h50Var.g;
            if (str3 == null) {
                str3 = null;
            }
            if (str3 == null) {
                str3 = "";
            }
            str2 = str3;
            vieVar = h50Var.k.b;
            i = h50Var.j;
            strG = gn1.G(vieVar);
            g50Var = h50Var.l;
            aVar = h50Var.m;
        } while (!e6xVar.k(value, new ur20(or20Var, new tr20(j, str, str2, vieVar, strG, i, g50Var, aVar != null ? Boolean.valueOf(aVar.equals(a.Companion.getPUBLIC())) : null, h50Var.n))));
    }

    @Override // defpackage.lv20
    public final tfg F3() {
        return ((qv20) this.e.b.getValue()).e;
    }

    @Override // defpackage.lv20
    public final void F5(boolean z) {
        boolean z2;
        while (true) {
            e6x e6xVar = this.f;
            Object value = e6xVar.getValue();
            Object objA = (wr20) value;
            objA.getClass();
            if (objA instanceof ur20) {
                ur20 ur20Var = (ur20) objA;
                z2 = z;
                objA = ur20.a(ur20Var, tr20.a(ur20Var.b, null, null, null, null, null, null, z2, 255));
            } else {
                z2 = z;
            }
            if (e6xVar.k(value, objA)) {
                return;
            } else {
                z = z2;
            }
        }
    }

    @Override // defpackage.lv20
    public final void G0(qv20 qv20Var, h50 h50Var, gy0 gy0Var, my0 my0Var) {
        gy0Var.getClass();
        my0Var.getClass();
        ky0 ky0VarB = b(qv20Var, h50Var.b);
        ky0VarB.getClass();
        this.b.a.b(new hr20(dr20.b(h50Var.l), dr20.c(h50Var.m), gy0Var, Boolean.valueOf(h50Var.n), ky0VarB, my0Var, dr20.a(h50Var)));
    }

    @Override // defpackage.lv20
    public final void M4(boolean z) {
        while (true) {
            e6x e6xVar = this.d;
            Object value = e6xVar.getValue();
            boolean z2 = z;
            if (e6xVar.k(value, qv20.a((qv20) value, null, null, null, z2, 7))) {
                return;
            } else {
                z = z2;
            }
        }
    }

    @Override // defpackage.lv20
    public final void N() {
        e6x e6xVar;
        Object value;
        do {
            e6xVar = this.f;
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, vr20.a));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // defpackage.lv20
    public final Object R0(Long l, vie vieVar, yk6 yk6Var) {
        iv20 iv20Var;
        Long l2;
        Object objC;
        vie vieVar2;
        Long lValueOf;
        e6x e6xVar;
        Object value;
        qv20 qv20Var;
        tfg tfgVarC0;
        tfg tfgVarC1;
        if (yk6Var instanceof iv20) {
            iv20Var = (iv20) yk6Var;
            int i = iv20Var.l;
            if ((i & Level.ALL_INT) != 0) {
                iv20Var.l = i - Level.ALL_INT;
            } else {
                iv20Var = new iv20(this, yk6Var);
            }
        } else {
            iv20Var = new iv20(this, yk6Var);
        }
        Object obj = iv20Var.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = iv20Var.l;
        if (i2 == 0) {
            hzg.W(obj);
            l2 = l;
            iv20Var.h = l2;
            iv20Var.i = vieVar;
            iv20Var.l = 1;
            objC = ((k8r) this.c).c(iv20Var);
            if (objC == vo6Var) {
                return vo6Var;
            }
            vieVar2 = vieVar;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            vieVar2 = iv20Var.i;
            Long l3 = iv20Var.h;
            hzg.W(obj);
            objC = obj;
            l2 = l3;
        }
        a aVar = (a) objC;
        d50 d50Var = this.h;
        if (d50Var != null) {
            m0(d50Var.a);
        }
        tfg tfgVar = ((qv20) this.e.b.getValue()).a;
        vieVar2.getClass();
        tfgVar.getClass();
        aVar.getClass();
        Iterator<E> it = tfgVar.iterator();
        if (it.hasNext()) {
            lValueOf = Long.valueOf(((h50) it.next()).b);
            while (it.hasNext()) {
                Long lValueOf2 = Long.valueOf(((h50) it.next()).b);
                if (lValueOf.compareTo(lValueOf2) > 0) {
                    lValueOf = lValueOf2;
                }
            }
        } else {
            lValueOf = null;
        }
        long j = -1;
        if (lValueOf != null) {
            long jLongValue = lValueOf.longValue();
            if (jLongValue <= -1) {
                j = jLongValue;
            }
        }
        long j2 = j - 1;
        h50 h50VarA = h50.a(new h50(j2, j2, l2 != null ? l2.longValue() : 0L, "", null, null, null, null, null, tfgVar.size() + 1, new k40(null, vieVar2), null, null, false, null, l2 != null && l2.longValue() > 0, false, 16384), 0L, 0L, null, null, null, null, null, null, 0, null, null, aVar, true, false, 118783);
        long j3 = h50VarA.b;
        do {
            e6xVar = this.d;
            value = e6xVar.getValue();
            qv20Var = (qv20) value;
            ArrayList arrayList = new ArrayList();
            tfg tfgVar2 = qv20Var.a;
            tfgVarC0 = qv20Var.b;
            arrayList.addAll(tfgVar2);
            arrayList.add(h50VarA);
            tfgVarC1 = isg.c0(arrayList);
            if (h50VarA.n) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.addAll(tfgVarC0);
                arrayList2.add(h50VarA);
                tfgVarC0 = isg.c0(arrayList2);
            }
        } while (!e6xVar.k(value, qv20.a(qv20Var, tfgVarC1, tfgVarC0, new d50(j3), false, 8)));
        this.h = new d50(j3);
        return h50VarA;
    }

    @Override // defpackage.lv20
    public final void S4() {
        Object value;
        e6x e6xVar = this.d;
        if (((qv20) e6xVar.getValue()).c != null) {
            do {
                value = e6xVar.getValue();
            } while (!e6xVar.k(value, qv20.a((qv20) value, null, null, null, false, 11)));
        }
    }

    @Override // defpackage.lv20
    public final h50 T3(ev20 ev20Var) {
        e6x e6xVar;
        Object value;
        qv20 qv20Var;
        tfg tfgVarC0;
        ArrayList arrayList;
        Object value2;
        qv20 qv20Var2;
        ArrayList arrayList2;
        long j = ev20Var.a;
        a(j);
        List list = ((qv20) this.e.b.getValue()).b.b;
        boolean z = false;
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (d50.b(((h50) it.next()).b, j)) {
                    z = true;
                    break;
                }
            }
        }
        h50 h50VarA = null;
        do {
            e6xVar = this.d;
            value = e6xVar.getValue();
            qv20Var = (qv20) value;
            tfg tfgVar = qv20Var.a;
            ArrayList arrayList3 = new ArrayList(jz4.q(10, tfgVar));
            for (h50 h50VarA2 : tfgVar.b) {
                if (d50.b(h50VarA2.b, j)) {
                    h50VarA2 = ev20Var.a(h50VarA2);
                    h50VarA = h50VarA2;
                }
                arrayList3.add(h50VarA2);
            }
            tfgVarC0 = isg.c0(arrayList3);
            tfg tfgVar2 = qv20Var.b;
            arrayList = new ArrayList(jz4.q(10, tfgVar2));
            for (h50 h50Var : tfgVar2.b) {
                if (d50.b(h50Var.b, j)) {
                    h50VarA = ev20Var.a(h50Var);
                    h50Var = h50VarA;
                }
                arrayList.add(h50Var);
            }
        } while (!e6xVar.k(value, qv20.a(qv20Var, tfgVarC0, isg.c0(arrayList), null, false, 12)));
        if (z && h50VarA != null && !h50VarA.n) {
            do {
                value2 = e6xVar.getValue();
                qv20Var2 = (qv20) value2;
                tfg tfgVar3 = qv20Var2.b;
                arrayList2 = new ArrayList();
                for (Object obj : tfgVar3.b) {
                    if (!d50.b(((h50) obj).b, j)) {
                        arrayList2.add(obj);
                    }
                }
            } while (!e6xVar.k(value2, qv20.a(qv20Var2, null, isg.c0(arrayList2), null, false, 13)));
        }
        S4();
        return h50VarA;
    }

    @Override // defpackage.lv20
    public final void W1(qv20 qv20Var, h50 h50Var, gy0 gy0Var, my0 my0Var) {
        Object next;
        long j = h50Var.b;
        qv20Var.getClass();
        gy0Var.getClass();
        my0Var.getClass();
        Iterator it = qv20Var.e.b.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!d50.b(((h50) next).b, j));
        h50 h50Var2 = (h50) next;
        if (h50Var2 != null) {
            ky0 ky0VarB = b(qv20Var, j);
            ky0VarB.getClass();
            vei veiVarB = kotlin.collections.a.b();
            String str = h50Var2.d;
            String str2 = h50Var.d;
            boolean z = h50Var.n;
            a aVar = h50Var.m;
            g50 g50Var = h50Var.l;
            if (!Intrinsics.f(str, str2)) {
                veiVarB.add(iy0.Name);
            }
            String str3 = h50Var2.g;
            String str4 = h50Var.g;
            boolean zEquals = false;
            if (str3 == null) {
                if (str4 == null) {
                    zEquals = true;
                }
            } else if (str4 != null) {
                zEquals = str3.equals(str4);
            }
            if (!zEquals) {
                veiVarB.add(iy0.Description);
            }
            if (!Intrinsics.f(h50Var2.k.b, h50Var.k.b)) {
                veiVarB.add(iy0.Coordinate);
            }
            if (h50Var2.l != g50Var) {
                veiVarB.add(iy0.Category);
            }
            if (!Intrinsics.f(h50Var2.m, aVar)) {
                veiVarB.add(iy0.Privacy);
            }
            if (h50Var2.n != z) {
                veiVarB.add(iy0.Global);
            }
            vei veiVarA = kotlin.collections.a.a(veiVarB);
            if (veiVarA.isEmpty()) {
                return;
            }
            this.b.a.b(new fv20(dr20.b(g50Var), dr20.c(aVar), gy0Var, veiVarA, Boolean.valueOf(z), ky0VarB, my0Var, dr20.a(h50Var)));
        }
    }

    @Override // defpackage.lv20
    public final void X1(String str) {
        String str2;
        while (true) {
            e6x e6xVar = this.f;
            Object value = e6xVar.getValue();
            Object objA = (wr20) value;
            objA.getClass();
            if (objA instanceof ur20) {
                ur20 ur20Var = (ur20) objA;
                str2 = str;
                objA = ur20.a(ur20Var, tr20.a(ur20Var.b, null, str2, null, null, null, null, false, 507));
            } else {
                str2 = str;
            }
            if (e6xVar.k(value, objA)) {
                return;
            } else {
                str = str2;
            }
        }
    }

    @Override // defpackage.lv20
    public final void Z3(g50 g50Var) {
        g50 g50Var2;
        while (true) {
            e6x e6xVar = this.f;
            Object value = e6xVar.getValue();
            Object objA = (wr20) value;
            objA.getClass();
            if (objA instanceof ur20) {
                ur20 ur20Var = (ur20) objA;
                g50Var2 = g50Var;
                objA = ur20.a(ur20Var, tr20.a(ur20Var.b, null, null, null, null, g50Var2, null, false, 447));
            } else {
                g50Var2 = g50Var;
            }
            if (e6xVar.k(value, objA)) {
                return;
            } else {
                g50Var = g50Var2;
            }
        }
    }

    public final void a(long j) {
        d50 d50Var = this.h;
        if (d50Var == null ? false : d50.b(d50Var.a, j)) {
            this.h = null;
        }
    }

    @Override // defpackage.lv20
    public final void b1(h50 h50Var, or20 or20Var, gy0 gy0Var) {
        ey0 ey0Var;
        or20Var.getClass();
        gy0Var.getClass();
        ky0 ky0VarB = b((qv20) this.e.b.getValue(), h50Var.b);
        ky0VarB.getClass();
        hz0 hz0Var = this.b.a;
        cy0 cy0VarB = dr20.b(h50Var.l);
        int i = cr20.b[or20Var.ordinal()];
        if (i == 1) {
            ey0Var = ey0.AddNew;
        } else {
            if (i != 2) {
                k530.a();
                return;
            }
            ey0Var = ey0.EditExisting;
        }
        hz0Var.b(new mr20(cy0VarB, ey0Var, gy0Var, ky0VarB, dr20.a(h50Var)));
    }

    public final h50 c() {
        return (h50) CollectionsKt.firstOrNull(f());
    }

    public final h50 d() {
        return (h50) CollectionsKt.f0(f());
    }

    public final tfg e() {
        return ((qv20) this.e.b.getValue()).a;
    }

    @Override // defpackage.lv20
    public final void e6(long j, long j2, h50 h50Var) {
        e6x e6xVar;
        Object value;
        qv20 qv20Var;
        tfg tfgVarC0;
        ArrayList arrayList;
        h50Var.getClass();
        long j3 = h50Var.b;
        do {
            e6xVar = this.d;
            value = e6xVar.getValue();
            qv20Var = (qv20) value;
            tfg tfgVar = qv20Var.a;
            ArrayList arrayList2 = new ArrayList(jz4.q(10, tfgVar));
            for (h50 h50VarA : tfgVar.b) {
                if (d50.b(h50VarA.b, j3)) {
                    h50VarA = h50.a(h50VarA, j, j2, null, null, null, null, null, null, 0, null, null, null, false, false, 131068);
                }
                arrayList2.add(h50VarA);
            }
            tfgVarC0 = isg.c0(arrayList2);
            tfg tfgVar2 = qv20Var.b;
            arrayList = new ArrayList(jz4.q(10, tfgVar2));
            for (h50 h50VarA2 : tfgVar2.b) {
                if (d50.b(h50VarA2.b, j3)) {
                    h50VarA2 = h50.a(h50VarA2, j, j2, null, null, null, null, null, null, 0, null, null, null, false, false, 131068);
                }
                arrayList.add(h50VarA2);
            }
        } while (!e6xVar.k(value, qv20.a(qv20Var, tfgVarC0, isg.c0(arrayList), null, false, 12)));
    }

    public final tfg f() {
        return ((qv20) this.e.b.getValue()).i;
    }

    @Override // defpackage.lv20
    public final void f1(qv20 qv20Var, h50 h50Var, gy0 gy0Var) {
        qv20Var.getClass();
        gy0Var.getClass();
        ky0 ky0VarB = b(qv20Var, h50Var.b);
        ky0VarB.getClass();
        this.b.a.b(new fv20(dr20.b(h50Var.l), dr20.c(h50Var.m), gy0Var, kotlin.collections.a.c(iy0.Coordinate), Boolean.valueOf(h50Var.n), ky0VarB, my0.MapDrag, dr20.a(h50Var)));
    }

    public final h50 g(int i) {
        int iIntValue;
        Iterator it = f().b.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            }
            if (d50.a(((h50) it.next()).b, l5())) {
                break;
            }
            i2++;
        }
        Integer numValueOf = Integer.valueOf(i2);
        if (i2 == -1) {
            numValueOf = null;
        }
        if (numValueOf == null || (iIntValue = numValueOf.intValue() + i) < 0 || iIntValue >= f().b.size()) {
            return null;
        }
        return (h50) f().b.get(iIntValue);
    }

    public final void h(h50 h50Var, gy0 gy0Var, my0 my0Var, boolean z) {
        gy0Var.getClass();
        my0Var.getClass();
        ky0 ky0VarB = b((qv20) this.e.b.getValue(), h50Var.b);
        ky0VarB.getClass();
        this.b.a.b(new fr20(dr20.b(h50Var.l), dr20.c(h50Var.m), gy0Var, Boolean.valueOf(z), Boolean.valueOf(h50Var.n), ky0VarB, my0Var, dr20.a(h50Var)));
    }

    @Override // defpackage.lv20
    public final Object i5(List list, lwx lwxVar) {
        e6x e6xVar;
        Object value;
        do {
            e6xVar = this.d;
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, qv20.a((qv20) value, null, isg.c0(list), null, false, 13)));
        return Unit.a;
    }

    public final Object j(List list, lwx lwxVar) {
        e6x e6xVar;
        Object value;
        do {
            e6xVar = this.d;
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, qv20.a((qv20) value, isg.c0(list), null, null, false, 14)));
        return Unit.a;
    }

    @Override // defpackage.lv20
    public final c6x j4() {
        return this.e;
    }

    @Override // defpackage.lv20
    public final d50 l5() {
        return ((qv20) this.e.b.getValue()).c;
    }

    @Override // defpackage.lv20
    public final h50 m0(long j) {
        h50 h50VarI;
        Object next;
        Object value;
        qv20 qv20Var;
        tfg tfgVarC0;
        ArrayList arrayList;
        Object value2;
        qv20 qv20Var2;
        tfg tfgVarC1;
        ArrayList arrayList2;
        a(j);
        Iterator it = F3().b.iterator();
        do {
            h50VarI = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!d50.b(((h50) next).b, j));
        h50 h50Var = (h50) next;
        if (h50Var != null) {
            boolean z = h50Var.r;
            e6x e6xVar = this.d;
            if (z) {
                do {
                    value2 = e6xVar.getValue();
                    qv20Var2 = (qv20) value2;
                    tfg tfgVar = qv20Var2.a;
                    tfg tfgVar2 = qv20Var2.b;
                    ArrayList arrayList3 = new ArrayList(jz4.q(10, tfgVar));
                    for (h50 h50VarI2 : tfgVar.b) {
                        if (d50.b(h50VarI2.b, j)) {
                            h50VarI2 = i(h50VarI2, qv20Var2.a);
                            h50VarI = h50VarI2;
                        }
                        arrayList3.add(h50VarI2);
                    }
                    tfgVarC1 = isg.c0(arrayList3);
                    arrayList2 = new ArrayList(jz4.q(10, tfgVar2));
                    for (h50 h50Var2 : tfgVar2.b) {
                        if (d50.b(h50Var2.b, j)) {
                            h50VarI = i(h50Var2, tfgVar2);
                            h50Var2 = h50VarI;
                        }
                        arrayList2.add(h50Var2);
                    }
                } while (!e6xVar.k(value2, qv20.a(qv20Var2, tfgVarC1, isg.c0(arrayList2), null, false, 12)));
            } else {
                do {
                    value = e6xVar.getValue();
                    qv20Var = (qv20) value;
                    tfg tfgVar3 = qv20Var.a;
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj : tfgVar3.b) {
                        if (!d50.b(((h50) obj).b, j)) {
                            arrayList4.add(obj);
                        }
                    }
                    tfgVarC0 = isg.c0(arrayList4);
                    tfg tfgVar4 = qv20Var.b;
                    arrayList = new ArrayList();
                    for (Object obj2 : tfgVar4.b) {
                        if (!d50.b(((h50) obj2).b, j)) {
                            arrayList.add(obj2);
                        }
                    }
                } while (!e6xVar.k(value, qv20.a(qv20Var, tfgVarC0, isg.c0(arrayList), null, false, 12)));
            }
            S4();
        }
        return h50VarI;
    }

    @Override // defpackage.lv20
    public final h50 n1(long j) {
        e6x e6xVar;
        Object value;
        Object next;
        do {
            e6xVar = this.d;
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, qv20.a((qv20) value, null, null, new d50(j), false, 11)));
        Iterator it = ((qv20) e6xVar.getValue()).e.b.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (d50.b(((h50) next).b, j)) {
                return (h50) next;
            }
        }
        next = null;
        return (h50) next;
    }

    @Override // defpackage.lv20
    public final void p6(boolean z) {
        e6x e6xVar;
        Object value;
        Object objA;
        do {
            e6xVar = this.f;
            value = e6xVar.getValue();
            objA = (wr20) value;
            objA.getClass();
            if (objA instanceof ur20) {
                ur20 ur20Var = (ur20) objA;
                objA = ur20.a(ur20Var, tr20.a(ur20Var.b, null, null, null, null, null, Boolean.valueOf(z), false, 383));
            }
        } while (!e6xVar.k(value, objA));
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.lv20
    public final h50 u5(long j, vie vieVar) {
        h50 h50VarA;
        h50 h50Var = null;
        while (true) {
            e6x e6xVar = this.d;
            Object value = e6xVar.getValue();
            qv20 qv20Var = (qv20) value;
            tfg tfgVar = qv20Var.a;
            ArrayList arrayList = new ArrayList(jz4.q(10, tfgVar));
            for (h50 h50VarA2 : tfgVar.b) {
                if (d50.b(h50VarA2.b, j)) {
                    h50VarA2 = h50.a(h50VarA2, 0L, 0L, null, null, null, null, null, null, 0, k40.a(h50VarA2.k, vieVar), null, null, false, true, 97279);
                    h50Var = h50VarA2;
                }
                arrayList.add(h50VarA2);
            }
            tfg tfgVarC0 = isg.c0(arrayList);
            tfg tfgVar2 = qv20Var.b;
            ArrayList arrayList2 = new ArrayList(jz4.q(10, tfgVar2));
            h50VarA = h50Var;
            for (h50 h50Var2 : tfgVar2.b) {
                qv20 qv20Var2 = qv20Var;
                tfg tfgVar3 = tfgVarC0;
                if (d50.b(h50Var2.b, j)) {
                    h50VarA = h50.a(h50Var2, 0L, 0L, null, null, null, null, null, null, 0, k40.a(h50Var2.k, vieVar), null, null, false, true, 97279);
                    h50Var2 = h50VarA;
                }
                arrayList2.add(h50Var2);
                qv20Var = qv20Var2;
                tfgVarC0 = tfgVar3;
            }
            if (e6xVar.k(value, qv20.a(qv20Var, tfgVarC0, isg.c0(arrayList2), null, false, 12))) {
                break;
            }
            h50Var = h50VarA;
        }
        while (true) {
            e6x e6xVar2 = this.f;
            Object value2 = e6xVar2.getValue();
            Object objA = (wr20) value2;
            objA.getClass();
            if (objA instanceof ur20) {
                ur20 ur20Var = (ur20) objA;
                tr20 tr20Var = ur20Var.b;
                objA = d50.b(j, tr20Var.a) ? ur20.a(ur20Var, tr20.a(tr20Var, null, null, vieVar, gn1.G(vieVar), null, null, false, 487)) : ur20Var;
            }
            if (e6xVar2.k(value2, objA)) {
                return h50VarA;
            }
            vieVar = vieVar;
        }
    }

    @Override // defpackage.lv20
    public final void y1(long j, or20 or20Var) {
        or20Var.getClass();
        a(j);
        if (or20Var == or20.Adding) {
            m0(j);
        }
        S4();
    }

    /* JADX WARN: Code duplicated, block: B:109:0x01aa A[LOOP:2: B:30:0x0092->B:109:0x01aa, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:144:0x023f  */
    /* JADX WARN: Code duplicated, block: B:145:0x0242  */
    /* JADX WARN: Code duplicated, block: B:147:0x0245  */
    /* JADX WARN: Code duplicated, block: B:148:0x0248  */
    /* JADX WARN: Code duplicated, block: B:159:0x01b8 A[EDGE_INSN: B:159:0x01b8->B:111:0x01b8 BREAK  A[LOOP:2: B:30:0x0092->B:109:0x01aa], SYNTHETIC] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.lv20
    public final void z6(long j, String str) {
        e6x e6xVar;
        Object value;
        Object objA;
        tr20 tr20Var;
        egc egcVar;
        cje cjeVar;
        bje bjeVar;
        vie vieVar;
        boolean z;
        vie vieVar2;
        vie vieVar3;
        cje cjeVarG;
        boolean z2;
        boolean z3;
        yie yieVarD;
        Pair pair;
        do {
            e6xVar = this.f;
            value = e6xVar.getValue();
            wr20 wr20Var = (wr20) value;
            wr20Var.getClass();
            if (wr20Var instanceof ur20) {
                ur20 ur20Var = (ur20) wr20Var;
                tr20 tr20Var2 = ur20Var.b;
                objA = ur20Var;
                if (d50.b(j, tr20Var2.a)) {
                    egc egcVar2 = egc.n;
                    if (!StringsKt.T(str) && str.length() <= 200) {
                        String string = StringsKt.r0(eje.f.replace(eje.e.replace(eje.d.replace(str, "-"), ServerSentEventKt.SPACE), ServerSentEventKt.SPACE)).toString();
                        if (StringsKt.T(string) || !eje.b.f(string)) {
                            string = null;
                        }
                        if (string != null) {
                            int i = 0;
                            while (true) {
                                if (i >= string.length()) {
                                    if (!StringsKt.M(string, ',')) {
                                        z = false;
                                        break;
                                    }
                                    break;
                                } else if (!w52.u(eje.a, string.charAt(i))) {
                                    i++;
                                }
                                z = true;
                                break;
                            }
                            Iterator it = eje.f(string).iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    tr20Var = tr20Var2;
                                    egcVar = egcVar2;
                                    vieVar2 = null;
                                    break;
                                }
                                Pair pair2 = (Pair) it.next();
                                String str2 = (String) pair2.b;
                                String str3 = (String) pair2.c;
                                char[] cArr = eje.c;
                                tr20Var = tr20Var2;
                                int i2 = 0;
                                while (true) {
                                    if (i2 >= str2.length()) {
                                        z2 = false;
                                        break;
                                    } else {
                                        if (w52.u(cArr, str2.charAt(i2))) {
                                            z2 = true;
                                            break;
                                        }
                                        i2++;
                                    }
                                }
                                egcVar = egcVar2;
                                int i3 = 0;
                                while (true) {
                                    if (i3 >= str3.length()) {
                                        z3 = false;
                                        break;
                                    } else {
                                        if (w52.u(cArr, str3.charAt(i3))) {
                                            z3 = true;
                                            break;
                                        }
                                        i3++;
                                    }
                                }
                                if (z2 && z3) {
                                    if (!z && z2 != z3) {
                                        String str4 = z2 ? str2 : str3;
                                        String str5 = z2 ? str3 : str2;
                                        int iA = eje.a(str4);
                                        int iA2 = eje.a(str5);
                                        if (iA <= 1 && iA2 <= 1) {
                                            if (StringsKt.L(str5, "-", false) || StringsKt.L(str5, Marker.ANY_NON_NULL_MARKER, false)) {
                                            }
                                            if (vieVar2 != null) {
                                                break;
                                            }
                                            tr20Var2 = tr20Var;
                                            egcVar2 = egcVar;
                                        }
                                    }
                                    yie yieVarD2 = eje.d(str2);
                                    if (yieVarD2 != null && (yieVarD = eje.d(str3)) != null) {
                                        aje ajeVar = yieVarD2.d;
                                        aje ajeVar2 = yieVarD.d;
                                        if (ajeVar == null || ajeVar2 == null) {
                                            if (ajeVar != null) {
                                                pair = ajeVar.isLatitude() ? new Pair(yieVarD2, yieVarD) : new Pair(yieVarD, yieVarD2);
                                            } else {
                                                pair = (ajeVar2 == null || !ajeVar2.isLatitude()) ? new Pair(yieVarD2, yieVarD) : new Pair(yieVarD, yieVarD2);
                                            }
                                        } else if (ajeVar.isLatitude() && ajeVar2.isLongitude()) {
                                            pair = new Pair(yieVarD2, yieVarD);
                                        } else {
                                            pair = (ajeVar.isLongitude() && ajeVar2.isLatitude()) ? new Pair(yieVarD, yieVarD2) : null;
                                        }
                                        if (pair != null) {
                                            yie yieVar = (yie) pair.b;
                                            yie yieVar2 = (yie) pair.c;
                                            Double dB = eje.b(yieVar, xie.LATITUDE);
                                            if (dB != null) {
                                                double dDoubleValue = dB.doubleValue();
                                                Double dB2 = eje.b(yieVar2, xie.LONGITUDE);
                                                vieVar2 = dB2 != null ? new vie(dDoubleValue, dB2.doubleValue(), (n3l) null) : null;
                                            }
                                        }
                                    }
                                    if (vieVar2 != null) {
                                        break;
                                        break;
                                    } else {
                                        tr20Var2 = tr20Var;
                                        egcVar2 = egcVar;
                                    }
                                }
                                if (vieVar2 != null) {
                                    break;
                                    break;
                                } else {
                                    tr20Var2 = tr20Var;
                                    egcVar2 = egcVar;
                                }
                            }
                            if (vieVar2 != null) {
                                cjeVarG = eje.g(vieVar2);
                            } else {
                                Iterator it2 = eje.f(string).iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        vieVar3 = null;
                                        break;
                                    }
                                    Pair pair3 = (Pair) it2.next();
                                    String str6 = (String) pair3.b;
                                    String str7 = (String) pair3.c;
                                    if (!eje.c(str6) && !eje.c(str7)) {
                                        Double dE = eje.e(str6);
                                        qt8 qt8Var = dE != null ? new qt8(dE.doubleValue()) : null;
                                        Double dE2 = eje.e(str7);
                                        qt8 qt8Var2 = dE2 != null ? new qt8(dE2.doubleValue()) : null;
                                        if (qt8Var != null && qt8Var2 != null) {
                                            vieVar3 = new vie(qt8Var.a, qt8Var2.a, (n3l) null);
                                            if (eje.g(vieVar3) instanceof bje) {
                                                break;
                                            }
                                        }
                                    }
                                }
                                cjeVarG = vieVar3 != null ? eje.g(vieVar3) : null;
                            }
                            if (cjeVarG != null) {
                                cjeVar = cjeVarG;
                            }
                            if (cjeVar instanceof bje) {
                                bjeVar = (bje) cjeVar;
                            } else {
                                bjeVar = null;
                            }
                            if (bjeVar != null) {
                                vieVar = bjeVar.b;
                            } else {
                                vieVar = null;
                            }
                            objA = ur20.a(ur20Var, tr20.a(tr20Var, null, null, vieVar, str, null, null, false, 487));
                        }
                        cjeVar = egcVar;
                        if (cjeVar instanceof bje) {
                            bjeVar = (bje) cjeVar;
                        } else {
                            bjeVar = null;
                        }
                        if (bjeVar != null) {
                            vieVar = bjeVar.b;
                        } else {
                            vieVar = null;
                        }
                        objA = ur20.a(ur20Var, tr20.a(tr20Var, null, null, vieVar, str, null, null, false, 487));
                    }
                    tr20Var = tr20Var2;
                    egcVar = egcVar2;
                    cjeVar = egcVar;
                    if (cjeVar instanceof bje) {
                        bjeVar = (bje) cjeVar;
                    } else {
                        bjeVar = null;
                    }
                    if (bjeVar != null) {
                        vieVar = bjeVar.b;
                    } else {
                        vieVar = null;
                    }
                    objA = ur20.a(ur20Var, tr20.a(tr20Var, null, null, vieVar, str, null, null, false, 487));
                }
            } else {
                objA = wr20Var;
            }
        } while (!e6xVar.k(value, objA));
    }
}
