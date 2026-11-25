package defpackage;

import ch.qos.logback.classic.Level;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class j1o {
    public final m0k a;
    public final dc8 b;
    public final rle c;
    public final ti00 d;

    public j1o(m0k m0kVar, dc8 dc8Var, rle rleVar, ti00 ti00Var) {
        m0kVar.getClass();
        dc8Var.getClass();
        rleVar.getClass();
        ti00Var.getClass();
        this.a = m0kVar;
        this.b = dc8Var;
        this.c = rleVar;
        this.d = ti00Var;
    }

    /* JADX WARN: Code duplicated, block: B:71:0x0152  */
    /* JADX WARN: Code duplicated, block: B:74:0x0172  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Instruction removed from duplicated block: B:71:0x0152, please report this as an issue */
    public final Object a(ArrayList arrayList, List list, yk6 yk6Var) {
        f1o f1oVar;
        Object fctVar;
        Map map;
        Object fctVar2;
        Map map2;
        Object fctVar3;
        Map map3;
        List list2;
        Map map4;
        Map map5;
        Throwable th;
        Map map6;
        Object fctVar4;
        Throwable thB;
        aaa aaaVar;
        if (yk6Var instanceof f1o) {
            f1oVar = (f1o) yk6Var;
            int i = f1oVar.o;
            if ((i & Level.ALL_INT) != 0) {
                f1oVar.o = i - Level.ALL_INT;
            } else {
                f1oVar = new f1o(this, yk6Var);
            }
        } else {
            f1oVar = new f1o(this, yk6Var);
        }
        Object objC = f1oVar.m;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = f1oVar.o;
        try {
            try {
                try {
                    try {
                        if (i2 == 0) {
                            hzg.W(objC);
                            ect ectVar = gct.c;
                            f1oVar.h = arrayList;
                            f1oVar.i = list;
                            f1oVar.j = null;
                            f1oVar.o = 1;
                            objC = c(f1oVar);
                            if (objC == obj) {
                            }
                            return obj;
                        }
                        if (i2 != 1) {
                            if (i2 != 2) {
                                k530.f("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            map6 = f1oVar.l;
                            map5 = f1oVar.k;
                            map4 = f1oVar.j;
                            list2 = f1oVar.i;
                            try {
                                hzg.W(objC);
                                fctVar4 = (Map) objC;
                                ect ectVar2 = gct.c;
                            } catch (Throwable th2) {
                                th = th2;
                                ect ectVar3 = gct.c;
                                fctVar4 = new fct(th);
                            }
                            thB = gct.b(fctVar4);
                            if (thB != null) {
                                list2.add("Map/trail names unavailable: " + thB.getMessage());
                            }
                            aaaVar = aaa.b;
                            aaaVar.getClass();
                            if (fctVar4 instanceof fct) {
                                fctVar4 = aaaVar;
                            }
                            return new l1o(map4, map5, map6, (Map) fctVar4);
                        }
                        list = f1oVar.i;
                        arrayList = f1oVar.h;
                        hzg.W(objC);
                        f1oVar.h = null;
                        f1oVar.i = list;
                        f1oVar.j = map;
                        f1oVar.k = map2;
                        f1oVar.l = map3;
                        f1oVar.o = 2;
                        Object objD = d(arrayList, f1oVar);
                        if (objD != obj) {
                            list2 = list;
                            map4 = map;
                            map5 = map2;
                            objC = objD;
                            map6 = map3;
                            fctVar4 = (Map) objC;
                            ect ectVar4 = gct.c;
                            thB = gct.b(fctVar4);
                            if (thB != null) {
                                list2.add("Map/trail names unavailable: " + thB.getMessage());
                            }
                            aaaVar = aaa.b;
                            aaaVar.getClass();
                            if (fctVar4 instanceof fct) {
                                fctVar4 = aaaVar;
                            }
                            return new l1o(map4, map5, map6, (Map) fctVar4);
                        }
                        return obj;
                    } catch (Throwable th3) {
                        list2 = list;
                        map4 = map;
                        map5 = map2;
                        th = th3;
                        map6 = map3;
                        ect ectVar5 = gct.c;
                        fctVar4 = new fct(th);
                    }
                    fctVar2 = b();
                } catch (Throwable th4) {
                    ect ectVar6 = gct.c;
                    fctVar2 = new fct(th4);
                }
                fctVar = (Map) objC;
                ect ectVar7 = gct.c;
            } catch (Throwable th5) {
                ect ectVar8 = gct.c;
                fctVar = new fct(th5);
            }
            fctVar3 = e();
        } catch (Throwable th6) {
            ect ectVar9 = gct.c;
            fctVar3 = new fct(th6);
        }
        Throwable thB2 = gct.b(fctVar);
        if (thB2 != null) {
            list.add("Map tile DB unavailable: " + thB2.getMessage());
        }
        aaa aaaVar2 = aaa.b;
        aaaVar2.getClass();
        if (fctVar instanceof fct) {
            fctVar = aaaVar2;
        }
        map = (Map) fctVar;
        Throwable thB3 = gct.b(fctVar2);
        if (thB3 != null) {
            list.add("Area table unavailable: " + thB3.getMessage());
        }
        aaa aaaVar3 = aaa.b;
        aaaVar3.getClass();
        if (fctVar2 instanceof fct) {
            fctVar2 = aaaVar3;
        }
        map2 = (Map) fctVar2;
        Throwable thB4 = gct.b(fctVar3);
        if (thB4 != null) {
            list.add("Park table unavailable: " + thB4.getMessage());
        }
        aaa aaaVar4 = aaa.b;
        aaaVar4.getClass();
        if (fctVar3 instanceof fct) {
            fctVar3 = aaaVar4;
        }
        map3 = (Map) fctVar3;
    }

    public final LinkedHashMap b() {
        List list = (List) khg.x0(this.b.a, true, false, new tt7((byte) 23));
        ArrayList<qpa> arrayList = new ArrayList();
        for (Object obj : list) {
            if (!StringsKt.T(((qpa) obj).c)) {
                arrayList.add(obj);
            }
        }
        int iA = rjk.a(jz4.q(10, arrayList));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        for (qpa qpaVar : arrayList) {
            linkedHashMap.put(qpaVar.c, qpaVar.b);
        }
        return linkedHashMap;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable c(yk6 yk6Var) throws q2 {
        g1o g1oVar;
        if (yk6Var instanceof g1o) {
            g1oVar = (g1o) yk6Var;
            int i = g1oVar.j;
            if ((i & Level.ALL_INT) != 0) {
                g1oVar.j = i - Level.ALL_INT;
            } else {
                g1oVar = new g1o(this, yk6Var);
            }
        } else {
            g1oVar = new g1o(this, yk6Var);
        }
        Object objM = g1oVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = g1oVar.j;
        if (i2 == 0) {
            hzg.W(objM);
            dgd dgdVarB = ((qty) this.a).b();
            g1oVar.j = 1;
            objM = cn3.M(dgdVarB, g1oVar);
            if (objM == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objM);
        }
        Iterable<u0k> iterable = (Iterable) objM;
        int iA = rjk.a(jz4.q(10, iterable));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        for (u0k u0kVar : iterable) {
            linkedHashMap.put(u0kVar.c, new oik(u0kVar.d.name(), u0kVar.e, u0kVar.f));
        }
        return linkedHashMap;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:62:0x013a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x00d4 -> B:61:0x0138). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x011d -> B:58:0x0122). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x0129 -> B:60:0x012d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object d(java.util.List r14, defpackage.yk6 r15) {
        /*
            Method dump skipped, instruction units count: 329
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j1o.d(java.util.List, yk6):java.lang.Object");
    }

    public final Map e() {
        List<uqa> list = (List) khg.x0(this.b.a, true, false, new tt7((byte) 24));
        ArrayList arrayList = new ArrayList();
        for (uqa uqaVar : list) {
            String str = uqaVar.c;
            Pair pair = null;
            if (str != null) {
                if (StringsKt.T(str)) {
                    str = null;
                }
                if (str != null) {
                    pair = new Pair(Long.valueOf(uqaVar.b), str);
                }
            }
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        return sjk.l(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable f(long j, yk6 yk6Var) {
        i1o i1oVar;
        Serializable fctVar;
        if (yk6Var instanceof i1o) {
            i1oVar = (i1o) yk6Var;
            int i = i1oVar.j;
            if ((i & Level.ALL_INT) != 0) {
                i1oVar.j = i - Level.ALL_INT;
            } else {
                i1oVar = new i1o(this, yk6Var);
            }
        } else {
            i1oVar = new i1o(this, yk6Var);
        }
        Object objB = i1oVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = i1oVar.j;
        try {
            if (i2 == 0) {
                hzg.W(objB);
                ect ectVar = gct.c;
                ti00 ti00Var = this.d;
                yh00 yh00Var = new yh00(j, null, null, di00.c, 14);
                i1oVar.j = 1;
                objB = ti00Var.b(yh00Var, i1oVar);
                if (objB == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(objB);
            }
            t60 t60VarO = aij.O((xkz) objB);
            fctVar = t60VarO != null ? t60VarO.c.c : null;
            ect ectVar2 = gct.c;
        } catch (Throwable th) {
            ect ectVar3 = gct.c;
            fctVar = new fct(th);
        }
        if (fctVar instanceof fct) {
            return null;
        }
        return fctVar;
    }
}
