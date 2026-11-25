package defpackage;

import ch.qos.logback.classic.Level;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qx4 {
    public final mq50 a;
    public final e6x b;
    public final e6x c;
    public l220 d;
    public final oil e;
    public final ycd f;

    public qx4(mq50 mq50Var) {
        this.a = mq50Var;
        e6x e6xVarO = al6.O(new lx4(y9a.b));
        this.b = e6xVarO;
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        e6x e6xVarO2 = al6.O(aaaVar);
        this.c = e6xVarO2;
        this.e = uq50.f();
        this.f = j740.v(new nfd(e6xVarO, e6xVarO2, new d90(this, null, (byte) 3)));
    }

    public static hw4 b(hw4 hw4Var, Map map) {
        jx4 jx4Var = (jx4) map.get(new h0t(hw4Var.a.a));
        if (jx4Var == null) {
            return hw4Var;
        }
        if (jx4Var instanceof ix4) {
            return hw4.a(hw4Var, ((ix4) jx4Var).a);
        }
        if (jx4Var instanceof hx4) {
            return null;
        }
        k530.a();
        return null;
    }

    public static List h(mx4 mx4Var) {
        List list;
        lx4 lx4Var = mx4Var instanceof lx4 ? (lx4) mx4Var : null;
        return (lx4Var == null || (list = lx4Var.a) == null) ? y9a.b : list;
    }

    public final void a(hw4 hw4Var, boolean z) {
        e6x e6xVar;
        Object value;
        hw4Var.getClass();
        lr10 lr10Var = hw4Var.d;
        if (lr10Var != null) {
            Pair pair = new Pair(new h0t(hw4Var.a.a), new ix4(lr10.a(lr10Var, z)));
            do {
                e6xVar = this.c;
                value = e6xVar.getValue();
            } while (!e6xVar.k(value, sjk.i((Map) value, pair)));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(long j, yk6 yk6Var) {
        nx4 nx4Var;
        if (yk6Var instanceof nx4) {
            nx4Var = (nx4) yk6Var;
            int i = nx4Var.j;
            if ((i & Level.ALL_INT) != 0) {
                nx4Var.j = i - Level.ALL_INT;
            } else {
                nx4Var = new nx4(this, yk6Var);
            }
        } else {
            nx4Var = new nx4(this, yk6Var);
        }
        Object objJ = nx4Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = nx4Var.j;
        if (i2 == 0) {
            hzg.W(objJ);
            nx4Var.j = 1;
            objJ = this.a.j(j, nx4Var);
            if (objJ == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objJ);
        }
        dy4 dy4Var = (dy4) objJ;
        if (dy4Var != null) {
            if (dy4Var instanceof cy4) {
                return new lx4(((cy4) dy4Var).a.a);
            }
            if (dy4Var instanceof by4) {
                return kx4.a;
            }
        }
        k530.a();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0, types: [qx4] */
    /* JADX WARN: Type inference failed for: r14v1, types: [mil] */
    /* JADX WARN: Type inference failed for: r14v2 */
    public final Object d(long j, boolean z, yk6 yk6Var) throws Throwable {
        ox4 ox4Var;
        long j2;
        boolean z2;
        mil milVar;
        l220 l220Var;
        Pair pair;
        mil milVar2;
        if (yk6Var instanceof ox4) {
            ox4Var = (ox4) yk6Var;
            int i = ox4Var.m;
            if ((i & Level.ALL_INT) != 0) {
                ox4Var.m = i - Level.ALL_INT;
            } else {
                ox4Var = new ox4(this, yk6Var);
            }
        } else {
            ox4Var = new ox4(this, yk6Var);
        }
        Object objG = ox4Var.k;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = ox4Var.m;
        e6x e6xVar = this.c;
        e6x e6xVar2 = this.b;
        try {
            try {
                try {
                    if (i2 == 0) {
                        hzg.W(objG);
                        oil oilVar = this.e;
                        ox4Var.j = oilVar;
                        j2 = j;
                        ox4Var.h = j2;
                        z2 = z;
                        ox4Var.i = z2;
                        ox4Var.m = 1;
                        if (oilVar.a(ox4Var) != obj) {
                            milVar = oilVar;
                        }
                        return obj;
                    }
                    if (i2 != 1) {
                        if (i2 == 2) {
                            milVar2 = ox4Var.j;
                            hzg.W(objG);
                            aaa aaaVar = aaa.b;
                            aaaVar.getClass();
                            pair = new Pair((mx4) objG, aaaVar);
                            milVar = milVar2;
                            milVar.c(null);
                            mx4 mx4Var = (mx4) pair.b;
                            Map map = (Map) pair.c;
                            e6xVar2.l(mx4Var);
                            e6xVar.l(map);
                            return mx4Var;
                        }
                        if (i2 != 3) {
                            k530.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        milVar2 = ox4Var.j;
                        hzg.W(objG);
                        pair = (Pair) objG;
                        milVar = milVar2;
                        milVar.c(null);
                        mx4 mx4Var2 = (mx4) pair.b;
                        Map map2 = (Map) pair.c;
                        e6xVar2.l(mx4Var2);
                        e6xVar.l(map2);
                        return mx4Var2;
                    }
                    z2 = ox4Var.i;
                    j2 = ox4Var.h;
                    milVar = ox4Var.j;
                    hzg.W(objG);
                    if (l220Var == null ? false : l220.b(l220Var.a, j2)) {
                        if (z2) {
                            ox4Var.j = milVar;
                            ox4Var.h = j2;
                            ox4Var.i = z2;
                            ox4Var.m = 3;
                            objG = g(j2, ox4Var);
                            if (objG != obj) {
                                milVar2 = milVar;
                                pair = (Pair) objG;
                                milVar = milVar2;
                            }
                        } else {
                            pair = new Pair(e6xVar2.getValue(), e6xVar.getValue());
                        }
                        milVar.c(null);
                        mx4 mx4Var3 = (mx4) pair.b;
                        Map map3 = (Map) pair.c;
                        e6xVar2.l(mx4Var3);
                        e6xVar.l(map3);
                        return mx4Var3;
                    }
                    this.d = new l220(j2);
                    ox4Var.j = milVar;
                    ox4Var.h = j2;
                    ox4Var.i = z2;
                    ox4Var.m = 2;
                    objG = c(j2, ox4Var);
                    if (objG != obj) {
                        milVar2 = milVar;
                        aaa aaaVar2 = aaa.b;
                        aaaVar2.getClass();
                        pair = new Pair((mx4) objG, aaaVar2);
                        milVar = milVar2;
                        milVar.c(null);
                        mx4 mx4Var4 = (mx4) pair.b;
                        Map map4 = (Map) pair.c;
                        e6xVar2.l(mx4Var4);
                        e6xVar.l(map4);
                        return mx4Var4;
                    }
                    return obj;
                } catch (Throwable th) {
                    th = th;
                    this = milVar;
                    this.c(null);
                    throw th;
                }
                l220Var = this.d;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public final hw4 e(long j) {
        Object next;
        Iterator it = h((mx4) this.b.getValue()).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!h0t.a(((hw4) next).a.a, j));
        hw4 hw4Var = (hw4) next;
        if (hw4Var != null) {
            return b(hw4Var, (Map) this.c.getValue());
        }
        return null;
    }

    public final ArrayList f() {
        Map map = (Map) this.c.getValue();
        List listH = h((mx4) this.b.getValue());
        ArrayList arrayList = new ArrayList();
        Iterator it = listH.iterator();
        while (it.hasNext()) {
            hw4 hw4VarB = b((hw4) it.next(), map);
            if (hw4VarB != null) {
                arrayList.add(hw4VarB);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.util.AbstractMap, java.util.LinkedHashMap] */
    public final Serializable g(long j, yk6 yk6Var) {
        px4 px4Var;
        Object linkedHashMap;
        if (yk6Var instanceof px4) {
            px4Var = (px4) yk6Var;
            int i = px4Var.j;
            if ((i & Level.ALL_INT) != 0) {
                px4Var.j = i - Level.ALL_INT;
            } else {
                px4Var = new px4(this, yk6Var);
            }
        } else {
            px4Var = new px4(this, yk6Var);
        }
        Object objC = px4Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = px4Var.j;
        if (i2 == 0) {
            hzg.W(objC);
            px4Var.j = 1;
            objC = c(j, px4Var);
            if (objC == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objC);
        }
        mx4 mx4Var = (mx4) objC;
        boolean z = mx4Var instanceof lx4;
        e6x e6xVar = this.c;
        if (z) {
            List list = ((lx4) mx4Var).a;
            ArrayList arrayList = new ArrayList(jz4.q(10, list));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new h0t(((hw4) it.next()).a.a));
            }
            HashSet hashSetK0 = CollectionsKt.K0(arrayList);
            Map map = (Map) e6xVar.getValue();
            linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                h0t h0tVar = (h0t) entry.getKey();
                long j2 = h0tVar.a;
                if (hashSetK0.contains(h0tVar)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
        } else {
            linkedHashMap = (Map) e6xVar.getValue();
        }
        return new Pair(mx4Var, linkedHashMap);
    }
}
