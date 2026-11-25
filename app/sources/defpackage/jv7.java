package defpackage;

import ch.qos.logback.classic.Level;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jv7 implements wu7 {
    public static final s1u l = new s1u(0.0d, 0.0d, 0.0d, null, new cuq(new double[0][], new guq(a.c(fg9.ELEVATION), a.c(Double.valueOf(100000.0d)))));
    public final s9 a;
    public final bov b;
    public final yza c;
    public final xu7 d;
    public final pyx e;
    public final ofy f;
    public final hue g;
    public final fue h;
    public final xu6 i;
    public final ko40 j;
    public final doe k;

    public jv7(s9 s9Var, bov bovVar, yza yzaVar, xu7 xu7Var, pyx pyxVar, ofy ofyVar, hue hueVar, fue fueVar, xu6 xu6Var, ko40 ko40Var, doe doeVar, ga6 ga6Var) {
        s9Var.getClass();
        bovVar.getClass();
        yzaVar.getClass();
        xu7Var.getClass();
        pyxVar.getClass();
        ofyVar.getClass();
        hueVar.getClass();
        fueVar.getClass();
        doeVar.getClass();
        this.a = s9Var;
        this.b = bovVar;
        this.c = yzaVar;
        this.d = xu7Var;
        this.e = pyxVar;
        this.f = ofyVar;
        this.g = hueVar;
        this.h = fueVar;
        this.i = xu6Var;
        this.j = ko40Var;
        this.k = doeVar;
    }

    public static boolean a(List list) {
        Boolean boolValueOf;
        Object objFirstOrNull = CollectionsKt.firstOrNull(list);
        Object objF0 = CollectionsKt.f0(list);
        if (objFirstOrNull == null || objF0 == null) {
            boolValueOf = null;
        } else {
            boolValueOf = Boolean.valueOf(xih.g(((vie) objFirstOrNull).b((vie) objF0)) < 500.0d);
        }
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0089  */
    /* JADX WARN: Code duplicated, block: B:27:0x00a8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:31:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00a9 -> B:29:0x00b2). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object b(long r23, java.util.List r25, defpackage.yk6 r26) {
        /*
            Method dump skipped, instruction units count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jv7.b(long, java.util.List, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(h50 h50Var, yk6 yk6Var) {
        zu7 zu7Var;
        Object fctVar;
        if (yk6Var instanceof zu7) {
            zu7Var = (zu7) yk6Var;
            int i = zu7Var.j;
            if ((i & Level.ALL_INT) != 0) {
                zu7Var.j = i - Level.ALL_INT;
            } else {
                zu7Var = new zu7(this, yk6Var);
            }
        } else {
            zu7Var = new zu7(this, yk6Var);
        }
        Object obj = zu7Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = zu7Var.j;
        try {
            if (i2 == 0) {
                hzg.W(obj);
                ect ectVar = gct.c;
                boolean z = h50Var.s;
                xu7 xu7Var = this.d;
                if (z) {
                    ((v78) xu7Var).L(gr20.a(h50Var));
                    ko40 ko40Var = this.j;
                    zu7Var.j = 1;
                    if (ko40Var.o(h50Var, zu7Var) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    ((v78) xu7Var).j(gr20.a(h50Var));
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
            }
            fctVar = Unit.a;
            ect ectVar2 = gct.c;
        } catch (Throwable th) {
            ect ectVar3 = gct.c;
            fctVar = new fct(th);
        }
        Throwable thB = gct.b(fctVar);
        if (thB != null) {
            tfj.k(this.f.a(), "CustomRoutesRepositoryImpl", "Failed to delete waypoint!", thB, null, null, 24);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(cuq cuqVar, pau pauVar, yk6 yk6Var) {
        av7 av7Var;
        jv7 jv7Var;
        Object objA;
        p9u p9uVar;
        if (yk6Var instanceof av7) {
            av7Var = (av7) yk6Var;
            int i = av7Var.j;
            if ((i & Level.ALL_INT) != 0) {
                av7Var.j = i - Level.ALL_INT;
            } else {
                av7Var = new av7(this, yk6Var);
            }
        } else {
            av7Var = new av7(this, yk6Var);
        }
        Object obj = av7Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = av7Var.j;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(obj);
            jv7Var = this;
            x11 x11Var = new x11(cuqVar, pauVar, jv7Var, continuation, (byte) 4);
            tr1 tr1Var = new tr1(2, continuation, (byte) 23);
            av7Var.j = 1;
            objA = jv7Var.c.a(x11Var, tr1Var, av7Var);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objA = ((gct) obj).b;
            jv7Var = this;
        }
        Throwable thB = gct.b(objA);
        if (thB != null) {
            tfj.k(jv7Var.f.a(), "CustomRoutesRepositoryImpl", "Error getting map matched route", thB, null, null, 24);
            return ga6.c(thB);
        }
        q9u q9uVar = (q9u) objA;
        Iterator it = q9uVar.a.iterator();
        do {
            if (!it.hasNext()) {
                p9uVar = null;
                break;
            }
            p9uVar = ((m9u) it.next()).b;
        } while (p9uVar == null);
        if (p9uVar != null) {
            String str = p9uVar.a;
            String str2 = p9uVar.c;
            hr7 hr7Var = ir7.Companion;
            String str3 = p9uVar.b;
            hr7Var.getClass();
            return new sue(new mue(str, str2, hr7.a(str3)), new IllegalStateException(rr4.l("Map match route error: ", str)));
        }
        List list = q9uVar.a;
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Iterable iterable = ((m9u) it2.next()).a;
            if (iterable == null) {
                iterable = y9a.b;
            }
            oz4.w(arrayList, iterable);
        }
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            String str4 = ((qov) it3.next()).a;
            List listJ = iz4.j(fg9.LATITUDE, fg9.LONGITUDE);
            Double dValueOf = Double.valueOf(100000.0d);
            arrayList2.add(new cci(l3j.D(str4, new guq(listJ, iz4.j(dValueOf, dValueOf))), false, null));
        }
        y9a y9aVar = y9a.b;
        List list2 = q9uVar.b;
        ArrayList arrayList3 = new ArrayList(jz4.q(10, list2));
        Iterator it4 = list2.iterator();
        while (it4.hasNext()) {
            arrayList3.add(iyi.M((iov) it4.next()));
        }
        tyt tytVar = new tyt(arrayList2, y9aVar, arrayList3);
        if (q9uVar.c <= 0 && !arrayList2.isEmpty()) {
            return new tue(tytVar);
        }
        oue.a.getClass();
        return new sue(kue.b, new IllegalStateException("Map match returned no valid paths"));
    }

    public final Object e(List list, pau pauVar, kbu kbuVar, yk6 yk6Var) {
        if (a(list)) {
            return doe.b(this.k, a.c(list), pauVar, false, kbuVar, yk6Var);
        }
        tfj.k(this.f.a(), "CustomRoutesRepositoryImpl", "Distance between points is more than 500.0 miles", null, null, null, 28);
        return new sue(new nue(ir7.PointTooFarFromPath), new IllegalStateException("Distance between points is more than 500.0 miles."));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(yk6 yk6Var) {
        bv7 bv7Var;
        Object objA;
        if (yk6Var instanceof bv7) {
            bv7Var = (bv7) yk6Var;
            int i = bv7Var.j;
            if ((i & Level.ALL_INT) != 0) {
                bv7Var.j = i - Level.ALL_INT;
            } else {
                bv7Var = new bv7(this, yk6Var);
            }
        } else {
            bv7Var = new bv7(this, yk6Var);
        }
        Object obj = bv7Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = bv7Var.j;
        Continuation continuation = null;
        byte b = 1;
        if (i2 == 0) {
            hzg.W(obj);
            hp2 hp2Var = new hp2(this, continuation, b);
            tr1 tr1Var = new tr1(2, continuation, (byte) 24);
            bv7Var.j = 1;
            objA = this.c.a(hp2Var, tr1Var, bv7Var);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objA = ((gct) obj).b;
        }
        Throwable thB = gct.b(objA);
        if (thB == null) {
            return new tue((f8u) objA);
        }
        tfj.k(this.f.a(), "CustomRoutesRepositoryImpl", "Error fetching route info", thB, null, null, 24);
        return ga6.c(thB);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(yk6 yk6Var, pau pauVar, ArrayList arrayList) {
        cv7 cv7Var;
        jv7 jv7Var;
        Object objA;
        if (yk6Var instanceof cv7) {
            cv7Var = (cv7) yk6Var;
            int i = cv7Var.j;
            if ((i & Level.ALL_INT) != 0) {
                cv7Var.j = i - Level.ALL_INT;
            } else {
                cv7Var = new cv7(this, yk6Var);
            }
        } else {
            cv7Var = new cv7(this, yk6Var);
        }
        Object obj = cv7Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = cv7Var.j;
        if (i2 == 0) {
            hzg.W(obj);
            Continuation continuation = null;
            jv7Var = this;
            dv7 dv7Var = new dv7(jv7Var, arrayList, pauVar, continuation, (byte) 0);
            tr1 tr1Var = new tr1(2, continuation, (byte) 25);
            cv7Var.j = 1;
            objA = jv7Var.c.a(dv7Var, tr1Var, cv7Var);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objA = ((gct) obj).b;
            jv7Var = this;
        }
        Throwable thB = gct.b(objA);
        if (thB == null) {
            return new tue((t1u) objA);
        }
        tfj.k(jv7Var.f.a(), "CustomRoutesRepositoryImpl", "Error fetching route metadata info", thB, null, null, 24);
        return ga6.c(thB);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(yk6 yk6Var, pau pauVar, List list) {
        ev7 ev7Var;
        jv7 jv7Var;
        Object objA;
        if (yk6Var instanceof ev7) {
            ev7Var = (ev7) yk6Var;
            int i = ev7Var.j;
            if ((i & Level.ALL_INT) != 0) {
                ev7Var.j = i - Level.ALL_INT;
            } else {
                ev7Var = new ev7(this, yk6Var);
            }
        } else {
            ev7Var = new ev7(this, yk6Var);
        }
        Object obj = ev7Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ev7Var.j;
        if (i2 == 0) {
            hzg.W(obj);
            Continuation continuation = null;
            jv7Var = this;
            dv7 dv7Var = new dv7(jv7Var, list, pauVar, continuation, (byte) 1);
            qs qsVar = new qs((Object) jv7Var, (Object) list, continuation, (byte) 15);
            ev7Var.j = 1;
            objA = jv7Var.c.a(dv7Var, qsVar, ev7Var);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objA = ((gct) obj).b;
            jv7Var = this;
        }
        Throwable thB = gct.b(objA);
        if (thB == null) {
            return new tue((t1u) objA);
        }
        tfj.k(jv7Var.f.a(), "CustomRoutesRepositoryImpl", "Error fetching route metadata info for multi-segment", thB, null, null, 24);
        return ga6.c(thB);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(vie vieVar, pau pauVar, yk6 yk6Var) {
        fv7 fv7Var;
        cuq cuqVar;
        double[] dArr;
        if (yk6Var instanceof fv7) {
            fv7Var = (fv7) yk6Var;
            int i = fv7Var.j;
            if ((i & Level.ALL_INT) != 0) {
                fv7Var.j = i - Level.ALL_INT;
            } else {
                fv7Var = new fv7(this, yk6Var);
            }
        } else {
            fv7Var = new fv7(this, yk6Var);
        }
        Object objE = fv7Var.h;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = fv7Var.j;
        vie vieVarI0 = null;
        if (i2 == 0) {
            hzg.W(objE);
            List listJ = iz4.j(vieVar, vieVar);
            fv7Var.j = 1;
            objE = e(listJ, pauVar, kbu.d, fv7Var);
            if (objE == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objE);
        }
        uue uueVar = (uue) objE;
        if (uueVar != null) {
            if (uueVar instanceof tue) {
                Object obj2 = ((tue) uueVar).a;
                cci cciVar = (cci) CollectionsKt.firstOrNull(((tyt) obj2).a);
                if (cciVar != null && (cuqVar = cciVar.a) != null && (dArr = (double[]) w52.x(cuqVar.a)) != null) {
                    vieVarI0 = x2j.i0(dArr);
                }
                return new lwe(vieVarI0, ((tyt) obj2).c);
            }
            if (uueVar instanceof sue) {
                sue sueVar = (sue) uueVar;
                return new kwe(sueVar.a, sueVar.b);
            }
        }
        k530.a();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public final Object j(List list, pau pauVar, r30 r30Var, yk6 yk6Var) {
        gv7 gv7Var;
        Object objA;
        if (yk6Var instanceof gv7) {
            gv7Var = (gv7) yk6Var;
            int i = gv7Var.j;
            if ((i & Level.ALL_INT) != 0) {
                gv7Var.j = i - Level.ALL_INT;
            } else {
                gv7Var = new gv7(this, yk6Var);
            }
        } else {
            gv7Var = new gv7(this, yk6Var);
        }
        gv7 gv7Var2 = gv7Var;
        Object obj = gv7Var2.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = gv7Var2.j;
        ofy ofyVar = this.f;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(obj);
            if (!a(list)) {
                tfj.h(ofyVar.a(), "CustomRoutesRepositoryImpl", "Distance between points is more than 500.0 miles", null, null, null, 28);
                return new sue(new nue(ir7.PointTooFarFromPath), new IllegalStateException("Distance between points is more than 500.0 miles."));
            }
            ww5 ww5Var = new ww5(this, list, pauVar, r30Var, null, (byte) 2);
            tr1 tr1Var = new tr1(2, continuation, (byte) 26);
            gv7Var2.j = 1;
            objA = this.c.a(ww5Var, tr1Var, gv7Var2);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objA = ((gct) obj).b;
        }
        Throwable thB = gct.b(objA);
        if (thB == null) {
            return new tue((n9y) objA);
        }
        tfj.k(ofyVar.a(), "CustomRoutesRepositoryImpl", "Error fetching take me there route", thB, null, null, 24);
        return ga6.c(thB);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object k(long j, List list, yk6 yk6Var) {
        hv7 hv7Var;
        Object fctVar;
        List list2;
        jv7 jv7Var = this;
        if (yk6Var instanceof hv7) {
            hv7Var = (hv7) yk6Var;
            int i = hv7Var.l;
            if ((i & Level.ALL_INT) != 0) {
                hv7Var.l = i - Level.ALL_INT;
            } else {
                hv7Var = new hv7(jv7Var, yk6Var);
            }
        } else {
            hv7Var = new hv7(jv7Var, yk6Var);
        }
        Object objE = hv7Var.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = hv7Var.l;
        ofy ofyVar = jv7Var.f;
        try {
            if (i2 == 0) {
                hzg.W(objE);
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (((Number) obj).longValue() > 0) {
                        arrayList.add(obj);
                    }
                }
                if (j <= 0) {
                    tfj.k(ofyVar.a(), "CustomRoutesRepositoryImpl", "Cannot reorder routes: map has no remote ID", null, null, null, 28);
                } else if (arrayList.isEmpty()) {
                    tfj.h(ofyVar.a(), "CustomRoutesRepositoryImpl", "No valid route IDs to reorder", null, null, null, 28);
                } else if (arrayList.size() != list.size()) {
                    tfj.k(ofyVar.a(), "CustomRoutesRepositoryImpl", d6e.h(list.size() - arrayList.size(), "Skipping reorder: ", " unresolved route ID(s)"), null, null, null, 28);
                } else if (arrayList.size() != CollectionsKt.Q0(arrayList).size()) {
                    tfj.k(ofyVar.a(), "CustomRoutesRepositoryImpl", "Skipping reorder: duplicate route IDs in " + arrayList, null, null, null, 28);
                } else {
                    ect ectVar = gct.c;
                    b8u b8uVar = new b8u(arrayList);
                    bov bovVar = jv7Var.b;
                    hv7Var.h = list;
                    hv7Var.i = jv7Var;
                    hv7Var.l = 1;
                    objE = bovVar.e(j, b8uVar, hv7Var);
                    if (objE == vo6Var) {
                        return vo6Var;
                    }
                    list2 = list;
                }
                return Unit.a;
            }
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            jv7Var = hv7Var.i;
            list2 = hv7Var.h;
            hzg.W(objE);
            lbt lbtVar = (lbt) objE;
            if (lbtVar.a.b()) {
                tfj.b(jv7Var.f.a(), "CustomRoutesRepositoryImpl", "Routes reordered with success: " + list2, null, 12);
            } else {
                tfj.k(jv7Var.f.a(), "CustomRoutesRepositoryImpl", "Failed to reorder routes: " + lbtVar.a.e, null, null, null, 28);
            }
            fctVar = Unit.a;
            ect ectVar2 = gct.c;
        } catch (Throwable th) {
            ect ectVar3 = gct.c;
            fctVar = new fct(th);
        }
        Throwable thB = gct.b(fctVar);
        if (thB != null) {
            tfj.k(ofyVar.a(), "CustomRoutesRepositoryImpl", "Failed to reorder routes!", thB, null, null, 24);
        }
        return Unit.a;
    }

    public final Long l(z67 z67Var, n3l n3lVar, n3l n3lVar2, n3l n3lVar3) {
        ArrayList arrayListL;
        cck cckVar;
        b40 b40Var = new b40();
        b40Var.setPresentationType(b40.PRESENTATION_TYPE_MAP);
        b40Var.setMarkedForSync(true);
        ws10 ws10Var = this.a.a.k;
        ws10Var.getClass();
        wq10 wq10Var = new wq10();
        wq10Var.setLocalId(ws10Var.n());
        wq10Var.setRemoteId(ws10Var.p());
        b40Var.setUser(wq10Var);
        String str = z67Var.a;
        y67 y67Var = z67Var.d;
        List list = z67Var.g;
        b40Var.setName(str);
        String str2 = z67Var.b;
        if (str2 == null) {
            str2 = "";
        }
        b40Var.setDescription(str2);
        if (list.isEmpty()) {
            List list2 = z67Var.c;
            list2.getClass();
            xwt xwtVar = new xwt();
            xwtVar.setLineSegments(b3j.L(list2));
            arrayListL = iz4.l(xwtVar);
        } else {
            arrayListL = new ArrayList(b3j.N(list, y9a.b));
        }
        b40Var.setRoutes(arrayListL);
        b40Var.setWaypoints(gr20.b(z67Var.f));
        ggz ggzVar = new ggz(ggz.b.Activity, y67Var.a.getUid(), y67Var.b);
        v78 v78Var = (v78) this.d;
        v78Var.checkAttributeExists(ggzVar);
        b40Var.setActivity(ggzVar);
        if (n3lVar != null) {
            cckVar = new cck(null, null, null, null, null, new Double(n3lVar.a), null, n3lVar2 != null ? new Double(n3lVar2.a) : null, null, n3lVar3 != null ? new Double(n3lVar3.a) : null);
        } else {
            cckVar = null;
        }
        b40Var.setMapSummaryStats(cckVar);
        Long l2 = new Long(v78Var.D(b40Var));
        if (l2.longValue() <= 0) {
            l2 = null;
        }
        ofy ofyVar = this.f;
        if (l2 == null) {
            tfj.k(ofyVar.a(), "CustomRoutesRepositoryImpl", "failed to create map for custom route", null, null, null, 28);
            return l2;
        }
        tfj.b(ofyVar.a(), "CustomRoutesRepositoryImpl", "map created for custom route, mapLocalId = " + l2, null, 12);
        return l2;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0367  */
    /* JADX WARN: Code duplicated, block: B:106:0x037d  */
    /* JADX WARN: Code duplicated, block: B:110:0x039f  */
    /* JADX WARN: Code duplicated, block: B:117:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:118:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:120:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:123:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:125:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:168:0x0361 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:169:0x03b0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:170:0x03a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:171:0x039c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:172:0x039a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:48:0x0209  */
    /* JADX WARN: Code duplicated, block: B:50:0x0219  */
    /* JADX WARN: Code duplicated, block: B:51:0x021c  */
    /* JADX WARN: Code duplicated, block: B:54:0x0224  */
    /* JADX WARN: Code duplicated, block: B:55:0x0227  */
    /* JADX WARN: Code duplicated, block: B:59:0x0255  */
    /* JADX WARN: Code duplicated, block: B:61:0x0267  */
    /* JADX WARN: Code duplicated, block: B:65:0x0275  */
    /* JADX WARN: Code duplicated, block: B:68:0x027f  */
    /* JADX WARN: Code duplicated, block: B:72:0x028d  */
    /* JADX WARN: Code duplicated, block: B:76:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:79:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:82:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:85:0x0315  */
    /* JADX WARN: Code duplicated, block: B:88:0x032b  */
    /* JADX WARN: Code duplicated, block: B:90:0x0331  */
    /* JADX WARN: Code duplicated, block: B:91:0x0334  */
    /* JADX WARN: Code duplicated, block: B:93:0x0337  */
    /* JADX WARN: Code duplicated, block: B:97:0x034c  */
    /* JADX WARN: Code duplicated, block: B:99:0x035e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:129:0x0443 -> B:130:0x044b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object m(long r49, defpackage.z67 r51, defpackage.yk6 r52) {
        /*
            Method dump skipped, instruction units count: 1335
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jv7.m(long, z67, yk6):java.lang.Object");
    }
}
