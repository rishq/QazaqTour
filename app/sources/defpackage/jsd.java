package defpackage;

import ch.qos.logback.classic.Level;
import java.util.Set;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class jsd {
    public final xov a;
    public final yza b;
    public final ijc c;
    public final ofy d;

    public jsd(xov xovVar, yza yzaVar, ijc ijcVar, ofy ofyVar) {
        xovVar.getClass();
        yzaVar.getClass();
        ofyVar.getClass();
        this.a = xovVar;
        this.b = yzaVar;
        this.c = ijcVar;
        this.d = ofyVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, yk6 yk6Var) {
        hsd hsdVar;
        Object objC;
        if (yk6Var instanceof hsd) {
            hsdVar = (hsd) yk6Var;
            int i = hsdVar.k;
            if ((i & Level.ALL_INT) != 0) {
                hsdVar.k = i - Level.ALL_INT;
            } else {
                hsdVar = new hsd(this, yk6Var);
            }
        } else {
            hsdVar = new hsd(this, yk6Var);
        }
        Object obj = hsdVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = hsdVar.k;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(obj);
            g60 g60Var = new g60(this, str, continuation, (byte) 20);
            hsdVar.h = str;
            hsdVar.k = 1;
            objC = this.b.c(g60Var, hsdVar);
            if (objC == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = hsdVar.h;
            hzg.W(obj);
            objC = ((gct) obj).b;
        }
        Throwable thB = gct.b(objC);
        if (thB != null) {
            tfj.k(this.d.a(), "ForYouRepositoryImpl", rr4.l("Failed to dismiss section ", str), thB, null, null, 24);
        }
        return objC;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(vie vieVar, yk6 yk6Var) {
        isd isdVar;
        caz cazVar;
        ofy ofyVar;
        els elsVar;
        laz lazVar;
        Object obj;
        els elsVar2;
        if (yk6Var instanceof isd) {
            isdVar = (isd) yk6Var;
            int i = isdVar.o;
            if ((i & Level.ALL_INT) != 0) {
                isdVar.o = i - Level.ALL_INT;
            } else {
                isdVar = new isd(this, yk6Var);
            }
        } else {
            isdVar = new isd(this, yk6Var);
        }
        Object obj2 = isdVar.m;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = isdVar.o;
        Continuation continuation = null;
        if (i2 == 0) {
            els elsVarC = d6e.c(obj2);
            daz dazVar = eaz.V0;
            Set setA0 = w52.a0(new nfy[]{w2l.t, s2l.u});
            dazVar.getClass();
            setA0.getClass();
            caz cazVar2 = new caz("ForYouPageFetch", setA0);
            ofy ofyVar2 = this.d;
            ofyVar2.f(cazVar2);
            try {
                laz lazVar2 = new laz(ofyVar2, cazVar2);
                yza yzaVar = this.b;
                g60 g60Var = new g60(this, vieVar, continuation, (byte) 21);
                snc sncVar = new snc((Object) this, (Object) lazVar2, continuation, (byte) 4);
                isdVar.h = elsVarC;
                isdVar.i = ofyVar2;
                isdVar.j = cazVar2;
                isdVar.k = lazVar2;
                isdVar.l = elsVarC;
                isdVar.o = 1;
                Object objA = yzaVar.a(g60Var, sncVar, isdVar);
                if (objA == vo6Var) {
                    return vo6Var;
                }
                elsVar = elsVarC;
                cazVar = cazVar2;
                ofyVar = ofyVar2;
                lazVar = lazVar2;
                obj = objA;
                elsVar2 = elsVar;
            } catch (Exception e) {
                e = e;
                cazVar = cazVar2;
                ofyVar = ofyVar2;
                ofyVar.e(cazVar);
                throw e;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            elsVar2 = isdVar.l;
            lazVar = isdVar.k;
            cazVar = isdVar.j;
            ofyVar = isdVar.i;
            elsVar = isdVar.h;
            try {
                hzg.W(obj2);
                obj = ((gct) obj2).b;
            } catch (Exception e2) {
                e = e2;
                ofyVar.e(cazVar);
                throw e;
            }
        }
        elsVar2.b = new gct(obj);
        lazVar.getClass();
        ofyVar.c(cazVar);
        Object obj3 = elsVar.b;
        if (obj3 != null) {
            return ((gct) obj3).b;
        }
        k530.l("Required value was null.");
        return null;
    }
}
