package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class jpg extends lwx implements Function1 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ opg j;
    public final /* synthetic */ String k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jpg(opg opgVar, String str, Continuation continuation, byte b) {
        super(1, continuation);
        this.h = b;
        this.j = opgVar;
        this.k = str;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        switch (this.h) {
            case 0:
                return new jpg(this.j, this.k, continuation, (byte) 0);
            case 1:
                return new jpg(this.j, this.k, continuation, (byte) 1);
            default:
                return new jpg(this.j, this.k, continuation, (byte) 2);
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
        }
        return ((jpg) create(continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        switch (this.h) {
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
                lpv lpvVar = this.j.a;
                this.i = true;
                Object objA = lpvVar.a(this.k, this);
                return objA == vo6Var ? vo6Var : objA;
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
                lpv lpvVar2 = this.j.a;
                String strL = rr4.l("/api/alltrails/lists_ui/", this.k);
                this.i = true;
                Object objC = lpvVar2.c(strL, this);
                return objC == vo6Var2 ? vo6Var2 : objC;
            default:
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
                lpv lpvVar3 = this.j.a;
                this.i = true;
                Object objB = lpvVar3.b(this.k, "2026-08-18", this);
                return objB == vo6Var3 ? vo6Var3 : objB;
        }
    }
}
