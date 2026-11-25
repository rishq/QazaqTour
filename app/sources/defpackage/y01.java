package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class y01 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public /* synthetic */ float j;
    public final /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y01(Object obj, float f, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = obj;
        this.j = f;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.k;
        switch (b) {
            case 0:
                return new y01((d21) obj2, this.j, continuation, (byte) 0);
            case 1:
                y01 y01Var = new y01((yj5) obj2, continuation);
                y01Var.j = ((Number) obj).floatValue();
                return y01Var;
            case 2:
                return new y01((ypr) obj2, this.j, continuation, (byte) 2);
            case 3:
                return new y01((sxx) obj2, this.j, continuation, (byte) 3);
            default:
                return new y01((exx) obj2, this.j, continuation, (byte) 4);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((y01) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((y01) create(Float.valueOf(((Number) obj).floatValue()), (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((y01) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((y01) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((y01) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        Object obj2 = this.k;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    float f = this.j;
                    this.i = true;
                    if (((d21) obj2).i(f, this) == vo6Var) {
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
                yj5 yj5Var = (yj5) obj2;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    float f2 = this.j;
                    Object objG = yj5Var.a.d.b.g(vhv.e);
                    Function2 function2 = (Function2) (objG != null ? objG : null);
                    if (function2 == null) {
                        throw u.y("Required value was null.");
                    }
                    z1o z1oVar = new z1o((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L));
                    this.i = true;
                    obj = function2.invoke(z1oVar, this);
                    if (obj == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return new Float(Float.intBitsToFloat((int) (((z1o) obj).a & 4294967295L)));
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    ypr yprVar = (ypr) obj2;
                    kil kilVar = yprVar.i;
                    xpr xprVar = new xpr(yprVar, this.j, null);
                    this.i = true;
                    if (kil.a(kilVar, xprVar, this) == vo6Var3) {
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
            case 3:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    sxx sxxVar = (sxx) obj2;
                    float f3 = this.j;
                    this.i = true;
                    Object objCollect = sxxVar.j.collect(new oxx(sxxVar, f3), this);
                    if (objCollect != vo6Var4) {
                        objCollect = Unit.a;
                    }
                    if (objCollect == vo6Var4) {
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
            default:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (!z5) {
                    hzg.W(obj);
                    hb1 hb1Var = ((exx) obj2).a;
                    float fFloatValue = ((Number) hb1Var.e()).floatValue() + this.j;
                    Float f4 = new Float(fFloatValue <= 0.0f ? fFloatValue : 0.0f);
                    this.i = true;
                    if (hb1Var.f(f4, this) == vo6Var5) {
                        return vo6Var5;
                    }
                } else {
                    if (!z5) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y01(yj5 yj5Var, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 1;
        this.k = yj5Var;
    }
}
