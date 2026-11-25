package defpackage;

import com.qazaqtour.custom.route.details.ui.model.CustomRouteDetailsArgs;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class z97 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ ka7 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z97(ka7 ka7Var, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = ka7Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        ka7 ka7Var = this.j;
        switch (b) {
            case 0:
                return new z97(ka7Var, continuation, (byte) 0);
            case 1:
                return new z97(ka7Var, continuation, (byte) 1);
            case 2:
                return new z97(ka7Var, continuation, (byte) 2);
            case 3:
                return new z97(ka7Var, continuation, (byte) 3);
            case 4:
                return new z97(ka7Var, continuation, (byte) 4);
            case 5:
                return new z97(ka7Var, continuation, (byte) 5);
            case 6:
                return new z97(ka7Var, continuation, (byte) 6);
            case 7:
                return new z97(ka7Var, continuation, (byte) 7);
            case 8:
                return new z97(ka7Var, continuation, (byte) 8);
            default:
                return new z97(ka7Var, continuation, (byte) 9);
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
        }
        return ((z97) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object objK0;
        Object objT;
        k40 k40Var;
        Object objT2;
        Object value;
        Object objA;
        Object value2;
        ra7 ra7Var;
        oa7 oa7Var;
        byte b = this.h;
        byte b2 = 29;
        byte b3 = 3;
        byte b4 = 0;
        ka7 ka7Var = this.j;
        byte b5 = 1;
        Continuation continuation = null;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    g4c g4cVar = ka7Var.z;
                    h40 h40Var = ka7Var.H;
                    long j = h40Var.a;
                    g40 g40Var = h40Var.e;
                    v30 v30Var = g40Var != null ? new v30(g40Var.a) : null;
                    this.i = true;
                    objK0 = ln1.K0(g4cVar.e, new ji1((Object) g4cVar, j, (Object) v30Var, (Continuation) null, (byte) 6), this);
                    if (objK0 == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objK0 = obj;
                }
                d4c d4cVar = (d4c) objK0;
                if (d4cVar != null) {
                    if (!(d4cVar instanceof b4c)) {
                        if (d4cVar instanceof c4c) {
                            dl20 dl20Var = ka7Var.j;
                            dl20Var.getClass();
                            r97 r97Var = new r97(((c4c) d4cVar).a);
                            qxa qxaVar = dl20Var.c;
                            if (qxaVar != null) {
                                ((p8b) qxaVar).b(r97Var);
                            }
                            ln1.f0(a930.G(dl20Var), null, null, new qs00(dl20Var, r97Var, continuation, b2), 3);
                        }
                    }
                    return Unit.a;
                }
                k530.a();
                return null;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    g830 g830Var = ka7Var.q;
                    tee teeVar = tee.b;
                    ca7 ca7Var = new ca7(ka7Var, continuation, b4);
                    ca7 ca7Var2 = new ca7(ka7Var, continuation, b5);
                    da7 da7Var = new da7(ka7Var, continuation, b4);
                    this.i = true;
                    g830Var.getClass();
                    if (g830.g(g830Var, teeVar, ca7Var, ca7Var2, da7Var, this) == vo6Var2) {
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
                    n640 n640Var = ka7Var.n;
                    long j2 = ka7Var.H.b;
                    this.i = true;
                    Object objD = ((tab) n640Var.d).D(j2, this);
                    if (objD != vo6Var3) {
                        objD = Unit.a;
                    }
                    if (objD == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                dl20 dl20Var2 = ka7Var.j;
                dl20Var2.getClass();
                qxa qxaVar2 = dl20Var2.c;
                l97 l97Var = l97.a;
                if (qxaVar2 != null) {
                    ((p8b) qxaVar2).b(l97Var);
                }
                ln1.f0(a930.G(dl20Var2), null, null, new qs00(dl20Var2, l97Var, continuation, b2), 3);
                return Unit.a;
            case 3:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    n640 n640Var2 = ka7Var.n;
                    h40 h40Var2 = ka7Var.H;
                    this.i = true;
                    objT = n640Var2.t(h40Var2, false, this);
                    if (objT == vo6Var4) {
                        return vo6Var4;
                    }
                } else {
                    if (!z4) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objT = obj;
                }
                sne sneVar = (sne) objT;
                rne rneVar = sneVar instanceof rne ? (rne) sneVar : null;
                d40 d40Var = rneVar != null ? rneVar.a : null;
                vie vieVar = (d40Var == null || (k40Var = d40Var.c) == null) ? null : k40Var.b;
                if (vieVar != null) {
                    dl20 dl20Var3 = ka7Var.j;
                    dl20Var3.getClass();
                    q97 q97Var = new q97(vieVar);
                    qxa qxaVar3 = dl20Var3.c;
                    if (qxaVar3 != null) {
                        ((p8b) qxaVar3).b(q97Var);
                    }
                    ln1.f0(a930.G(dl20Var3), null, null, new qs00(dl20Var3, q97Var, continuation, b2), 3);
                } else {
                    ka7Var.F6();
                }
                return Unit.a;
            case 4:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (!z5) {
                    hzg.W(obj);
                    g830 g830Var2 = ka7Var.p;
                    hfe hfeVar = hfe.b;
                    fa7 fa7Var = new fa7(ka7Var, null);
                    ca7 ca7Var3 = new ca7(ka7Var, continuation, (byte) 2);
                    this.i = true;
                    g830Var2.getClass();
                    if (g830.i(g830Var2, hfeVar, fa7Var, ca7Var3, this) == vo6Var5) {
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
                    g830 g830Var3 = ka7Var.p;
                    hfe hfeVar2 = hfe.b;
                    ga7 ga7Var = new ga7(ka7Var, null);
                    ca7 ca7Var4 = new ca7(ka7Var, continuation, b3);
                    this.i = true;
                    g830Var3.getClass();
                    if (g830.i(g830Var3, hfeVar2, ga7Var, ca7Var4, this) == vo6Var6) {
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
                    n640 n640Var3 = ka7Var.n;
                    CustomRouteDetailsArgs customRouteDetailsArgs = ka7Var.G;
                    h40 h40Var3 = new h40(customRouteDetailsArgs.c, customRouteDetailsArgs.b, "", null, null);
                    this.i = true;
                    objT2 = n640Var3.t(h40Var3, false, this);
                    if (objT2 == vo6Var7) {
                        return vo6Var7;
                    }
                } else {
                    if (!z7) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objT2 = obj;
                }
                sne sneVar2 = (sne) objT2;
                if (sneVar2 instanceof rne) {
                    ka7Var.j.K2(new bp5(sneVar2, (Object) ka7Var, (byte) 15));
                }
                return Unit.a;
            case 7:
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                boolean z8 = this.i;
                if (!z8) {
                    hzg.W(obj);
                    h40 h40Var4 = ka7Var.H;
                    this.i = true;
                    if (ka7Var.g.c(h40Var4, this) == vo6Var8) {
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
                    zct zctVar = ka7Var.B;
                    this.i = true;
                    if (zctVar.invoke(ko0.Unknown, this) == vo6Var9) {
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
            default:
                e6x e6xVar = ka7Var.D;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                boolean z10 = this.i;
                if (!z10) {
                    hzg.W(obj);
                    do {
                        value = e6xVar.getValue();
                    } while (!e6xVar.k(value, ra7.a((ra7) value, true, null, null, null, null, null, 62)));
                    ozv ozvVar = ka7Var.s;
                    h40 h40Var5 = ka7Var.H;
                    this.i = true;
                    objA = ozvVar.a(h40Var5, this);
                    if (objA == vo6Var10) {
                        return vo6Var10;
                    }
                } else {
                    if (!z10) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objA = obj;
                }
                kzv kzvVar = (kzv) objA;
                do {
                    value2 = e6xVar.getValue();
                    ra7Var = (ra7) value2;
                    if (Intrinsics.f(kzvVar, jzv.a)) {
                        oa7Var = ra7Var.b;
                    } else if (Intrinsics.f(kzvVar, izv.a)) {
                        oa7Var = la7.ChangePrivacyLevel;
                    } else {
                        if (!Intrinsics.f(kzvVar, hzv.a)) {
                            k530.a();
                            return null;
                        }
                        oa7Var = ma7.ShareErrorInfo;
                    }
                } while (!e6xVar.k(value2, ra7.a(ra7Var, false, oa7Var, null, null, null, null, 60)));
                return Unit.a;
        }
    }
}
