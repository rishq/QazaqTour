package defpackage;

import com.qazaqtour.qazaqtour.ui.parks.b;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fmp extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ b j;
    public final /* synthetic */ b k;
    public final /* synthetic */ String l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fmp(b bVar, Continuation continuation, b bVar2, String str, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = bVar;
        this.k = bVar2;
        this.l = str;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                return new fmp(this.j, continuation, this.k, this.l, (byte) 0);
            default:
                return new fmp(this.j, continuation, this.k, this.l, (byte) 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
        }
        return ((fmp) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        String str = this.l;
        b bVar = this.k;
        b bVar2 = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    sm3 sm3Var = bVar2.x;
                    mlp mlpVar = new mlp(new c7p(bVar.C6(), str));
                    this.i = true;
                    if (sm3Var.send(mlpVar, this) == vo6Var) {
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
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    sm3 sm3Var2 = bVar2.x;
                    mlp mlpVar2 = new mlp(new e7p(bVar.C6(), str));
                    this.i = true;
                    if (sm3Var2.send(mlpVar2, this) == vo6Var2) {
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
        }
    }
}
