package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class dcz extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ long j;
    public final /* synthetic */ boolean k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dcz(byte b, long j, Object obj, Continuation continuation, boolean z) {
        super(2, continuation);
        this.h = b;
        this.l = obj;
        this.j = j;
        this.k = z;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.l;
        switch (b) {
            case 0:
                boolean z = this.k;
                return new dcz((byte) 0, this.j, (pcz) obj2, continuation, z);
            case 1:
                boolean z2 = this.k;
                return new dcz((byte) 1, this.j, (n500) obj2, continuation, z2);
            default:
                boolean z3 = this.k;
                return new dcz((byte) 2, this.j, (b020) obj2, continuation, z3);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((dcz) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object objK0;
        kci lineTimedGeoStats;
        byte b = this.h;
        boolean z = this.k;
        Object obj2 = this.l;
        switch (b) {
            case 0:
                pcz pczVar = (pcz) obj2;
                io6 io6Var = pczVar.y;
                tfj tfjVar = pczVar.t;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                Continuation continuation = null;
                long j = this.j;
                if (!z2) {
                    hzg.W(obj);
                    this.i = true;
                    objK0 = ln1.K0(io6Var, new b85((Object) pczVar, j, continuation, (byte) 7), this);
                    if (objK0 == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objK0 = obj;
                }
                boolean zBooleanValue = ((Boolean) objK0).booleanValue();
                m4w m4wVar = pczVar.k0;
                tfj.b(tfjVar, "TrackRecorder", d6e.p("initializeWithExistingMap: ", zBooleanValue), null, 12);
                if (zBooleanValue) {
                    pczVar.D(eez.PAUSED);
                    abz abzVar = pczVar.R;
                    pczVar.L = ((abzVar == null || (lineTimedGeoStats = abzVar.getLineTimedGeoStats()) == null) ? 0L : lineTimedGeoStats.getTimeTotal()) * 1000;
                    pczVar.M = 0L;
                    tfj.b(tfjVar, "TrackRecorder", "initializeWithExistingMap: trackRecorderStatus PAUSED but not saved to prefs", null, 12);
                    if (z) {
                        ln1.f0(pczVar.k, io6Var, null, new hcz(pczVar, j, null), 2);
                    } else {
                        m4wVar.a(null);
                    }
                } else {
                    m4wVar.a(null);
                    tfj.h(pczVar.t, "TrackRecorder", "initializeWithExistingMap: load map failed", null, null, null, 28);
                    pczVar.D(eez.OFF);
                    tfj.b(tfjVar, "TrackRecorder", "initializeWithExistingMap: trackRecorderStatus OFF but not saved to prefs", null, 12);
                }
                pczVar.d();
                ge5 ge5Var = pczVar.s0;
                Unit unit = Unit.a;
                ge5Var.S(unit);
                return unit;
            case 1:
                n500 n500Var = (n500) obj2;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    g830 g830Var = n500Var.q;
                    tee teeVar = tee.b;
                    m400 m400Var = new m400(n500Var, this.j, this.k, null);
                    hp2 hp2Var = new hp2(z, n500Var, (Continuation) null);
                    f400 f400Var = new f400(n500Var, this.j, this.k, null);
                    this.i = true;
                    g830Var.getClass();
                    if (g830.g(g830Var, teeVar, m400Var, hp2Var, f400Var, this) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    this.i = true;
                    if (((b020) obj2).k.x(this.j, !z, this) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (!z4) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }
}
