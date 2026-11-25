package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wxm extends lwx implements Function1 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ zxm j;
    public final /* synthetic */ long k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wxm(zxm zxmVar, long j, Continuation continuation, byte b) {
        super(1, continuation);
        this.h = b;
        this.j = zxmVar;
        this.k = j;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        switch (this.h) {
            case 0:
                return new wxm(this.j, this.k, continuation, (byte) 0);
            default:
                return new wxm(this.j, this.k, continuation, (byte) 1);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.h) {
            case 0:
                break;
        }
        return ((wxm) create(continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        long j = this.k;
        zxm zxmVar = this.j;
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
                rha rhaVar = (rha) zxmVar.c;
                this.i = true;
                Object objC = rhaVar.c(j, this);
                return objC == vo6Var ? vo6Var : objC;
            default:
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
                rha rhaVar2 = (rha) zxmVar.c;
                this.i = true;
                Object objB = rhaVar2.b(j, this);
                return objB == vo6Var2 ? vo6Var2 : objB;
        }
    }
}
