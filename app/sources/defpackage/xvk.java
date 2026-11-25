package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xvk {
    public final ipv a;
    public final yza b;
    public final anc c;
    public final ofy d;

    public xvk(ipv ipvVar, yza yzaVar, anc ancVar, ofy ofyVar) {
        ipvVar.getClass();
        yzaVar.getClass();
        ofyVar.getClass();
        this.a = ipvVar;
        this.b = yzaVar;
        this.c = ancVar;
        this.d = ofyVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(yk6 yk6Var) {
        wvk wvkVar;
        aaz aazVar;
        ofy ofyVar;
        els elsVar;
        laz lazVar;
        Object obj;
        els elsVar2;
        if (yk6Var instanceof wvk) {
            wvkVar = (wvk) yk6Var;
            int i = wvkVar.o;
            if ((i & Level.ALL_INT) != 0) {
                wvkVar.o = i - Level.ALL_INT;
            } else {
                wvkVar = new wvk(this, yk6Var);
            }
        } else {
            wvkVar = new wvk(this, yk6Var);
        }
        Object obj2 = wvkVar.m;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = wvkVar.o;
        Continuation continuation = null;
        if (i2 == 0) {
            els elsVarC = d6e.c(obj2);
            daz dazVar = eaz.V0;
            bek bekVar = new bek((byte) 18);
            dazVar.getClass();
            aazVar = new aaz("MembershipPageFetch", null, bekVar);
            ofy ofyVar2 = this.d;
            ofyVar2.f(aazVar);
            try {
                laz lazVar2 = new laz(ofyVar2, aazVar);
                yza yzaVar = this.b;
                hp2 hp2Var = new hp2((Object) this, continuation, (byte) 9);
                snc sncVar = new snc((Object) this, (Object) lazVar2, continuation, (byte) 29);
                wvkVar.h = elsVarC;
                wvkVar.i = ofyVar2;
                wvkVar.j = aazVar;
                wvkVar.k = lazVar2;
                wvkVar.l = elsVarC;
                wvkVar.o = 1;
                Object objA = yzaVar.a(hp2Var, sncVar, wvkVar);
                if (objA == vo6Var) {
                    return vo6Var;
                }
                elsVar = elsVarC;
                ofyVar = ofyVar2;
                lazVar = lazVar2;
                obj = objA;
                elsVar2 = elsVar;
            } catch (Exception e) {
                e = e;
                ofyVar = ofyVar2;
                ofyVar.e(aazVar);
                throw e;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            elsVar2 = wvkVar.l;
            lazVar = wvkVar.k;
            aazVar = wvkVar.j;
            ofyVar = wvkVar.i;
            elsVar = wvkVar.h;
            try {
                hzg.W(obj2);
                obj = ((gct) obj2).b;
            } catch (Exception e2) {
                e = e2;
                ofyVar.e(aazVar);
                throw e;
            }
        }
        elsVar2.b = new gct(obj);
        lazVar.getClass();
        ofyVar.c(aazVar);
        Object obj3 = elsVar.b;
        if (obj3 != null) {
            return ((gct) obj3).b;
        }
        k530.l("Required value was null.");
        return null;
    }
}
