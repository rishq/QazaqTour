package defpackage;

import ch.qos.logback.classic.Level;
import java.util.concurrent.TimeUnit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class uhg {
    public final p56 a;
    public final hm2 b;
    public final qhg c;
    public final q0b d;
    public final io6 e;
    public final to6 f;
    public final zk60 g;
    public final hpr h = new hpr();
    public final hpr i = new hpr();

    public uhg(p56 p56Var, hm2 hm2Var, qhg qhgVar, q0b q0bVar, io6 io6Var, to6 to6Var, zk60 zk60Var) {
        this.a = p56Var;
        this.b = hm2Var;
        this.c = qhgVar;
        this.d = q0bVar;
        this.e = io6Var;
        this.f = to6Var;
        this.g = zk60Var;
    }

    public final void a(long j, hr10 hr10Var, shg shgVar, thg thgVar) {
        this.i.g(Long.valueOf(j));
        qvu qvuVar = awu.b;
        cn1.d0(TimeUnit.SECONDS, "unit is null");
        cn1.d0(qvuVar, "scheduler is null");
        pin pinVar = new pin(qvuVar, (byte) 3);
        ddw<uz5> ddwVarPatchConnectionUpdate = this.a.patchConnectionUpdate(hr10Var.c);
        mqe mqeVar = new mqe(new ojd(this, (byte) 21), (byte) 18);
        ddwVarPatchConnectionUpdate.getClass();
        cn1.h0(ddw.n(pinVar, new bfw(ddwVarPatchConnectionUpdate, mqeVar, (byte) 0), new ir5()).l(tvu.a), new ojd(thgVar, (byte) 22), new uxd((Object) this, (Object) shgVar, (byte) 16));
    }

    public final qgn b() {
        ddw<rv5> connectionRequests = this.a.getConnectionRequests(this.b.k.p());
        byte b = 20;
        byte b2 = 19;
        mqe mqeVar = new mqe(new hyf(b), b2);
        connectionRequests.getClass();
        byte b3 = 1;
        bfw bfwVar = new bfw(connectionRequests, mqeVar, b3);
        byte b4 = 21;
        return mwr.M(new bfw(new bfw(bfwVar, new mqe(new hyf(b4), b), b3), new mqe(new hyf((byte) 22), b4), b3).l(this.d).m(), new qin(this.h, new mqe(new hyf((byte) 18), (byte) 15), (byte) 0).v(new qin(this.i, new mqe(new hyf(b2), (byte) 16), (byte) 0)));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(long j, yk6 yk6Var) {
        rhg rhgVar;
        if (yk6Var instanceof rhg) {
            rhgVar = (rhg) yk6Var;
            int i = rhgVar.j;
            if ((i & Level.ALL_INT) != 0) {
                rhgVar.j = i - Level.ALL_INT;
            } else {
                rhgVar = new rhg(this, yk6Var);
            }
        } else {
            rhgVar = new rhg(this, yk6Var);
        }
        Object objG = rhgVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = rhgVar.j;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(objG);
            rhgVar.j = 1;
            objG = ((cdo) this.g.c).g(j, rhgVar);
            if (objG == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objG);
        }
        i56 i56Var = (i56) objG;
        if (i56Var != null) {
            boolean z = i56Var instanceof g56;
            io6 io6Var = this.e;
            if (z) {
                return p45.G(new gv6(new myi(((g56) i56Var).a), (byte) 2), io6Var);
            }
            if (i56Var instanceof h56) {
                h56 h56Var = (h56) i56Var;
                ln1.f0(this.f, null, null, new tzf(this, h56Var, continuation, (byte) 4), 3);
                return p45.G(new gv6(new kyi(h56Var.b), (byte) 2), io6Var);
            }
        }
        k530.a();
        return null;
    }
}
