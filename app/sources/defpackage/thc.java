package defpackage;

import java.io.Serializable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class thc {
    public final k98 a;
    public final ofy b;
    public final to6 c;
    public final io6 d;

    public thc(io6 io6Var, to6 to6Var, k98 k98Var, ofy ofyVar) {
        k98Var.getClass();
        ofyVar.getClass();
        to6Var.getClass();
        io6Var.getClass();
        this.a = k98Var;
        this.b = ofyVar;
        this.c = to6Var;
        this.d = io6Var;
    }

    public final ycd a(x3b x3bVar) {
        x3bVar.getClass();
        return p45.G(ued.a(this.a.getData(), new qs((Object) this, (Object) x3bVar, (Continuation) null, (byte) 25)), this.d);
    }

    public final ycd b(ggc ggcVar) {
        ggcVar.getClass();
        return p45.G(ued.a(this.a.getData(), new qs((Object) this, (Object) ggcVar, (Continuation) null, (byte) 26)), this.d);
    }

    public final ycd c(isp ispVar) {
        ispVar.getClass();
        return p45.G(ued.a(this.a.getData(), new qs((Object) this, (Object) ispVar, (Continuation) null, (byte) 27)), this.d);
    }

    public final Object d(x3b x3bVar, lwx lwxVar) {
        Object objK0 = ln1.K0(this.d, new qhc(this, x3bVar, null, (byte) 1), lwxVar);
        return objK0 == vo6.COROUTINE_SUSPENDED ? objK0 : Unit.a;
    }

    public final Object e(x3b x3bVar, cd20 cd20Var, lwx lwxVar) {
        Object objK0 = ln1.K0(this.d, new z1c((Object) this, (Object) x3bVar, (Object) cd20Var, (Continuation) null, (byte) 2), lwxVar);
        return objK0 == vo6.COROUTINE_SUSPENDED ? objK0 : Unit.a;
    }

    public final Object f(ggc ggcVar, boolean z, lwx lwxVar) {
        Object objK0 = ln1.K0(this.d, new q93((Object) this, (Serializable) ggcVar, z, (Continuation) null, (byte) 1), lwxVar);
        return objK0 == vo6.COROUTINE_SUSPENDED ? objK0 : Unit.a;
    }

    public final Object g(isp ispVar, String str, bah bahVar, yk6 yk6Var) {
        Object objK0 = ln1.K0(this.d, new s36((Object) this, (Object) ispVar, (Object) str, (Object) bahVar, (Continuation) null, (byte) 20), yk6Var);
        return objK0 == vo6.COROUTINE_SUSPENDED ? objK0 : Unit.a;
    }
}
