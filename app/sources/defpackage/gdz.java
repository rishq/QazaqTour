package defpackage;

import com.alltrails.alltrails.track.util.SimpleRecorderContent;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class gdz extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public /* synthetic */ Object j;
    public final /* synthetic */ odz k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gdz(odz odzVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = odzVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        odz odzVar = this.k;
        switch (b) {
            case 0:
                gdz gdzVar = new gdz(odzVar, continuation, (byte) 0);
                gdzVar.j = obj;
                return gdzVar;
            default:
                gdz gdzVar2 = new gdz(odzVar, continuation, (byte) 1);
                gdzVar2.j = obj;
                return gdzVar2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((gdz) create((SimpleRecorderContent) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((gdz) create((sm2) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        odz odzVar = this.k;
        switch (b) {
            case 0:
                SimpleRecorderContent simpleRecorderContent = (SimpleRecorderContent) this.j;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    this.j = null;
                    this.i = true;
                    if (odzVar.g(simpleRecorderContent, this) == vo6Var) {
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
                sm2 sm2Var = (sm2) this.j;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    boolean z3 = sm2Var.c;
                    Long l = new Long(sm2Var.a);
                    this.j = null;
                    this.i = true;
                    if (odzVar.f(z3, l, this) == vo6Var2) {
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
