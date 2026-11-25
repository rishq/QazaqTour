package defpackage;

import com.alltrails.byot.ui.CustomRouteEditorActivity;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class sd7 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ ycd j;
    public final /* synthetic */ CustomRouteEditorActivity k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sd7(ycd ycdVar, Continuation continuation, CustomRouteEditorActivity customRouteEditorActivity, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = ycdVar;
        this.k = customRouteEditorActivity;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        CustomRouteEditorActivity customRouteEditorActivity = this.k;
        ycd ycdVar = this.j;
        switch (b) {
            case 0:
                return new sd7(ycdVar, continuation, customRouteEditorActivity, (byte) 0);
            case 1:
                return new sd7(ycdVar, continuation, customRouteEditorActivity, (byte) 1);
            default:
                return new sd7(ycdVar, continuation, customRouteEditorActivity, (byte) 2);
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
        return ((sd7) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        CustomRouteEditorActivity customRouteEditorActivity = this.k;
        ycd ycdVar = this.j;
        Continuation continuation = null;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    rd7 rd7Var = new rd7((byte) 0, customRouteEditorActivity, continuation);
                    this.i = true;
                    if (uq50.r(ycdVar, rd7Var, this) == vo6Var) {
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
                    rd7 rd7Var2 = new rd7((byte) 2, customRouteEditorActivity, continuation);
                    this.i = true;
                    if (uq50.r(ycdVar, rd7Var2, this) == vo6Var2) {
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
                    rd7 rd7Var3 = new rd7((byte) 4, customRouteEditorActivity, continuation);
                    this.i = true;
                    if (uq50.r(ycdVar, rd7Var3, this) == vo6Var3) {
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
