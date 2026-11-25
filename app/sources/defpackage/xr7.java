package defpackage;

import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.util.network.ExecuteNetworkCall$ResponseFailureException;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xr7 {
    public final fn3 a;
    public final yza b;
    public final ofy c;
    public final s0o d;
    public final aov e;

    public xr7(fn3 fn3Var, yza yzaVar, ofy ofyVar, s0o s0oVar, sx5 sx5Var, aov aovVar) {
        this.a = fn3Var;
        this.b = yzaVar;
        this.c = ofyVar;
        this.d = s0oVar;
        this.e = aovVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(h40 h40Var, yk6 yk6Var) {
        wr7 wr7Var;
        Object objA;
        if (yk6Var instanceof wr7) {
            wr7Var = (wr7) yk6Var;
            int i = wr7Var.j;
            if ((i & Level.ALL_INT) != 0) {
                wr7Var.j = i - Level.ALL_INT;
            } else {
                wr7Var = new wr7(this, yk6Var);
            }
        } else {
            wr7Var = new wr7(this, yk6Var);
        }
        Object obj = wr7Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = wr7Var.j;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(obj);
            if (!this.d.isConnected()) {
                return xne.a;
            }
            g60 g60Var = new g60(this, h40Var, continuation, (byte) 12);
            qx5 qx5Var = new qx5((Object) this, continuation, (byte) 24);
            wr7Var.j = 1;
            objA = this.b.a(g60Var, qx5Var, wr7Var);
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
            return (aoe) objA;
        }
        if ((thB instanceof ExecuteNetworkCall$ResponseFailureException) && ((ExecuteNetworkCall$ResponseFailureException) thB).b == 404) {
            return vne.a;
        }
        tfj.k(this.c.a(), "CustomRoutePhotoCarouselRepositoryImpl", "Error fetching custom route details photos carousel!", thB, null, null, 24);
        return wne.a;
    }
}
