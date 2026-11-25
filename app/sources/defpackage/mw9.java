package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mw9 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ hb1 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mw9(hb1 hb1Var, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = hb1Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        hb1 hb1Var = this.j;
        switch (b) {
            case 0:
                return new mw9(hb1Var, continuation, (byte) 0);
            case 1:
                return new mw9(hb1Var, continuation, (byte) 1);
            case 2:
                return new mw9(hb1Var, continuation, (byte) 2);
            case 3:
                return new mw9(hb1Var, continuation, (byte) 3);
            case 4:
                return new mw9(hb1Var, continuation, (byte) 4);
            case 5:
                return new mw9(hb1Var, continuation, (byte) 5);
            case 6:
                return new mw9(hb1Var, continuation, (byte) 6);
            case 7:
                return new mw9(hb1Var, continuation, (byte) 7);
            case 8:
                return new mw9(hb1Var, continuation, (byte) 8);
            case 9:
                return new mw9(hb1Var, continuation, (byte) 9);
            case 10:
                return new mw9(hb1Var, continuation, (byte) 10);
            default:
                return new mw9(hb1Var, continuation, (byte) 11);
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
            case 6:
                break;
            case 7:
                break;
            case 8:
                break;
            case 9:
                break;
            case 10:
                break;
        }
        return ((mw9) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        switch (this.h) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    Float f = new Float(0.0f);
                    this.i = true;
                    if (hb1.b(this.j, f, null, null, this, 14) == vo6Var) {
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
                    Float f2 = new Float(0.0f);
                    qzw qzwVarB0 = uq50.b0(0.0f, 7, null);
                    this.i = true;
                    if (hb1.b(this.j, f2, qzwVarB0, null, this, 12) == vo6Var2) {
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
                    Float f3 = new Float(1.0f);
                    this.i = true;
                    if (hb1.b(this.j, f3, null, null, this, 14) == vo6Var3) {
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
                    Float f4 = new Float(348.0f);
                    j210 j210Var = nmz.a;
                    this.i = true;
                    if (hb1.b(this.j, f4, j210Var, null, this, 12) == vo6Var4) {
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
            case 4:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (!z5) {
                    hzg.W(obj);
                    Float f5 = new Float(1.0f);
                    opw opwVar = new opw(25);
                    this.i = true;
                    if (hb1.b(this.j, f5, opwVar, null, this, 12) == vo6Var5) {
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
            case 5:
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                if (!z6) {
                    hzg.W(obj);
                    Float f6 = new Float(24.0f);
                    j210 j210Var2 = nmz.a;
                    this.i = true;
                    if (hb1.b(this.j, f6, j210Var2, null, this, 12) == vo6Var6) {
                        return vo6Var6;
                    }
                } else {
                    if (!z6) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 6:
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                boolean z7 = this.i;
                if (!z7) {
                    hzg.W(obj);
                    Float f7 = new Float(0.0f);
                    j210 j210Var3 = nmz.a;
                    this.i = true;
                    if (hb1.b(this.j, f7, j210Var3, null, this, 12) == vo6Var7) {
                        return vo6Var7;
                    }
                } else {
                    if (!z7) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 7:
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                boolean z8 = this.i;
                if (!z8) {
                    hzg.W(obj);
                    Float f8 = new Float(46.0f);
                    j210 j210Var4 = nmz.a;
                    this.i = true;
                    if (hb1.b(this.j, f8, j210Var4, null, this, 12) == vo6Var8) {
                        return vo6Var8;
                    }
                } else {
                    if (!z8) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 8:
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                boolean z9 = this.i;
                if (!z9) {
                    hzg.W(obj);
                    Float f9 = new Float(0.0f);
                    opw opwVar2 = new opw(25);
                    this.i = true;
                    if (hb1.b(this.j, f9, opwVar2, null, this, 12) == vo6Var9) {
                        return vo6Var9;
                    }
                } else {
                    if (!z9) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 9:
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                boolean z10 = this.i;
                if (!z10) {
                    hzg.W(obj);
                    Float f10 = new Float(0.0f);
                    j210 j210Var5 = nmz.a;
                    this.i = true;
                    if (hb1.b(this.j, f10, j210Var5, null, this, 12) == vo6Var10) {
                        return vo6Var10;
                    }
                } else {
                    if (!z10) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 10:
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                boolean z11 = this.i;
                if (!z11) {
                    hzg.W(obj);
                    Float f11 = new Float(1.0f);
                    j210 j210Var6 = new j210(250, 250, wx9.d);
                    this.i = true;
                    if (hb1.b(this.j, f11, j210Var6, null, this, 12) == vo6Var11) {
                        return vo6Var11;
                    }
                } else {
                    if (!z11) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                boolean z12 = this.i;
                if (!z12) {
                    hzg.W(obj);
                    Float f12 = new Float(1.0f);
                    j210 j210Var7 = nmz.a;
                    this.i = true;
                    if (hb1.b(this.j, f12, j210Var7, null, this, 12) == vo6Var12) {
                        return vo6Var12;
                    }
                } else {
                    if (!z12) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }
}
