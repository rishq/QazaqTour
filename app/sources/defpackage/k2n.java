package defpackage;

import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.util.network.ExecuteNetworkCall$ResponseFailureException;
import com.qazaqtour.qazaqtour.util.network.NetworkDisconnectedException;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class k2n {
    public final jha a;
    public final yza b;
    public final ir5 c;
    public final ofy d;

    public k2n(jha jhaVar, yza yzaVar, ir5 ir5Var, ofy ofyVar) {
        this.a = jhaVar;
        this.b = yzaVar;
        this.c = ir5Var;
        this.d = ofyVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(Function1 function1, Function2 function2, Continuation continuation) throws Exception {
        h2n h2nVar;
        Object objA;
        c2n b2nVar;
        if (continuation instanceof h2n) {
            h2nVar = (h2n) continuation;
            int i = h2nVar.j;
            if ((i & Level.ALL_INT) != 0) {
                h2nVar.j = i - Level.ALL_INT;
            } else {
                h2nVar = new h2n(this, continuation);
            }
        } else {
            h2nVar = new h2n(this, continuation);
        }
        Object obj = h2nVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = h2nVar.j;
        if (i2 == 0) {
            hzg.W(obj);
            h2nVar.j = 1;
            objA = this.b.a(function1, function2, h2nVar);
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
            return new w1n(objA);
        }
        if (thB instanceof CancellationException) {
            throw thB;
        }
        t2n t2nVar = t2n.b;
        ofy ofyVar = this.d;
        ofyVar.f(t2nVar);
        try {
            tfj.k(new laz(ofyVar, t2nVar).d, "NigelRouteAssistantClient", "Nigel network call failed", thB, null, null, 24);
            ofyVar.c(t2nVar);
            if (thB instanceof ExecuteNetworkCall$ResponseFailureException) {
                b2nVar = new y1n(((ExecuteNetworkCall$ResponseFailureException) thB).b);
            } else if (thB instanceof NetworkDisconnectedException) {
                b2nVar = new b2n("Network unavailable");
            } else {
                String message = thB.getMessage();
                if (message == null) {
                    message = thB.getClass().getSimpleName();
                }
                b2nVar = new b2n(message);
            }
            return new v1n(b2nVar);
        } catch (Exception e) {
            ofyVar.e(t2nVar);
            throw e;
        }
    }
}
