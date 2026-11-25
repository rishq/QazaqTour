package defpackage;

import com.alltrails.alltrails.R;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class dz5 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ nz5 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dz5(nz5 nz5Var, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = nz5Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        nz5 nz5Var = this.j;
        switch (b) {
            case 0:
                return new dz5(nz5Var, continuation, (byte) 0);
            case 1:
                return new dz5(nz5Var, continuation, (byte) 1);
            case 2:
                return new dz5(nz5Var, continuation, (byte) 2);
            case 3:
                return new dz5(nz5Var, continuation, (byte) 3);
            case 4:
                return new dz5(nz5Var, continuation, (byte) 4);
            case 5:
                return new dz5(nz5Var, continuation, (byte) 5);
            case 6:
                return new dz5(nz5Var, continuation, (byte) 6);
            case 7:
                return new dz5(nz5Var, continuation, (byte) 7);
            case 8:
                return new dz5(nz5Var, continuation, (byte) 8);
            case 9:
                return new dz5(nz5Var, continuation, (byte) 9);
            default:
                return new dz5(nz5Var, continuation, (byte) 10);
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
        }
        return ((dz5) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object objA;
        Object objA2;
        byte b = this.h;
        byte b2 = 0;
        nz5 nz5Var = this.j;
        Continuation continuation = null;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (z) {
                    if (z) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                ao6 ao6Var = nz5Var.m;
                this.i = true;
                Object objK0 = ln1.K0(ao6Var.e, new xn6(ao6Var, continuation, b2), this);
                return objK0 == vo6Var ? vo6Var : objK0;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (z2) {
                    if (z2) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                dz5 dz5Var = new dz5(nz5Var, continuation, b2);
                this.i = true;
                Object objZ = isi.Z(7000L, dz5Var, this);
                return objZ == vo6Var2 ? vo6Var2 : objZ;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    wde wdeVar = nz5Var.c;
                    this.i = true;
                    objA = wdeVar.a(this);
                    if (objA == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objA = ((gct) obj).b;
                }
                return new gct(objA);
            case 3:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (z4) {
                    if (z4) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                dz5 dz5Var2 = new dz5(nz5Var, continuation, (byte) 2);
                this.i = true;
                Object objZ2 = isi.Z(7000L, dz5Var2, this);
                return objZ2 == vo6Var4 ? vo6Var4 : objZ2;
            case 4:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (!z5) {
                    hzg.W(obj);
                    nz5Var.G6();
                    this.i = true;
                    if (nz5Var.B6(this) == vo6Var5) {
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
                    this.i = true;
                    if (nz5Var.B6(this) == vo6Var6) {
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
                    ao6 ao6Var2 = nz5Var.m;
                    this.i = true;
                    objA2 = ao6Var2.a(this);
                    if (objA2 == vo6Var7) {
                        return vo6Var7;
                    }
                } else {
                    if (!z7) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objA2 = ((gct) obj).b;
                }
                if (gct.b(objA2) == null) {
                    aa9 aa9Var = nz5Var.s;
                    iy5 iy5Var = iy5.Coros;
                    aa9Var.b(iy5Var, false, Boolean.TRUE);
                    nz5Var.G6();
                    nz5Var.N6(iy5Var, false);
                } else {
                    nz5Var.J6(R.string.coros_settings_error_unable_to_disconnect);
                }
                return Unit.a;
            case 7:
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                boolean z8 = this.i;
                if (!z8) {
                    hzg.W(obj);
                    this.i = true;
                    if (nz5Var.C6(this) == vo6Var8) {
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
                    nz5Var.G6();
                    this.i = true;
                    if (nz5Var.C6(this) == vo6Var9) {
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
                    this.i = true;
                    if (nz5Var.C6(this) == vo6Var10) {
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
            default:
                Object obj2 = vo6.COROUTINE_SUSPENDED;
                boolean z11 = this.i;
                if (!z11) {
                    hzg.W(obj);
                    this.i = true;
                    Object objA0 = al6.a0(new ez5(nz5Var, null), this);
                    if (objA0 != obj2) {
                        objA0 = Unit.a;
                    }
                    if (objA0 == obj2) {
                        return obj2;
                    }
                } else {
                    if (!z11) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }
}
