package defpackage;

import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.util.network.ExecuteNetworkCall$ResponseBodyNotPresentException;
import com.qazaqtour.qazaqtour.util.network.NetworkDisconnectedException;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qt4 {
    public final yza a;
    public final ow4 b;
    public final ofy c;

    public qt4(ow4 ow4Var, yza yzaVar, ofy ofyVar) {
        yzaVar.getClass();
        ow4Var.getClass();
        ofyVar.getClass();
        this.a = yzaVar;
        this.b = ow4Var;
        this.c = ofyVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, yk6 yk6Var) {
        pt4 pt4Var;
        Object objA;
        if (yk6Var instanceof pt4) {
            pt4Var = (pt4) yk6Var;
            int i = pt4Var.k;
            if ((i & Level.ALL_INT) != 0) {
                pt4Var.k = i - Level.ALL_INT;
            } else {
                pt4Var = new pt4(this, yk6Var);
            }
        } else {
            pt4Var = new pt4(this, yk6Var);
        }
        Object obj = pt4Var.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = pt4Var.k;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(obj);
            g60 g60Var = new g60(this, str, continuation, (byte) 6);
            tr1 tr1Var = new tr1(2, continuation, (byte) 7);
            pt4Var.h = this;
            pt4Var.k = 1;
            objA = this.a.a(g60Var, tr1Var, pt4Var);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = pt4Var.h;
            hzg.W(obj);
            objA = ((gct) obj).b;
        }
        return this.c(objA);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(long j, yk6 yk6Var) {
        ot4 ot4Var;
        Object objA;
        qt4 qt4Var;
        if (yk6Var instanceof ot4) {
            ot4Var = (ot4) yk6Var;
            int i = ot4Var.k;
            if ((i & Level.ALL_INT) != 0) {
                ot4Var.k = i - Level.ALL_INT;
            } else {
                ot4Var = new ot4(this, yk6Var);
            }
        } else {
            ot4Var = new ot4(this, yk6Var);
        }
        Object obj = ot4Var.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ot4Var.k;
        if (i2 == 0) {
            hzg.W(obj);
            Continuation continuation = null;
            ii1 ii1Var = new ii1(this, j, continuation, (byte) 3);
            tr1 tr1Var = new tr1(2, continuation, (byte) 6);
            ot4Var.h = this;
            ot4Var.k = 1;
            objA = this.a.a(ii1Var, tr1Var, ot4Var);
            if (objA == vo6Var) {
                return vo6Var;
            }
            qt4Var = this;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            qt4Var = ot4Var.h;
            hzg.W(obj);
            objA = ((gct) obj).b;
        }
        return qt4Var.c(objA);
    }

    public final nt4 c(Object obj) {
        Throwable thB = gct.b(obj);
        if (thB == null) {
            return new kt4((it4) obj);
        }
        if (thB instanceof ExecuteNetworkCall$ResponseBodyNotPresentException) {
            return mt4.a;
        }
        if (!(thB instanceof NetworkDisconnectedException)) {
            tfj.h(this.c.a(), "CollabListAlertsRepositoryImpl", "Problem loading alert for collaborative list", thB, null, null, 24);
        }
        return lt4.a;
    }
}
