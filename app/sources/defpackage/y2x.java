package defpackage;

import com.alltrails.alltrails.StartActivity;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class y2x extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ StartActivity j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y2x(StartActivity startActivity, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = startActivity;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        StartActivity startActivity = this.j;
        switch (b) {
            case 0:
                y2x y2xVar = new y2x(startActivity, continuation, (byte) 0);
                y2xVar.i = obj;
                return y2xVar;
            default:
                y2x y2xVar2 = new y2x(startActivity, continuation, (byte) 1);
                y2xVar2.i = obj;
                return y2xVar2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
        }
        return ((y2x) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        StartActivity startActivity = this.j;
        Continuation continuation = null;
        byte b2 = 3;
        to6 to6Var = (to6) this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return ln1.i(to6Var, null, new x2x(startActivity, continuation, (byte) 0), 3);
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return ln1.i(to6Var, null, new x2x(startActivity, continuation, b2), 3);
        }
    }
}
