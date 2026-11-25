package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rtf extends lwx implements Function1 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ auf j;
    public final /* synthetic */ String k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rtf(auf aufVar, String str, Continuation continuation, byte b) {
        super(1, continuation);
        this.h = b;
        this.j = aufVar;
        this.k = str;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        byte b = this.h;
        String str = this.k;
        auf aufVar = this.j;
        switch (b) {
            case 0:
                return new rtf(aufVar, str, continuation, (byte) 0);
            case 1:
                return new rtf(aufVar, str, continuation, (byte) 1);
            case 2:
                return new rtf(aufVar, str, continuation, (byte) 2);
            default:
                return new rtf(aufVar, str, continuation, (byte) 3);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.h) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return ((rtf) create(continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        String str = this.k;
        auf aufVar = this.j;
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
                zca zcaVar = aufVar.a;
                this.i = true;
                Object objE = zcaVar.e(str, this);
                return objE == vo6Var ? vo6Var : objE;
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
                zca zcaVar2 = aufVar.a;
                this.i = true;
                Object objG = zcaVar2.g(str, this);
                return objG == vo6Var2 ? vo6Var2 : objG;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (z3) {
                    if (z3) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                zca zcaVar3 = aufVar.a;
                this.i = true;
                Object objC = zcaVar3.c(str, this);
                return objC == vo6Var3 ? vo6Var3 : objC;
            default:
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
                zca zcaVar4 = aufVar.a;
                this.i = true;
                Object objA = zcaVar4.a(str, this);
                return objA == vo6Var4 ? vo6Var4 : objA;
        }
    }
}
