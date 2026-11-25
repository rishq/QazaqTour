package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class tl7 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ yq7 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tl7(yq7 yq7Var, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = yq7Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        yq7 yq7Var = this.j;
        switch (b) {
            case 0:
                return new tl7(yq7Var, continuation, (byte) 0);
            case 1:
                return new tl7(yq7Var, continuation, (byte) 1);
            case 2:
                tl7 tl7Var = new tl7(yq7Var, continuation, (byte) 2);
                tl7Var.i = ((Boolean) obj).booleanValue();
                return tl7Var;
            case 3:
                tl7 tl7Var2 = new tl7(yq7Var, continuation, (byte) 3);
                tl7Var2.i = ((Boolean) obj).booleanValue();
                return tl7Var2;
            case 4:
                tl7 tl7Var3 = new tl7(yq7Var, continuation, (byte) 4);
                tl7Var3.i = ((Boolean) obj).booleanValue();
                return tl7Var3;
            case 5:
                return new tl7(yq7Var, continuation, (byte) 5);
            case 6:
                return new tl7(yq7Var, continuation, (byte) 6);
            case 7:
                return new tl7(yq7Var, continuation, (byte) 7);
            case 8:
                return new tl7(yq7Var, continuation, (byte) 8);
            case 9:
                return new tl7(yq7Var, continuation, (byte) 9);
            case 10:
                return new tl7(yq7Var, continuation, (byte) 10);
            case 11:
                return new tl7(yq7Var, continuation, (byte) 11);
            case 12:
                return new tl7(yq7Var, continuation, (byte) 12);
            case 13:
                return new tl7(yq7Var, continuation, HttpConstants.CR);
            case 14:
                return new tl7(yq7Var, continuation, (byte) 14);
            case 15:
                return new tl7(yq7Var, continuation, (byte) 15);
            case 16:
                return new tl7(yq7Var, continuation, (byte) 16);
            default:
                return new tl7(yq7Var, continuation, (byte) 17);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((tl7) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((tl7) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return ((tl7) create(bool, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                return ((tl7) create(bool2, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                Boolean bool3 = (Boolean) obj;
                bool3.booleanValue();
                return ((tl7) create(bool3, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                Boolean bool4 = (Boolean) obj;
                bool4.booleanValue();
                return ((tl7) create(bool4, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((tl7) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((tl7) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((tl7) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((tl7) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((tl7) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((tl7) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((tl7) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((tl7) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((tl7) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((tl7) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((tl7) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((tl7) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object value;
        rie rieVar;
        Object objZ;
        Object objB;
        Object objT;
        byte b = this.h;
        yq7 yq7Var = this.j;
        Continuation continuation = null;
        switch (b) {
            case 0:
                Object obj2 = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    boolean zF = Intrinsics.f(yq7Var.u2, hb7.INSTANCE);
                    this.i = true;
                    lh7 lh7Var = yq7Var.M;
                    g830 g830Var = lh7Var.b;
                    tee teeVar = tee.b;
                    ux4 ux4Var = new ux4(1, lh7Var, lh7.class, "defaultState", "defaultState()V", 4, (byte) 1);
                    jh7 jh7Var = new jh7(lh7Var, null);
                    ka4 ka4Var = new ka4(zF, (Object) lh7Var, continuation, (byte) 3);
                    g830Var.getClass();
                    Object objG = g830.g(g830Var, teeVar, ux4Var, jh7Var, ka4Var, this);
                    if (objG != vo6.COROUTINE_SUSPENDED) {
                        objG = Unit.a;
                    }
                    if (objG == obj2) {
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
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    wgw wgwVar = yq7Var.D;
                    this.i = true;
                    if (wgwVar.k(this) == vo6Var) {
                        return vo6Var;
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
                boolean z3 = this.i;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                e6x e6xVar = yq7Var.X;
                do {
                    value = e6xVar.getValue();
                    ((Boolean) value).getClass();
                } while (!e6xVar.k(value, Boolean.valueOf(!z3)));
                return Unit.a;
            case 3:
                boolean z4 = this.i;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (z4) {
                    yq7Var.t.c(new w((byte) 5));
                }
                return Unit.a;
            case 4:
                boolean z5 = this.i;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                lp3 lp3Var = yq7Var.i;
                List listL0 = gfj.l0(lp3Var.R3(), qlo.LastSavedRouteOverlay, z5);
                listL0.getClass();
                lp3Var.v(listL0);
                return Unit.a;
            case 5:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                if (!z6) {
                    hzg.W(obj);
                    this.i = true;
                    if (yq7Var.k.a(this) == vo6Var5) {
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
            case 6:
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                boolean z7 = this.i;
                if (!z7) {
                    hzg.W(obj);
                    n640 n640Var = yq7Var.I;
                    ln7 ln7Var = new ln7(yq7Var, null, (byte) 2);
                    this.i = true;
                    if (n640Var.N(ln7Var, this) == vo6Var6) {
                        return vo6Var6;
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
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                boolean z8 = this.i;
                if (!z8) {
                    hzg.W(obj);
                    List listC = a.c(cl7.f);
                    this.i = true;
                    if (yq7Var.e.P(listC, this) == vo6Var7) {
                        return vo6Var7;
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
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                boolean z9 = this.i;
                if (!z9) {
                    hzg.W(obj);
                    this.i = true;
                    if (cn1.I(300L, this) == vo6Var8) {
                        return vo6Var8;
                    }
                } else {
                    if (!z9) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                bg7 bg7Var = yq7Var.o2;
                if (bg7Var != null && (rieVar = bg7Var.a) != null) {
                    vie vieVar = rieVar.a;
                    double d = vieVar.b;
                    vie vieVar2 = rieVar.d;
                    yq7Var.H6(new vie((vieVar2.b + d) / 2.0d, (vieVar2.c + vieVar.c) / 2.0d, (n3l) null));
                }
                return Unit.a;
            case 9:
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                boolean z10 = this.i;
                if (z10) {
                    if (z10) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                ycd ycdVarT = o41.t(new wn7(yq7Var.z1, (byte) 10), 150L);
                this.i = true;
                Object objM = cn3.M(ycdVarT, this);
                return objM == vo6Var9 ? vo6Var9 : objM;
            case 10:
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                boolean z11 = this.i;
                if (!z11) {
                    hzg.W(obj);
                    tl7 tl7Var = new tl7(yq7Var, continuation, (byte) 9);
                    this.i = true;
                    objZ = isi.Z(3000L, tl7Var, this);
                    if (objZ == vo6Var10) {
                        return vo6Var10;
                    }
                } else {
                    if (!z11) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objZ = obj;
                }
                z1o z1oVar = (z1o) objZ;
                if (z1oVar == null) {
                    return Unit.a;
                }
                yq7Var.f0(z1oVar.a);
                return Unit.a;
            case 11:
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                boolean z12 = this.i;
                if (!z12) {
                    hzg.W(obj);
                    y1x y1xVar = yq7Var.j2;
                    if (y1xVar == null) {
                        return null;
                    }
                    this.i = true;
                    if (y1xVar.w(this) == vo6Var11) {
                        return vo6Var11;
                    }
                } else {
                    if (!z12) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 12:
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                boolean z13 = this.i;
                if (!z13) {
                    hzg.W(obj);
                    tfg tfgVar = ((kl7) ((g1s) yq7Var.e.d).b.getValue()).a;
                    this.i = true;
                    if (yq7Var.U6(tfgVar, this) == vo6Var12) {
                        return vo6Var12;
                    }
                } else {
                    if (!z13) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 13:
                lp3 lp3Var2 = yq7Var.i;
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                boolean z14 = this.i;
                if (!z14) {
                    hzg.W(obj);
                    ljo ljoVar = yq7Var.U;
                    List listR3 = lp3Var2.R3();
                    this.i = true;
                    objB = ljoVar.b(listR3, this);
                    if (objB == vo6Var13) {
                        return vo6Var13;
                    }
                } else {
                    if (!z14) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objB = obj;
                }
                List list = (List) objB;
                if (list != null) {
                    lp3Var2.v(list);
                }
                return Unit.a;
            case 14:
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                boolean z15 = this.i;
                if (!z15) {
                    hzg.W(obj);
                    yq7 yq7Var2 = this.j;
                    wgw wgwVar2 = yq7Var2.D;
                    String strC7 = yq7Var2.c7();
                    ux4 ux4Var2 = new ux4(1, yq7Var2, yq7.class, "buildDraft", "buildDraft()Lcom/qazaqtour/byot/domain/draft/CustomRouteDraft;", 4, (byte) 3);
                    this.i = true;
                    if (wgwVar2.c) {
                        objT = Unit.a;
                    } else {
                        y1x y1xVar2 = (y1x) wgwVar2.e;
                        if (y1xVar2 != null) {
                            y1xVar2.a(null);
                        }
                        objT = wgwVar2.t(strC7, ux4Var2, this);
                        if (objT != vo6Var14) {
                            objT = Unit.a;
                        }
                    }
                    if (objT == vo6Var14) {
                        return vo6Var14;
                    }
                } else {
                    if (!z15) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 15:
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                boolean z16 = this.i;
                if (!z16) {
                    hzg.W(obj);
                    oue.a.getClass();
                    mue mueVar = kue.b;
                    this.i = true;
                    if (yq7Var.e.F(mueVar, this) == vo6Var15) {
                        return vo6Var15;
                    }
                } else {
                    if (!z16) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 16:
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                boolean z17 = this.i;
                if (!z17) {
                    hzg.W(obj);
                    this.i = true;
                    if (cn1.I(3000L, this) == vo6Var16) {
                        return vo6Var16;
                    }
                } else {
                    if (!z17) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                yq7Var.P6();
                return Unit.a;
            default:
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                boolean z18 = this.i;
                if (!z18) {
                    hzg.W(obj);
                    tfg tfgVar2 = ((kl7) ((g1s) yq7Var.e.d).b.getValue()).a;
                    this.i = true;
                    if (yq7Var.U6(tfgVar2, this) == vo6Var17) {
                        return vo6Var17;
                    }
                } else {
                    if (!z18) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }
}
