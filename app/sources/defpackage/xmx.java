package defpackage;

import ch.qos.logback.classic.Level;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xmx {
    public final to6 a;
    public final mgq b;
    public final ofy c;
    public final io6 d;
    public final skd e;
    public final cjx f;

    public xmx(to6 to6Var, mgq mgqVar, ofy ofyVar, io6 io6Var, k98 k98Var, skd skdVar) {
        to6Var.getClass();
        mgqVar.getClass();
        ofyVar.getClass();
        io6Var.getClass();
        k98Var.getClass();
        this.a = to6Var;
        this.b = mgqVar;
        this.c = ofyVar;
        this.d = io6Var;
        this.e = skdVar;
        this.f = new cjx(k98Var, ofyVar);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x011a A[LOOP:0: B:37:0x0114->B:39:0x011a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Serializable a(List list, yk6 yk6Var) {
        tmx tmxVar;
        LinkedHashMap linkedHashMap;
        LinkedHashMap linkedHashMap2;
        if (yk6Var instanceof tmx) {
            tmxVar = (tmx) yk6Var;
            int i = tmxVar.k;
            if ((i & Level.ALL_INT) != 0) {
                tmxVar.k = i - Level.ALL_INT;
            } else {
                tmxVar = new tmx(this, yk6Var);
            }
        } else {
            tmxVar = new tmx(this, yk6Var);
        }
        Object objE = tmxVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = tmxVar.k;
        if (i2 == 0) {
            hzg.W(objE);
            tmxVar.k = 1;
            objE = this.b.e(list, tmxVar);
            if (objE != vo6Var) {
            }
            return vo6Var;
        }
        if (i2 == 1) {
            hzg.W(objE);
        } else {
            if (i2 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            linkedHashMap = tmxVar.h;
            hzg.W(objE);
        }
        linkedHashMap2 = new LinkedHashMap(rjk.a(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            linkedHashMap2.put(new q20(((y2r) entry.getKey()).a()), entry.getValue());
        }
        return linkedHashMap2;
        Map map = (Map) objE;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        LinkedHashMap linkedHashMap4 = new LinkedHashMap(rjk.a(map.size()));
        for (Map.Entry entry2 : map.entrySet()) {
            Object key = entry2.getKey();
            Object fctVar = (y20) entry2.getValue();
            ofy ofyVar = this.c;
            if (fctVar != null) {
                if (fctVar instanceof e20) {
                    e20 e20Var = (e20) fctVar;
                    y2r y2rVar = (y2r) entry2.getKey();
                    if (y2rVar instanceof r2r) {
                        String str = ((r2r) y2rVar).c;
                        str.getClass();
                        e20Var.e = str;
                    }
                }
                tfj.i(ofyVar.a(), "SubscriptionRepositoryImpl", rr4.j(entry2.getKey(), "successfully fetched a subscription for - "), null, 12);
                linkedHashMap3.put(entry2.getKey(), fctVar);
                ect ectVar = gct.c;
            } else {
                tfj.k(ofyVar.a(), "SubscriptionRepositoryImpl", rr4.j(entry2.getKey(), "Error fetching AllTrailsSubscription for "), null, null, null, 28);
                ect ectVar2 = gct.c;
                fctVar = new fct(new Exception("Error fetching AllTrailsSubscription"));
            }
            linkedHashMap4.put(key, new gct(fctVar));
        }
        tmxVar.h = linkedHashMap4;
        tmxVar.k = 2;
        if (this.f.a(linkedHashMap3, tmxVar) != vo6Var) {
            linkedHashMap = linkedHashMap4;
            linkedHashMap2 = new LinkedHashMap(rjk.a(linkedHashMap.size()));
            while (r0.hasNext()) {
                linkedHashMap2.put(new q20(((y2r) entry.getKey()).a()), entry.getValue());
            }
            return linkedHashMap2;
        }
        return vo6Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(y2r y2rVar, yk6 yk6Var) {
        umx umxVar;
        if (yk6Var instanceof umx) {
            umxVar = (umx) yk6Var;
            int i = umxVar.k;
            if ((i & Level.ALL_INT) != 0) {
                umxVar.k = i - Level.ALL_INT;
            } else {
                umxVar = new umx(this, yk6Var);
            }
        } else {
            umxVar = new umx(this, yk6Var);
        }
        Object objE = umxVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = umxVar.k;
        if (i2 == 0) {
            hzg.W(objE);
            List listC = a.c(y2rVar);
            umxVar.h = y2rVar;
            umxVar.k = 1;
            objE = this.b.e(listC, umxVar);
            if (objE == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            y2rVar = umxVar.h;
            hzg.W(objE);
        }
        y20 y20Var = (y20) ((Map) objE).get(y2rVar);
        if (y20Var != null) {
            ect ectVar = gct.c;
            return y20Var;
        }
        ect ectVar2 = gct.c;
        return new fct(new Exception("Error fetching AllTrailsSubscription"));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable c(List list, yk6 yk6Var) {
        vmx vmxVar;
        if (yk6Var instanceof vmx) {
            vmxVar = (vmx) yk6Var;
            int i = vmxVar.k;
            if ((i & Level.ALL_INT) != 0) {
                vmxVar.k = i - Level.ALL_INT;
            } else {
                vmxVar = new vmx(this, yk6Var);
            }
        } else {
            vmxVar = new vmx(this, yk6Var);
        }
        Object objC = vmxVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = vmxVar.k;
        if (i2 == 0) {
            hzg.W(objC);
            vmxVar.h = list;
            vmxVar.k = 1;
            objC = this.f.c(list, vmxVar);
            if (objC == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            list = vmxVar.h;
            hzg.W(objC);
        }
        Map map = (Map) objC;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (y2r y2rVar : list) {
            y20 y20Var = (y20) map.get(new q20(y2rVar.a()));
            if (y20Var != null) {
                linkedHashMap.put(new q20(y2rVar.a()), new gct(y20Var));
            }
        }
        tfj.i(this.c.a(), "SubscriptionRepositoryImpl", "getCachedSubscriptions: " + linkedHashMap, null, 12);
        return linkedHashMap;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(f2t f2tVar, boolean z, yk6 yk6Var) {
        wmx wmxVar;
        Object objV;
        if (yk6Var instanceof wmx) {
            wmxVar = (wmx) yk6Var;
            int i = wmxVar.k;
            if ((i & Level.ALL_INT) != 0) {
                wmxVar.k = i - Level.ALL_INT;
            } else {
                wmxVar = new wmx(this, yk6Var);
            }
        } else {
            wmxVar = new wmx(this, yk6Var);
        }
        Object obj = wmxVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = wmxVar.k;
        Object obj2 = null;
        if (i2 == 0) {
            hzg.W(obj);
            wmxVar.h = f2tVar;
            wmxVar.k = 1;
            objV = this.e.v(z, wmxVar);
            if (objV == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            f2tVar = wmxVar.h;
            hzg.W(obj);
            objV = ((gct) obj).b;
        }
        if (gct.b(objV) != null) {
            tfj.k(this.c.a(), "SubscriptionRepositoryImpl", "Error fetching RetailRenewalOffers", null, null, null, 28);
            return null;
        }
        for (Object obj3 : (List) objV) {
            if (((j2t) obj3).b == f2tVar) {
                obj2 = obj3;
                break;
            }
        }
        return (j2t) obj2;
    }

    public final void e() {
        tfj.i(this.c.a(), "SubscriptionRepositoryImpl", "invalidateSubscriptionCache()", null, 12);
        ln1.f0(this.a, this.d, null, new egt(this, null, (byte) 23), 2);
    }
}
