package defpackage;

import ch.qos.logback.classic.Level;
import io.netty.handler.codec.http.HttpConstants;
import java.util.List;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vu7 implements dce {
    public final bov a;
    public final yza b;
    public final ofy c;

    public vu7(bov bovVar, yza yzaVar, ofy ofyVar, pw5 pw5Var) {
        bovVar.getClass();
        yzaVar.getClass();
        ofyVar.getClass();
        this.a = bovVar;
        this.b = yzaVar;
        this.c = ofyVar;
    }

    @Override // defpackage.dce
    public final Object b(long j, Continuation continuation) {
        return new lyi(new UnsupportedOperationException("Get trail tour not available for route photos repository!"));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.dce
    public final Object c(List list, Continuation continuation) {
        uu7 uu7Var;
        Object objA;
        if (continuation instanceof uu7) {
            uu7Var = (uu7) continuation;
            int i = uu7Var.j;
            if ((i & Level.ALL_INT) != 0) {
                uu7Var.j = i - Level.ALL_INT;
            } else {
                uu7Var = new uu7(this, (yk6) continuation);
            }
        } else {
            uu7Var = new uu7(this, (yk6) continuation);
        }
        Object obj = uu7Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = uu7Var.j;
        Continuation continuation2 = null;
        if (i2 == 0) {
            hzg.W(obj);
            g60 g60Var = new g60(this, list, continuation2, HttpConstants.CR);
            qx5 qx5Var = new qx5((Object) this, continuation2, (byte) 25);
            uu7Var.j = 1;
            objA = this.b.a(g60Var, qx5Var, uu7Var);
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
            return new oyi((le00) objA);
        }
        tfj.k(this.c.a(), "CustomRoutesPhotoTourRepositoryImpl", "Error fetching route photo tour info", thB, null, null, 24);
        return new lyi(thB);
    }
}
