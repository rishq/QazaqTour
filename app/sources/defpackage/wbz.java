package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class wbz extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ pcz j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wbz(pcz pczVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = pczVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        pcz pczVar = this.j;
        switch (b) {
            case 0:
                return new wbz(pczVar, continuation, (byte) 0);
            case 1:
                return new wbz(pczVar, continuation, (byte) 1);
            case 2:
                return new wbz(pczVar, continuation, (byte) 2);
            default:
                return new wbz(pczVar, continuation, (byte) 3);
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
            case 2:
                break;
        }
        return ((wbz) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        List<lbz> trackPointLocationList;
        byte b = this.h;
        byte b2 = 0;
        pcz pczVar = this.j;
        byte b3 = 1;
        Continuation continuation = null;
        switch (b) {
            case 0:
                Object obj2 = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    c0 c0Var = (c0) pczVar.j.get();
                    this.i = true;
                    m0 m0Var = (m0) c0Var;
                    Object objK0 = ln1.K0(m0Var.d, new e0(m0Var, continuation, b2), this);
                    if (objK0 != obj2) {
                        objK0 = Unit.a;
                    }
                    if (objK0 == obj2) {
                        return obj2;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 1:
                Object obj3 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    this.i = true;
                    Object objK1 = ln1.K0(pczVar.y, new xbz(pczVar, continuation, b2), this);
                    if (objK1 != obj3) {
                        objK1 = Unit.a;
                    }
                    if (objK1 == obj3) {
                        return obj3;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 2:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    ycd ycdVarA = pczVar.f.a(pczVar.s, "TrackRecorder");
                    xbz xbzVar = new xbz(pczVar, continuation, b3);
                    vkm vkmVar = new vkm(pczVar, (byte) 28);
                    this.i = true;
                    Object objCollect = ycdVarA.collect(new s23(vkmVar, xbzVar, (byte) 5), this);
                    if (objCollect != vo6Var) {
                        objCollect = Unit.a;
                    }
                    if (objCollect == vo6Var) {
                        return vo6Var;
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
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    this.i = true;
                    if (cn1.I(10000L, this) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z4) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                lci lciVar = pczVar.S;
                if (lciVar == null || (trackPointLocationList = lciVar.getTrackPointLocationList()) == null || trackPointLocationList.isEmpty()) {
                    tfj.i(pczVar.t, "TrackRecorder", "No GPS locations emitted within 5 seconds", null, 12);
                    pczVar.P.g(n2f.WAITING);
                }
                return Unit.a;
        }
    }
}
