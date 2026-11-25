package defpackage;

import ch.qos.logback.classic.Level;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class may {
    public static final pau f = pau.Hike;
    public static final cuq g = new cuq(new double[0][], new guq(a.c(fg9.ELEVATION), a.c(Double.valueOf(100000.0d))));
    public final wu7 a;
    public final zfk b;
    public final pyx c;
    public final ofy d;
    public final caz e;

    public may(wu7 wu7Var, zfk zfkVar, pyx pyxVar, ofy ofyVar) {
        wu7Var.getClass();
        pyxVar.getClass();
        ofyVar.getClass();
        this.a = wu7Var;
        this.b = zfkVar;
        this.c = pyxVar;
        this.d = ofyVar;
        daz dazVar = eaz.V0;
        Set setA0 = w52.a0(new nfy[]{s2l.u, w2l.t, gjk.s});
        dazVar.getClass();
        setA0.getClass();
        this.e = new caz("TakeMeThereRoutingRepository", setA0);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(long j, yk6 yk6Var) {
        hay hayVar;
        if (yk6Var instanceof hay) {
            hayVar = (hay) yk6Var;
            int i = hayVar.j;
            if ((i & Level.ALL_INT) != 0) {
                hayVar.j = i - Level.ALL_INT;
            } else {
                hayVar = new hay(this, yk6Var);
            }
        } else {
            hayVar = new hay(this, yk6Var);
        }
        Object obj = hayVar.h;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = hayVar.j;
        if (i2 == 0) {
            hzg.W(obj);
            hayVar.j = 1;
            zfk zfkVar = this.b;
            Object objK0 = ln1.K0(zfkVar.b, new pa1(zfkVar, j, null, (byte) 20), hayVar);
            if (objK0 != obj2) {
                objK0 = Unit.a;
            }
            if (objK0 == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        this.c.b(p2y.CustomRouteDeleted, a.c(i1y.MAP));
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object b(vie vieVar, vie vieVar2, yk6 yk6Var) {
        iay iayVar;
        laz lazVar;
        if (yk6Var instanceof iay) {
            iayVar = (iay) yk6Var;
            int i = iayVar.k;
            if ((i & Level.ALL_INT) != 0) {
                iayVar.k = i - Level.ALL_INT;
            } else {
                iayVar = new iay(this, yk6Var);
            }
        } else {
            iayVar = new iay(this, yk6Var);
        }
        Object obj = iayVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = iayVar.k;
        caz cazVar = this.e;
        ofy ofyVar = this.d;
        if (i2 == 0) {
            hzg.W(obj);
            laz lazVarF = ofyVar.f(cazVar);
            List listJ = iz4.j(vieVar, vieVar2);
            iayVar.h = lazVarF;
            iayVar.k = 1;
            Object objJ = ((jv7) this.a).j(listJ, f, null, iayVar);
            if (objJ == vo6Var) {
                return vo6Var;
            }
            obj = objJ;
            lazVar = lazVarF;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            lazVar = iayVar.h;
            hzg.W(obj);
        }
        uue uueVar = (uue) obj;
        if (uueVar != null) {
            boolean z = uueVar instanceof tue;
            Object eayVar = day.a;
            if (z) {
                m9y m9yVar = ((n9y) ((tue) uueVar).a).b;
                if (m9yVar != null) {
                    eayVar = new eay(m9yVar.e, m9yVar.a);
                } else {
                    tfj.k(lazVar.d, "TakeMeThereRoutingRepository", "Take me there route missing metadata", null, null, null, 28);
                }
            } else if (uueVar instanceof sue) {
                sue sueVar = (sue) uueVar;
                oue oueVar = sueVar.a;
                if (oueVar != null) {
                    if (!(oueVar instanceof nue) && !(oueVar instanceof lue)) {
                        if (oueVar instanceof mue) {
                            tfj.k(lazVar.d, "TakeMeThereRoutingRepository", "Error fetching take me there route stats", sueVar.b, null, null, 24);
                        }
                    }
                }
                k530.a();
                return null;
            }
            ofyVar.c(cazVar);
            return eayVar;
        }
        k530.a();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00b6 A[PHI: r4
  0x00b6: PHI (r4v2 java.lang.Object) = (r4v1 java.lang.Object), (r4v1 java.lang.Object), (r4v6 java.lang.Object) binds: [B:43:0x00e4, B:48:0x00f7, B:35:0x00b2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00fc, code lost:
    
        if ((r1 instanceof defpackage.lue) != false) goto L52;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(defpackage.v30 r17, defpackage.vie r18, defpackage.vie r19, defpackage.yk6 r20) {
        /*
            Method dump skipped, instruction units count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.may.c(v30, vie, vie, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(long j, yk6 yk6Var) {
        kay kayVar;
        if (yk6Var instanceof kay) {
            kayVar = (kay) yk6Var;
            int i = kayVar.j;
            if ((i & Level.ALL_INT) != 0) {
                kayVar.j = i - Level.ALL_INT;
            } else {
                kayVar = new kay(this, yk6Var);
            }
        } else {
            kayVar = new kay(this, yk6Var);
        }
        Object objK0 = kayVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = kayVar.j;
        boolean z = true;
        if (i2 == 0) {
            hzg.W(objK0);
            kayVar.j = 1;
            zfk zfkVar = this.b;
            objK0 = ln1.K0(zfkVar.b, new ji1((Object) zfkVar, j, (Continuation) null, (byte) 14), kayVar);
            if (objK0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objK0);
        }
        akk akkVar = (akk) objK0;
        if (akkVar instanceof zjk) {
            b40 b40Var = ((zjk) akkVar).a;
            if (b40Var.getNavigatorDoNotDelete() || b40Var.getDoNotDelete() || b40Var.getMarkedForDeletion()) {
                z = false;
            }
        } else if (!Intrinsics.f(akkVar, yjk.a)) {
            k530.a();
            return null;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public final Object e(ArrayList arrayList, String str, cuq cuqVar, double d, double d2, double d3, yk6 yk6Var) {
        lay layVar;
        if (yk6Var instanceof lay) {
            layVar = (lay) yk6Var;
            int i = layVar.j;
            if ((i & Level.ALL_INT) != 0) {
                layVar.j = i - Level.ALL_INT;
            } else {
                layVar = new lay(this, yk6Var);
            }
        } else {
            layVar = new lay(this, yk6Var);
        }
        Object objL = layVar.h;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = layVar.j;
        if (i2 == 0) {
            hzg.W(objL);
            ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
            int i3 = 0;
            for (Object obj2 : arrayList) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    iz4.p();
                    throw null;
                }
                arrayList2.add(new cci((cuq) obj2, false, cuqVar != null ? sm30.D(cuqVar, arrayList, i3) : null));
                i3 = i4;
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                oz4.w(arrayList3, a3j.K(((cuq) it.next()).a));
            }
            z67 z67Var = new z67(str, (String) null, arrayList2, new y67(uz.Hiking, ""), arrayList3, y9a.b, a.c(new r0u(-1L, str, null, arrayList2, vbv.b(wbv.Companion, 0), false, false, 484)), 128);
            n3l n3lVar = new n3l(d);
            n3l n3lVar2 = new n3l(d2);
            n3l n3lVar3 = new n3l(d3);
            layVar.j = 1;
            objL = ((jv7) this.a).l(z67Var, n3lVar, n3lVar2, n3lVar3);
            if (objL == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objL);
        }
        Long l = (Long) objL;
        f40 f40Var = l != null ? new f40(l.longValue()) : null;
        this.c.b(p2y.CustomRouteSaved, a.c(i1y.MAP));
        return f40Var;
    }
}
