package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fwe {
    public final sma a;
    public final yza b;
    public final aa c;
    public final ofy d;

    public fwe(sma smaVar, yza yzaVar, aa aaVar, ofy ofyVar) {
        smaVar.getClass();
        yzaVar.getClass();
        ofyVar.getClass();
        this.a = smaVar;
        this.b = yzaVar;
        this.c = aaVar;
        this.d = ofyVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, yk6 yk6Var) {
        ewe eweVar;
        Object objA;
        if (yk6Var instanceof ewe) {
            eweVar = (ewe) yk6Var;
            int i = eweVar.j;
            if ((i & Level.ALL_INT) != 0) {
                eweVar.j = i - Level.ALL_INT;
            } else {
                eweVar = new ewe(this, yk6Var);
            }
        } else {
            eweVar = new ewe(this, yk6Var);
        }
        Object obj = eweVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = eweVar.j;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(obj);
            if (!this.c.a()) {
                ect ectVar = gct.c;
                return new fct(new IllegalStateException("The shop link needs a signed in user"));
            }
            g60 g60Var = new g60(this, str, continuation, (byte) 25);
            nm9 nm9Var = new nm9(2, continuation, (byte) 7);
            eweVar.j = 1;
            objA = this.b.a(g60Var, nm9Var, eweVar);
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
        if (thB != null) {
            tfj.k(this.d.a(), "GetShopLoginUrlUseCase", "Failed to fetch the shop login url", thB, null, null, 24);
        }
        return objA;
    }
}
