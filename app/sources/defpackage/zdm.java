package defpackage;

import com.alltrails.alltrails.ui.navigator.a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zdm extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ a j;
    public final /* synthetic */ h50 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zdm(h50 h50Var, a aVar, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 0;
        this.k = h50Var;
        this.j = aVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        h50 h50Var = this.k;
        a aVar = this.j;
        switch (b) {
            case 0:
                return new zdm(h50Var, aVar, continuation);
            case 1:
                return new zdm(aVar, h50Var, continuation, (byte) 1);
            default:
                return new zdm(aVar, h50Var, continuation, (byte) 2);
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
        return ((zdm) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        a aVar = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    h50 h50Var = this.k;
                    if (h50Var.b > 0) {
                        o41.f(((v78) aVar.l).L(gr20.a(h50Var)));
                    } else {
                        ((v78) aVar.l).j(gr20.a(h50Var));
                    }
                    aVar.m.k0(h50Var.c, aVar.s.a.k.p());
                    ko40 ko40Var = aVar.C1;
                    this.i = true;
                    if (ko40Var.o(h50Var, this) == vo6Var) {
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
                pcz pczVar = aVar.k;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                h50 h50Var2 = this.k;
                if (!z2) {
                    hzg.W(obj);
                    xu6 xu6Var = aVar.B1;
                    this.i = true;
                    obj = xu6Var.c(h50Var2, this);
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
                h50 h50Var3 = (h50) obj;
                if (h50Var3 != null) {
                    aVar.h.e6(h50Var3.a, h50Var3.b, h50Var2);
                }
                ktm ktmVar = new ktm(h50Var2.k.b);
                dgh[] dghVarArr = a.q2;
                aVar.L6(ktmVar);
                if (pczVar.W.isRecording()) {
                    pczVar.I(aVar.h.e());
                }
                return Unit.a;
            default:
                pcz pczVar2 = aVar.k;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                h50 h50Var4 = this.k;
                if (!z3) {
                    hzg.W(obj);
                    xu6 xu6Var2 = aVar.B1;
                    this.i = true;
                    obj = xu6Var2.c(h50Var4, this);
                    if (obj == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                h50 h50Var5 = (h50) obj;
                if (h50Var5 != null) {
                    aVar.h.e6(h50Var5.a, h50Var5.b, h50Var4);
                }
                if (pczVar2.W.isRecording()) {
                    pczVar2.I(aVar.h.e());
                }
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zdm(a aVar, h50 h50Var, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = aVar;
        this.k = h50Var;
    }
}
