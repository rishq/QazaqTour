package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nw9 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ hb1 j;
    public final /* synthetic */ float k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nw9(hb1 hb1Var, float f, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = hb1Var;
        this.k = f;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        float f = this.k;
        hb1 hb1Var = this.j;
        switch (b) {
            case 0:
                return new nw9(hb1Var, f, continuation, (byte) 0);
            case 1:
                return new nw9(hb1Var, f, continuation, (byte) 1);
            case 2:
                return new nw9(hb1Var, f, continuation, (byte) 2);
            default:
                return new nw9(hb1Var, f, continuation, (byte) 3);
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
        return ((nw9) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        hb1 hb1Var = this.j;
        float f = this.k;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    float fFloatValue = ((Number) hb1Var.e()).floatValue() + f;
                    if (fFloatValue < 0.0f) {
                        fFloatValue = 0.0f;
                    }
                    Float f2 = new Float(fFloatValue);
                    this.i = true;
                    if (hb1Var.f(f2, this) == vo6Var) {
                        return vo6Var;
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
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    Float f3 = new Float(((Number) hb1Var.e()).floatValue() + f);
                    this.i = true;
                    if (hb1Var.f(f3, this) == vo6Var2) {
                        return vo6Var2;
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
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    Float f4 = new Float(f + 24.0f);
                    j210 j210Var = nmz.a;
                    this.i = true;
                    if (hb1.b(this.j, f4, j210Var, null, this, 12) == vo6Var3) {
                        return vo6Var3;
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
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    Float f5 = new Float(f);
                    j210 j210Var2 = nmz.a;
                    this.i = true;
                    if (hb1.b(this.j, f5, j210Var2, null, this, 12) == vo6Var4) {
                        return vo6Var4;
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
