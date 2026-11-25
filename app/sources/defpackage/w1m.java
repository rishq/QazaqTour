package defpackage;

import com.alltrails.alltrails.ui.navigator.NavigatorActivity;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class w1m extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ NavigatorActivity j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w1m(NavigatorActivity navigatorActivity, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = navigatorActivity;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        NavigatorActivity navigatorActivity = this.j;
        switch (b) {
            case 0:
                w1m w1mVar = new w1m(navigatorActivity, continuation, (byte) 0);
                w1mVar.i = ((Boolean) obj).booleanValue();
                return w1mVar;
            default:
                return new w1m(navigatorActivity, continuation, (byte) 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return ((w1m) create(bool, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((w1m) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        NavigatorActivity navigatorActivity = this.j;
        switch (b) {
            case 0:
                boolean z = this.i;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                navigatorActivity.setShowWhenLocked(z);
                return Unit.a;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (z2) {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        hzg.W(obj);
                    }
                    return null;
                }
                hzg.W(obj);
                int i = NavigatorActivity.K;
                e1s e1sVar = ((gxj) navigatorActivity.E.getValue()).M;
                ofb ofbVar = new ofb(navigatorActivity, (byte) 27);
                this.i = true;
                if (e1sVar.b.collect(ofbVar, this) == vo6Var2) {
                    return vo6Var2;
                }
                lr6.f();
                return null;
        }
    }
}
