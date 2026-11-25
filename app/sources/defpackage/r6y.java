package defpackage;

import ch.qos.logback.classic.Level;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class r6y {
    public final yza a;
    public final qpv b;
    public final ofy c;

    public r6y(yza yzaVar, qpv qpvVar, ofy ofyVar) {
        yzaVar.getClass();
        qpvVar.getClass();
        ofyVar.getClass();
        this.a = yzaVar;
        this.b = qpvVar;
        this.c = ofyVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, String str2, yk6 yk6Var) {
        q6y q6yVar;
        r6y r6yVar;
        Object objA;
        String str3;
        if (yk6Var instanceof q6y) {
            q6yVar = (q6y) yk6Var;
            int i = q6yVar.k;
            if ((i & Level.ALL_INT) != 0) {
                q6yVar.k = i - Level.ALL_INT;
            } else {
                q6yVar = new q6y(this, yk6Var);
            }
        } else {
            q6yVar = new q6y(this, yk6Var);
        }
        Object obj = q6yVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = q6yVar.k;
        if (i2 == 0) {
            hzg.W(obj);
            Continuation continuation = null;
            r6yVar = this;
            x11 x11Var = new x11(r6yVar, str, str2, continuation, HttpConstants.CR);
            x91 x91Var = new x91(2, continuation, (byte) 7);
            q6yVar.h = str;
            q6yVar.k = 1;
            objA = r6yVar.a.a(x11Var, x91Var, q6yVar);
            if (objA == vo6Var) {
                return vo6Var;
            }
            str3 = str;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str3 = q6yVar.h;
            hzg.W(obj);
            objA = ((gct) obj).b;
            r6yVar = this;
        }
        Throwable thB = gct.b(objA);
        if (thB != null) {
            tfj.k(r6yVar.c.a(), "TagalongAcceptTagForMapImpl", rr4.l("Error accepting tagalong tag for map slug ", str3), thB, null, null, 24);
        }
        return objA;
    }
}
