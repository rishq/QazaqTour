package defpackage;

import ch.qos.logback.classic.Level;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cjx {
    public static final long e;
    public static final /* synthetic */ int f = 0;
    public final k98 a;
    public final ofy b;
    public final v2y c;
    public final v2y d;

    static {
        vu9 vu9Var = wu9.c;
        e = bb20.G0(1, cv9.DAYS);
    }

    public cjx(k98 k98Var, ofy ofyVar) {
        k98Var.getClass();
        ofyVar.getClass();
        this.a = k98Var;
        this.b = ofyVar;
        this.c = myh.b(new qtw((byte) 23));
        this.d = myh.b(new qtw((byte) 24));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00c6, code lost:
    
        if (defpackage.jq6.x(r13, r2, r0) == r1) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.util.LinkedHashMap r12, defpackage.yk6 r13) {
        /*
            Method dump skipped, instruction units count: 219
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cjx.a(java.util.LinkedHashMap, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(yk6 yk6Var) {
        yix yixVar;
        String str;
        if (yk6Var instanceof yix) {
            yixVar = (yix) yk6Var;
            int i = yixVar.j;
            if ((i & Level.ALL_INT) != 0) {
                yixVar.j = i - Level.ALL_INT;
            } else {
                yixVar = new yix(this, yk6Var);
            }
        } else {
            yixVar = new yix(this, yk6Var);
        }
        Object objM = yixVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = yixVar.j;
        ofy ofyVar = this.b;
        try {
            if (i2 == 0) {
                hzg.W(objM);
                ycd data = this.a.getData();
                yixVar.j = 1;
                objM = cn3.M(data, yixVar);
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
            str = (String) ((ghl) objM).c((d0r) this.c.getValue());
        } catch (IOException e2) {
            tfj.k(ofyVar.a(), "SubscriptionCacheDelegate", "error getting cached QazaqTourSubscription map", e2, null, null, 24);
            str = null;
        }
        if (str == null) {
            return null;
        }
        try {
            t8h t8hVar = u8h.d;
            t8hVar.getClass();
            return (Map) t8hVar.b(new ydi(wix.Companion.serializer(), y20.Companion.serializer()), str);
        } catch (Exception e3) {
            tfj.k(ofyVar.a(), "SubscriptionCacheDelegate", "Error loading cached subscription map data", e3, null, null, 24);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(List list, yk6 yk6Var) {
        zix zixVar;
        if (yk6Var instanceof zix) {
            zixVar = (zix) yk6Var;
            int i = zixVar.k;
            if ((i & Level.ALL_INT) != 0) {
                zixVar.k = i - Level.ALL_INT;
            } else {
                zixVar = new zix(this, yk6Var);
            }
        } else {
            zixVar = new zix(this, yk6Var);
        }
        Object objB = zixVar.i;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = zixVar.k;
        if (i2 == 0) {
            hzg.W(objB);
            zixVar.h = list;
            zixVar.k = 1;
            objB = b(zixVar);
            if (objB == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            list = zixVar.h;
            hzg.W(objB);
        }
        Map map = (Map) objB;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            y20 y20Var = map != null ? (y20) map.get(new wix(tsi.P((y2r) it.next()))) : null;
            Pair pair = y20Var != null ? new Pair(new q20(y20Var.a()), y20Var) : null;
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        Map mapL = sjk.l(arrayList);
        tfj.i(this.b.a(), "SubscriptionCacheDelegate", fbu.l("requested subscriptions that exist in cache: ", mapL), null, 12);
        return mapL;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(yk6 yk6Var) {
        ajx ajxVar;
        if (yk6Var instanceof ajx) {
            ajxVar = (ajx) yk6Var;
            int i = ajxVar.j;
            if ((i & Level.ALL_INT) != 0) {
                ajxVar.j = i - Level.ALL_INT;
            } else {
                ajxVar = new ajx(this, yk6Var);
            }
        } else {
            ajxVar = new ajx(this, yk6Var);
        }
        Object obj = ajxVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ajxVar.j;
        Continuation continuation = null;
        ofy ofyVar = this.b;
        try {
            if (i2 == 0) {
                hzg.W(obj);
                tfj.i(ofyVar.a(), "SubscriptionCacheDelegate", "invalidateCache()", null, 12);
                k98 k98Var = this.a;
                h7x h7xVar = new h7x((Object) this, continuation, (byte) 2);
                ajxVar.j = 1;
                if (jq6.x(k98Var, h7xVar, ajxVar) == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
            }
        } catch (IOException e2) {
            tfj.k(ofyVar.a(), "SubscriptionCacheDelegate", "error invalidating QazaqTourSubscription map cache", e2, null, null, 24);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object e(yk6 yk6Var) {
        bjx bjxVar;
        if (yk6Var instanceof bjx) {
            bjxVar = (bjx) yk6Var;
            int i = bjxVar.j;
            if ((i & Level.ALL_INT) != 0) {
                bjxVar.j = i - Level.ALL_INT;
            } else {
                bjxVar = new bjx(this, yk6Var);
            }
        } else {
            bjxVar = new bjx(this, yk6Var);
        }
        Object objM = bjxVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = bjxVar.j;
        ofy ofyVar = this.b;
        long jLongValue = 0;
        try {
            if (i2 == 0) {
                hzg.W(objM);
                ycd data = this.a.getData();
                bjxVar.j = 1;
                objM = cn3.M(data, bjxVar);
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
            Long l = (Long) ((ghl) objM).c((d0r) this.d.getValue());
            if (l != null) {
                jLongValue = l.longValue();
            }
        } catch (IOException e2) {
            tfj.k(ofyVar.a(), "SubscriptionCacheDelegate", "error getting cache timestamp", e2, null, null, 24);
        }
        boolean z = System.currentTimeMillis() - jLongValue > wu9.f(e);
        Boolean boolValueOf = Boolean.valueOf(z);
        tfj.i(ofyVar.a(), "SubscriptionCacheDelegate", d6e.p("isCacheStale: ", z), null, 12);
        return boolValueOf;
    }
}
