package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.util.network.NetworkDisconnectedException;
import io.netty.handler.codec.http.HttpConstants;
import java.util.List;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class i4s {
    public static final List d = a.c("trail");
    public final tia a;
    public final yza b;
    public final tfj c;

    public i4s(tia tiaVar, yza yzaVar, tfj tfjVar) {
        tiaVar.getClass();
        yzaVar.getClass();
        tfjVar.getClass();
        this.a = tiaVar;
        this.b = yzaVar;
        this.c = tfjVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(Integer num, yk6 yk6Var) {
        h4s h4sVar;
        Object objA;
        if (yk6Var instanceof h4s) {
            h4sVar = (h4s) yk6Var;
            int i = h4sVar.j;
            if ((i & Level.ALL_INT) != 0) {
                h4sVar.j = i - Level.ALL_INT;
            } else {
                h4sVar = new h4s(this, yk6Var);
            }
        } else {
            h4sVar = new h4s(this, yk6Var);
        }
        Object obj = h4sVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = h4sVar.j;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(obj);
            f4k f4kVar = new f4k(this, num, continuation, HttpConstants.CR);
            cbq cbqVar = new cbq((Object) this, continuation, (byte) 11);
            h4sVar.j = 1;
            objA = this.b.a(f4kVar, cbqVar, h4sVar);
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
            return new f4s((p4s) objA);
        }
        boolean z = thB instanceof NetworkDisconnectedException;
        if (!z) {
            tfj.h(this.c, "RecentTrailsRepository", "Problem getting recent trails", thB, null, null, 24);
        }
        return z ? e4s.a : new d4s(thB);
    }
}
