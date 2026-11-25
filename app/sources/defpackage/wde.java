package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.util.network.ExecuteNetworkCall$ResponseFailureException;
import com.google.gson.Gson;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class wde {
    public final io6 a;
    public final yza b;
    public final s9 c;
    public final un8 d;
    public final ofy e;
    public final yov f;
    public final zov g;
    public final w4u h;
    public final Gson i;

    public wde(io6 io6Var, yza yzaVar, s9 s9Var, un8 un8Var, ofy ofyVar, yov yovVar, zov zovVar, w4u w4uVar, Gson gson) {
        io6Var.getClass();
        yzaVar.getClass();
        s9Var.getClass();
        ofyVar.getClass();
        yovVar.getClass();
        zovVar.getClass();
        w4uVar.getClass();
        gson.getClass();
        this.a = io6Var;
        this.b = yzaVar;
        this.c = s9Var;
        this.d = un8Var;
        this.e = ofyVar;
        this.f = yovVar;
        this.g = zovVar;
        this.h = w4uVar;
        this.i = gson;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(yk6 yk6Var) {
        mde mdeVar;
        Object objA;
        if (yk6Var instanceof mde) {
            mdeVar = (mde) yk6Var;
            int i = mdeVar.j;
            if ((i & Level.ALL_INT) != 0) {
                mdeVar.j = i - Level.ALL_INT;
            } else {
                mdeVar = new mde(this, yk6Var);
            }
        } else {
            mdeVar = new mde(this, yk6Var);
        }
        Object obj = mdeVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = mdeVar.j;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(obj);
            byte b = 0;
            nde ndeVar = new nde(this, continuation, b);
            ode odeVar = new ode(this, continuation, b);
            mdeVar.j = 1;
            objA = this.b.a(ndeVar, odeVar, mdeVar);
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
            return (uj4) objA;
        }
        tfj.i(this.e.a(), "GarminDataRepositoryImpl", "Garmin GET /garmin/users error " + thB, null, 12);
        return ((thB instanceof ExecuteNetworkCall$ResponseFailureException) && ((ExecuteNetworkCall$ResponseFailureException) thB).b == 403) ? vj4.a : new fct(thB);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(yk6 yk6Var) {
        pde pdeVar;
        if (yk6Var instanceof pde) {
            pdeVar = (pde) yk6Var;
            int i = pdeVar.j;
            if ((i & Level.ALL_INT) != 0) {
                pdeVar.j = i - Level.ALL_INT;
            } else {
                pdeVar = new pde(this, yk6Var);
            }
        } else {
            pdeVar = new pde(this, yk6Var);
        }
        Object objK0 = pdeVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = pdeVar.j;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(objK0);
            jn5 jn5Var = new jn5((Object) this, continuation, (byte) 27);
            pdeVar.j = 1;
            objK0 = ln1.K0(this.a, jn5Var, pdeVar);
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
        return ((gct) objK0).b;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(Function1 function1, yk6 yk6Var) {
        qde qdeVar;
        if (yk6Var instanceof qde) {
            qdeVar = (qde) yk6Var;
            int i = qdeVar.j;
            if ((i & Level.ALL_INT) != 0) {
                qdeVar.j = i - Level.ALL_INT;
            } else {
                qdeVar = new qde(this, yk6Var);
            }
        } else {
            qdeVar = new qde(this, yk6Var);
        }
        Object obj = qdeVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = qdeVar.j;
        byte b = 1;
        Continuation continuation = null;
        if (i2 != 0) {
            if (i2 == 1) {
                hzg.W(obj);
                return ((gct) obj).b;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        g60 g60Var = new g60(this, function1, continuation, (byte) 22);
        ode odeVar = new ode(this, continuation, b);
        qdeVar.j = 1;
        Object objA = this.b.a(g60Var, odeVar, qdeVar);
        return objA == vo6Var ? vo6Var : objA;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x006f, code lost:
    
        if (r16.h.b(r0, r2, r6) == r7) goto L24;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(long r17, defpackage.yk6 r19) {
        /*
            r16 = this;
            r1 = r16
            r0 = r19
            boolean r2 = r0 instanceof defpackage.rde
            if (r2 == 0) goto L18
            r2 = r0
            rde r2 = (defpackage.rde) r2
            int r3 = r2.k
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L18
            int r3 = r3 - r4
            r2.k = r3
        L16:
            r6 = r2
            goto L1e
        L18:
            rde r2 = new rde
            r2.<init>(r1, r0)
            goto L16
        L1e:
            java.lang.Object r0 = r6.i
            vo6 r7 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r6.k
            r8 = 2
            r9 = 1
            r4 = 0
            if (r2 == 0) goto L42
            if (r2 == r9) goto L38
            if (r2 != r8) goto L31
            defpackage.hzg.W(r0)
            goto L72
        L31:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r0)
            r0 = 0
            return r0
        L38:
            long r2 = r6.h
            defpackage.hzg.W(r0)
            gct r0 = (defpackage.gct) r0
            java.lang.Object r0 = r0.b
            goto L5b
        L42:
            defpackage.hzg.W(r0)
            ii1 r0 = new ii1
            r5 = 9
            r2 = r17
            r0.<init>(r1, r2, r4, r5)
            r6.h = r2
            r6.k = r9
            yza r5 = r1.b
            java.lang.Object r0 = r5.b(r0, r6)
            if (r0 != r7) goto L5b
            goto L71
        L5b:
            java.lang.Throwable r12 = defpackage.gct.b(r0)
            if (r12 != 0) goto L75
            fea r0 = (defpackage.fea) r0
            iy5 r0 = defpackage.iy5.Garmin
            r6.h = r2
            r6.k = r8
            w4u r1 = r1.h
            java.lang.Object r0 = r1.b(r0, r2, r6)
            if (r0 != r7) goto L72
        L71:
            return r7
        L72:
            gde r0 = defpackage.gde.a
            return r0
        L75:
            boolean r0 = r12 instanceof com.alltrails.alltrails.util.network.ExecuteNetworkCall$ResponseFailureException
            if (r0 == 0) goto L7d
            r5 = r12
            com.alltrails.alltrails.util.network.ExecuteNetworkCall$ResponseFailureException r5 = (com.alltrails.alltrails.util.network.ExecuteNetworkCall$ResponseFailureException) r5
            goto L7e
        L7d:
            r5 = r4
        L7e:
            if (r5 == 0) goto L82
            java.lang.String r4 = r5.d
        L82:
            ofy r1 = r1.e
            tfj r9 = r1.a()
            java.lang.String r1 = "Garmin POST /garmin/courses failed for mapId="
            java.lang.String r5 = ", errorBody="
            java.lang.String r11 = defpackage.cy3.i(r2, r1, r5, r4)
            r14 = 0
            r15 = 24
            java.lang.String r10 = "GarminDataRepositoryImpl"
            r13 = 0
            defpackage.tfj.k(r9, r10, r11, r12, r13, r14, r15)
            if (r0 == 0) goto La6
            com.alltrails.alltrails.util.network.ExecuteNetworkCall$ResponseFailureException r12 = (com.alltrails.alltrails.util.network.ExecuteNetworkCall$ResponseFailureException) r12
            int r0 = r12.b
            r1 = 400(0x190, float:5.6E-43)
            if (r0 != r1) goto La6
            hde r0 = defpackage.hde.a
            return r0
        La6:
            fde r0 = defpackage.fde.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wde.d(long, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(String str, String str2, yk6 yk6Var) {
        sde sdeVar;
        if (yk6Var instanceof sde) {
            sdeVar = (sde) yk6Var;
            int i = sdeVar.j;
            if ((i & Level.ALL_INT) != 0) {
                sdeVar.j = i - Level.ALL_INT;
            } else {
                sdeVar = new sde(this, yk6Var);
            }
        } else {
            sdeVar = new sde(this, yk6Var);
        }
        Object objK0 = sdeVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = sdeVar.j;
        if (i2 == 0) {
            hzg.W(objK0);
            ude udeVar = new ude(this, str, str2, null, (byte) 0);
            sdeVar.j = 1;
            objK0 = ln1.K0(this.a, udeVar, sdeVar);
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
        return ((gct) objK0).b;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(String str, yk6 yk6Var) {
        vde vdeVar;
        if (yk6Var instanceof vde) {
            vdeVar = (vde) yk6Var;
            int i = vdeVar.j;
            if ((i & Level.ALL_INT) != 0) {
                vdeVar.j = i - Level.ALL_INT;
            } else {
                vdeVar = new vde(this, yk6Var);
            }
        } else {
            vdeVar = new vde(this, yk6Var);
        }
        Object objK0 = vdeVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = vdeVar.j;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(objK0);
            lfc lfcVar = new lfc((Object) this, (Object) str, continuation, (byte) 23);
            vdeVar.j = 1;
            objK0 = ln1.K0(this.a, lfcVar, vdeVar);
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
        return ((gct) objK0).b;
    }
}
