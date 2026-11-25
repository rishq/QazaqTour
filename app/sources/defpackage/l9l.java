package defpackage;

import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class l9l extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public /* synthetic */ Object j;
    public final /* synthetic */ s9l k;
    public final /* synthetic */ cn10 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l9l(s9l s9lVar, cn10 cn10Var, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = s9lVar;
        this.l = cn10Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        cn10 cn10Var = this.l;
        s9l s9lVar = this.k;
        switch (b) {
            case 0:
                l9l l9lVar = new l9l(s9lVar, cn10Var, continuation, (byte) 0);
                l9lVar.j = obj;
                return l9lVar;
            default:
                l9l l9lVar2 = new l9l(s9lVar, cn10Var, continuation, (byte) 1);
                l9lVar2.j = obj;
                return l9lVar2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Map map = (Map) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
        }
        return ((l9l) create(map, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        cn10 cn10Var = this.l;
        s9l s9lVar = this.k;
        switch (b) {
            case 0:
                Map map = (Map) this.j;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    this.j = null;
                    this.i = true;
                    if (s9lVar.L6(map, cn10Var, this) == vo6Var) {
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
                Map map2 = (Map) this.j;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    this.j = null;
                    this.i = true;
                    if (s9lVar.L6(map2, cn10Var, this) == vo6Var2) {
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
