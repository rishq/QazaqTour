package defpackage;

import com.alltrails.alltrails.ui.parks.b;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zlp extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ b j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zlp(byte b, b bVar, Continuation continuation) {
        super(2, continuation);
        this.h = b;
        this.j = bVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        b bVar = this.j;
        switch (b) {
            case 0:
                return new zlp((byte) 0, bVar, continuation);
            case 1:
                return new zlp((byte) 1, bVar, continuation);
            case 2:
                return new zlp((byte) 2, bVar, continuation);
            case 3:
                return new zlp((byte) 3, bVar, continuation);
            case 4:
                return new zlp((byte) 4, bVar, continuation);
            case 5:
                return new zlp((byte) 5, bVar, continuation);
            case 6:
                return new zlp((byte) 6, bVar, continuation);
            case 7:
                return new zlp((byte) 7, bVar, continuation);
            default:
                return new zlp((byte) 8, bVar, continuation);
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
        }
        return ((zlp) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        b bVar = this.j;
        Continuation continuation = null;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    sm3 sm3Var = bVar.x;
                    this.i = true;
                    if (sm3Var.send(tlp.a, this) == vo6Var) {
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
                    c6x c6xVar = (c6x) bVar.C.getValue();
                    cmp cmpVar = new cmp((byte) 0, bVar, continuation);
                    c6xVar.getClass();
                    this.i = true;
                    if (uq50.r(c6xVar, cmpVar, this) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                k530.f("SharedFlow never completes, this call should never return.");
                return null;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    zt9 zt9Var = bVar.n;
                    long jC6 = bVar.C6();
                    this.i = true;
                    if (zt9Var.A(jC6, this) == vo6Var3) {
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
                    ykg ykgVar = bVar.o;
                    long jC7 = bVar.C6();
                    this.i = true;
                    if (((ybp) ykgVar.c).a(jC7, this) == vo6Var4) {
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
                    this.i = true;
                    if (bVar.L6(this) == vo6Var5) {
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
                    sm3 sm3Var2 = bVar.x;
                    this.i = true;
                    if (sm3Var2.send(jlp.a, this) == vo6Var6) {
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
                    sm3 sm3Var3 = bVar.x;
                    this.i = true;
                    if (sm3Var3.send(slp.a, this) == vo6Var7) {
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
                    yif yifVar = bVar.q;
                    ffe ffeVar = ffe.b;
                    this.i = true;
                    obj = ((zif) yifVar).b(ffeVar, this);
                    if (obj == vo6Var8) {
                        return vo6Var8;
                    }
                } else {
                    if (!z8) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                if (((Boolean) obj).booleanValue()) {
                    Object value = bVar.c.d.b.getValue();
                    value.getClass();
                    nhp nhpVar = (nhp) value;
                    long jC8 = bVar.C6();
                    vn9 vn9Var = nhpVar.d.a.b;
                    boolean z9 = nhpVar.f;
                    yap yapVar = nhpVar.i.c;
                    Integer num = yapVar.c;
                    uih uihVar = yapVar.a;
                    bVar.K6(new b9p(jC8, vn9Var, z9, num, uihVar != null ? Double.valueOf(uihVar.c().a) : null, nhpVar.k));
                    bVar.h.a.b(new jc4(new Long(bVar.C6()), null, 2));
                } else {
                    ln1.f0(a930.G(bVar), null, null, new zlp((byte) 6, bVar, continuation), 3);
                }
                return Unit.a;
            default:
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                boolean z10 = this.i;
                if (!z10) {
                    hzg.W(obj);
                    w8b w8bVar = new w8b(bVar.u, (byte) 3);
                    this.i = true;
                    obj = cn3.M(w8bVar, this);
                    if (obj == vo6Var9) {
                        return vo6Var9;
                    }
                } else {
                    if (!z10) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                bVar.h.a.b(new z8p(String.valueOf(((Number) obj).longValue())));
                return Unit.a;
        }
    }
}
