package defpackage;

import ch.qos.logback.classic.Level;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lre {
    public final tye a;
    public final ti00 b;
    public final io6 c;

    public lre(tye tyeVar, ti00 ti00Var, io6 io6Var) {
        tyeVar.getClass();
        ti00Var.getClass();
        io6Var.getClass();
        this.a = tyeVar;
        this.b = ti00Var;
        this.c = io6Var;
    }

    public static ire a(List list, List list2) {
        List list3 = list2;
        int iA = rjk.a(jz4.q(10, list3));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        for (Object obj : list3) {
            linkedHashMap.put(new v30(((udl) obj).a), obj);
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            v30 v30Var = (v30) it.next();
            long j = v30Var.a;
            udl udlVar = (udl) linkedHashMap.get(v30Var);
            if (udlVar != null) {
                arrayList.add(udlVar);
            }
        }
        return new ire(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:54:0x012e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0130  */
    /* JADX WARN: Code duplicated, block: B:58:0x0135  */
    /* JADX WARN: Code duplicated, block: B:60:0x013a  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public final Object b(yk6 yk6Var, vie vieVar, ArrayList arrayList) {
        kre kreVar;
        List list;
        List list2;
        tdl tdlVar;
        Object obj;
        if (yk6Var instanceof kre) {
            kreVar = (kre) yk6Var;
            int i = kreVar.k;
            if ((i & Level.ALL_INT) != 0) {
                kreVar.k = i - Level.ALL_INT;
            } else {
                kreVar = new kre(this, yk6Var);
            }
        } else {
            kreVar = new kre(this, yk6Var);
        }
        Object objA = kreVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = kreVar.k;
        int i3 = 1;
        Object obj2 = null;
        if (i2 == 0) {
            hzg.W(objA);
            kreVar.h = arrayList;
            kreVar.k = 1;
            lqb lqbVar = new lqb(new pqb(vieVar.b, vieVar.c));
            ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(new fsb(((v30) it.next()).a));
            }
            objA = this.a.a(lqbVar, CollectionsKt.Q0(arrayList2), kreVar);
            if (objA != vo6Var) {
                list = arrayList;
            }
            return vo6Var;
        }
        if (i2 == 1) {
            list = kreVar.h;
            hzg.W(objA);
        } else {
            if (i2 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            list2 = kreVar.h;
            hzg.W(objA);
        }
        if (((List) objA).isEmpty()) {
            obj = null;
        } else {
            obj = objA;
        }
        List list3 = (List) obj;
        return list3 != null ? a(list2, list3) : hre.a;
        rye ryeVar = (rye) objA;
        if (!(ryeVar instanceof qye)) {
            if (!Intrinsics.f(ryeVar, pye.a)) {
                if (ryeVar instanceof oye) {
                    return gre.a;
                }
                k530.a();
                return null;
            }
            kreVar.h = list;
            kreVar.k = 2;
            objA = ln1.K0(this.c, new lfc((Object) this, (Object) list, (Continuation) null, (byte) 26), kreVar);
            if (objA != vo6Var) {
                list2 = list;
                if (((List) objA).isEmpty()) {
                    obj = objA;
                } else {
                    obj = null;
                }
                List list4 = (List) obj;
                if (list4 != null) {
                }
            }
            return vo6Var;
        }
        List<isb> list5 = ((qye) ryeVar).a;
        ArrayList arrayList3 = new ArrayList(jz4.q(10, list5));
        for (isb isbVar : list5) {
            isbVar.getClass();
            long j = isbVar.a;
            long j2 = isbVar.m;
            String str = isbVar.c;
            double d = isbVar.i;
            int i4 = vdl.a[isbVar.h.ordinal()];
            if (i4 == i3) {
                tdlVar = tdl.Easy;
            } else if (i4 == 2) {
                tdlVar = tdl.Moderate;
            } else if (i4 == 3) {
                tdlVar = tdl.Hard;
            } else {
                if (i4 != 4) {
                    k530.a();
                    return obj2;
                }
                tdlVar = tdl.Strenuous;
            }
            arrayList3.add(new udl(j, j2, str, d, tdlVar, isbVar.n));
            i3 = 1;
            obj2 = null;
        }
        return a(list, arrayList3);
    }
}
