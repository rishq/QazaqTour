package defpackage;

import com.qazaqtour.qazaqtour.track.util.SimpleRecorderContentUseCase;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xcz extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ odz j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xcz(odz odzVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = odzVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        odz odzVar = this.j;
        switch (b) {
            case 0:
                return new xcz(odzVar, continuation, (byte) 0);
            case 1:
                return new xcz(odzVar, continuation, (byte) 1);
            case 2:
                return new xcz(odzVar, continuation, (byte) 2);
            case 3:
                return new xcz(odzVar, continuation, (byte) 3);
            case 4:
                return new xcz(odzVar, continuation, (byte) 4);
            case 5:
                return new xcz(odzVar, continuation, (byte) 5);
            default:
                return new xcz(odzVar, continuation, (byte) 6);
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
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
        }
        return ((xcz) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        byte b2 = 2;
        byte b3 = 4;
        byte b4 = 3;
        byte b5 = 0;
        odz odzVar = this.j;
        Continuation continuation = null;
        byte b6 = 1;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    k1f[] k1fVarArr = {odzVar.b()};
                    this.i = true;
                    obj = syi.B(k1fVarArr, this);
                    if (obj == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                if (((Boolean) obj).booleanValue()) {
                    odzVar.a();
                }
                return Unit.a;
            case 1:
                Object obj2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    ycd ycdVarT = odzVar.d.t();
                    g1s g1sVar = odzVar.m.b;
                    v61 v61Var = new v61(3, (Continuation) null, (byte) 23);
                    zcz zczVar = new zcz(odzVar, b5);
                    this.i = true;
                    Object objH = ln1.H(zczVar, new ted(v61Var, continuation, b3), this, va6.e, new ycd[]{ycdVarT, g1sVar});
                    if (objH != vo6.COROUTINE_SUSPENDED) {
                        objH = Unit.a;
                    }
                    if (objH == obj2) {
                        return obj2;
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
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    nfd nfdVar = (nfd) odzVar.l.d;
                    zcz zczVar2 = new zcz(odzVar, b6);
                    this.i = true;
                    if (nfdVar.collect(zczVar2, this) == vo6Var2) {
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
            case 3:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    nrv nrvVar = new nrv(j740.v(new atu(odzVar.d.u(), (byte) 4)), odzVar, HttpConstants.CR);
                    zcz zczVar3 = new zcz(odzVar, b2);
                    this.i = true;
                    if (nrvVar.collect(zczVar3, this) == vo6Var3) {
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
            case 4:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (!z5) {
                    hzg.W(obj);
                    m4w m4wVar = ((ba20) odzVar.f).H;
                    zcz zczVar4 = new zcz(odzVar, b4);
                    this.i = true;
                    m4wVar.getClass();
                    if (m4w.m(m4wVar, zczVar4, this) == vo6Var4) {
                        return vo6Var4;
                    }
                } else {
                    if (!z5) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 5:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                if (!z6) {
                    hzg.W(obj);
                    SimpleRecorderContentUseCase simpleRecorderContentUseCase = odzVar.e;
                    gdz gdzVar = new gdz(odzVar, continuation, b5);
                    this.i = true;
                    if (simpleRecorderContentUseCase.invoke(gdzVar, this) == vo6Var5) {
                        return vo6Var5;
                    }
                } else {
                    if (!z6) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                boolean z7 = this.i;
                try {
                    if (!z7) {
                        hzg.W(obj);
                        this.i = true;
                        if (odzVar.d(this) == vo6Var6) {
                            return vo6Var6;
                        }
                    } else {
                        if (!z7) {
                            k530.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        hzg.W(obj);
                    }
                    break;
                } catch (Exception e) {
                    y.b("TrackRecorderClient", "Error pushing base layer style for wear app", e);
                }
                return Unit.a;
        }
    }
}
