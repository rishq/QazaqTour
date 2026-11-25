package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class txz extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ zxm j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ txz(zxm zxmVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = zxmVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        zxm zxmVar = this.j;
        switch (b) {
            case 0:
                return new txz(zxmVar, continuation, (byte) 0);
            case 1:
                return new txz(zxmVar, continuation, (byte) 1);
            default:
                return new txz(zxmVar, continuation, (byte) 2);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((txz) create((bfy) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((txz) create((gfy) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((txz) create((gfy) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        zxm zxmVar = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    j6b j6bVar = (j6b) zxmVar.d;
                    afy afyVar = afy.h;
                    this.i = true;
                    if (j6bVar.i(afyVar, this) == vo6Var) {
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
                    j6b j6bVar2 = (j6b) zxmVar.d;
                    ffy ffyVar = ffy.h;
                    this.i = true;
                    if (j6bVar2.i(ffyVar, this) == vo6Var2) {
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
            default:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    j6b j6bVar3 = (j6b) zxmVar.d;
                    ffy ffyVar2 = ffy.h;
                    this.i = true;
                    if (j6bVar3.i(ffyVar2, this) == vo6Var3) {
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
        }
    }
}
