package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class c6s extends lwx implements Function1 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ zdk j;
    public final /* synthetic */ d6s k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c6s(zdk zdkVar, d6s d6sVar, Continuation continuation, byte b) {
        super(1, continuation);
        this.h = b;
        this.j = zdkVar;
        this.k = d6sVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        byte b = this.h;
        d6s d6sVar = this.k;
        zdk zdkVar = this.j;
        switch (b) {
            case 0:
                return new c6s(zdkVar, d6sVar, continuation, (byte) 0);
            default:
                return new c6s(zdkVar, d6sVar, continuation, (byte) 1);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.h) {
            case 0:
                break;
        }
        return ((c6s) create(continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        d6s d6sVar = this.k;
        zdk zdkVar = this.j;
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
                aja ajaVar = (aja) zdkVar.b;
                Integer num = d6sVar.a;
                Double d = d6sVar.b;
                Double d2 = d6sVar.c;
                this.i = true;
                Object objA = ajaVar.a(num, d, d2, this);
                return objA == vo6Var ? vo6Var : objA;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    this.i = true;
                    Object objH = zdkVar.h(d6sVar, this);
                    return objH == vo6Var2 ? vo6Var2 : objH;
                }
                if (z2) {
                    hzg.W(obj);
                    return obj;
                }
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
