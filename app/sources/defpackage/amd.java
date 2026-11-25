package defpackage;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class amd extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ lgl j;
    public final /* synthetic */ uhl k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ amd(lgl lglVar, uhl uhlVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = lglVar;
        this.k = uhlVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                return new amd(this.j, this.k, continuation, (byte) 0);
            case 1:
                return new amd(this.j, this.k, continuation, (byte) 1);
            default:
                return new amd(this.j, this.k, continuation, (byte) 2);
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
        return ((amd) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        uhl uhlVar = this.k;
        lgl lglVar = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    ArrayList arrayListY = rr4.y(obj);
                    m4w m4wVar = lglVar.a;
                    zld zldVar = new zld(arrayListY, uhlVar, (byte) 0);
                    this.i = true;
                    if (m4w.m(m4wVar, zldVar, this) == vo6Var) {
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
                    ArrayList arrayListY2 = rr4.y(obj);
                    m4w m4wVar2 = lglVar.a;
                    zld zldVar2 = new zld(arrayListY2, uhlVar, (byte) 1);
                    this.i = true;
                    if (m4w.m(m4wVar2, zldVar2, this) == vo6Var2) {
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
                    ArrayList arrayListY3 = rr4.y(obj);
                    m4w m4wVar3 = lglVar.a;
                    zld zldVar3 = new zld(arrayListY3, uhlVar, (byte) 2);
                    this.i = true;
                    if (m4w.m(m4wVar3, zldVar3, this) == vo6Var3) {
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
